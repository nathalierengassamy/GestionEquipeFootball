package com.testJava.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.testJava.entities.Equipe;
import com.testJava.entities.Joueur;
import com.testJava.repositories.EquipeRepository;
import com.testJava.repositories.JoueurRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultMatcher;
import org.springframework.web.accept.ContentNegotiationManager;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class JoueurControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;
    @Qualifier("mvcContentNegotiationManager")
    @Autowired
    private ContentNegotiationManager content;

    @Autowired
    JoueurRepository joueurRepository;

    @Autowired
    EquipeRepository equipeRepository;

    @BeforeEach
    void cleanUp() {
        joueurRepository.deleteAll();
    }

    /**
     *  Teste la récupération de touts les joueurs
     */
    @Test
    void ReturnAllJoueurs() throws Exception {

        //Vérifie qur l'endpoint "get" retourne une liste de tout les jours.
        mockMvc.perform(get("/joueurs"))
                .andExpect(status().isOk())
                .andExpect((ResultMatcher) content().contentType(MediaType.APPLICATION_JSON));

    }

    /**
     * Teste la récupération d'une équipe par son ID
     */
    @Test
    void ReturnJoueurById() throws Exception {

        //Création d'un joueur
        Joueur joueur = new Joueur();
        joueur.setNameJoueur("JJ");
        joueur.setPosition(45);
        joueur = joueurRepository.save(joueur);

        //Vérifie qur l'endpoint "get" retourne un joueur à partir de son ID et que les données associéz sont bonnes.
        mockMvc.perform(get("/joueurs/" + joueur.getIdJoueur()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idJoueur").value(joueur.getIdJoueur()))
                .andExpect(jsonPath("$.position").value(45));
    }

    /**
     * Teste la suppression d'une équipe.
     */
    @Test
    void DeleteJoueurById() throws Exception {

        //Création d'un joueur
        Joueur joueur = new Joueur();
        joueur.setNameJoueur("JKKJ");
        joueur.setPosition(76);
        joueur = joueurRepository.save(joueur);

        //Vérifie qur l'endpoint "delete" supprime bien un joueur.
        mockMvc.perform(delete("/joueurs/" + joueur.getIdJoueur()))
                .andExpect(status().isOk());
    }

    /**
     *  Teste la création d'une équipe avec un joueur associé
     */
    @Test
    void CreateJoueur() throws Exception {

        //Création d'un joueur
        Joueur joueur = new Joueur();
        joueur.setNameJoueur("Mat");
        joueur.setPosition(87);

        //Vérifie qur l'endpoint "post" crée bien un joueur et que les données associéz sont bonnes.
        mockMvc.perform(post("/joueurs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(joueur)))
                .andExpect(status().isCreated())
                .andExpect((ResultMatcher) jsonPath("$.nameJoueur").value("Mat"))
                .andExpect((ResultMatcher) jsonPath("$.position").value(87));
    }

    /**
     * Teste de la mise à jour d'un joueur
     * @throws Exception
     */
    @Test
    void updateJoueur() throws Exception {

        //Création d'un joueur
        Joueur joueur = joueurRepository.save(new Joueur("David", 5));
        joueur.setNameJoueur("David Updated");
        joueur.setPosition(67);

        //Vérifie qur l'endpoint "put" met bien à jour un joueur et que les données associéz sont bonnes.
        mockMvc.perform(put("/joueurs/" + joueur.getIdJoueur())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(joueur)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nameJoueur").value("David Updated"))
                .andExpect(jsonPath("$.position").value(67));
    }

    /**
     * Teste de la création d'un joueur et de l'ajouter à une équipe
     * @throws Exception
     */
    @Test
    void addJoueurToEquipe() throws Exception {

        //Création d'un joueur
        Joueur joueur = new Joueur("Frank", 36);

        //Création d'une équipe
        Equipe equipe = new Equipe();
        equipe.setNameEquipe("FC Test");
        equipe.setAcronym("FCTest");
        equipe.setBudget(50000);
        equipe = equipeRepository.save(equipe);

        //Vérifie qur l'endpoint "post" crée un joueur et l'ajoute à une équipe et que les données associéz sont bonnes.
        mockMvc.perform(post("/joueurs/equipe/" + equipe.getIdEquipe())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(joueur)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.equipe.nameEquipe").value("FC Test"));
    }

    /**
     * Teste de l'ajout d'un joueur existant à une équioe existante
     * @throws Exception
     */
    @Test
    void addExistantJoueurToEquipeExistante() throws Exception {

        //Création d'un joueur
        Joueur joueur = joueurRepository.save(new Joueur("Yoongi", 99));

        //Création d'une équipe
        Equipe equipe = new Equipe();
        equipe.setNameEquipe("Test2");
        equipe.setAcronym("Test2");
        equipe.setBudget(50000);
        equipe = equipeRepository.save(equipe);

        //Vérifie qur l'endpoint "put" ajoute bien un joueur existant à une équipe existante et que les données associéz sont bonnes.
        mockMvc.perform(put("/joueurs/" + joueur.getIdJoueur() + "/equipe/" + equipe.getIdEquipe()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.equipe.acronym").value("Test2"));
    }


}
