package com.testJava.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.testJava.entities.Equipe;
import com.testJava.entities.Joueur;
import com.testJava.repositories.EquipeRepository;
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

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@SpringBootTest
@AutoConfigureMockMvc
class EquipeControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;
    @Qualifier("mvcContentNegotiationManager")
    @Autowired
    private ContentNegotiationManager content;

    @Autowired
    EquipeRepository equipeRepository;

    @BeforeEach
    void cleanUp() {
        equipeRepository.deleteAll();
    }

    /**
     *  Teste la création d'une équipe avec un joueur associé
     */
    @Test
    void CreateEquipeWithJoueur() throws Exception {

        //Création d'un joueur
        Joueur joueur = new Joueur();
        joueur.setNameJoueur("Martin");
        joueur.setPosition(1);

        //Création d'une équipe
        Equipe equipe = new Equipe();
        equipe.setNameEquipe("equipe");
        equipe.setAcronym("E");
        equipe.setBudget(200000);
        equipe.setJoueurs(List.of(joueur));

        //Vérifie qur l'endpoint "post" crée bien une équipe et que la réponses contient les bonnes données.
        mockMvc.perform(post("/equipes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(equipe)))
                .andExpect(status().isCreated())
                .andExpect((ResultMatcher) jsonPath("$.nameEquipe").value("equipe"))
                .andExpect((ResultMatcher) jsonPath("$.joueurs[0].nameJoueur").value("Martin"));
    }

    /**
     *  Teste la récupération de toutes les équipes
     */
    @Test
    void ReturnAllEquipes() throws Exception {
        //Vérifie qur l'endpoint "get" permet de retourneer toutes les équipes existantes.
        mockMvc.perform(get("/equipes"))
                .andExpect(status().isOk())
                .andExpect((ResultMatcher) content().contentType(MediaType.APPLICATION_JSON));

    }

    /**
     * Teste la récupération d'une équipe par son ID
     */
    @Test
    void ReturnEquipeById() throws Exception {

        //Créer une équipe
        Equipe equipe = new Equipe();
        equipe.setNameEquipe("FC Nantes");
        equipe.setAcronym("FCN");
        equipe.setBudget(100000);
        equipe = equipeRepository.save(equipe); // sauvegarde et récupère l'ID

        // //Vérifie qur l'endpoint "get" permet ici de retourner une équipe avec son ID et que les données associéz sont bonnes.
        mockMvc.perform(get("/equipes/" + equipe.getIdEquipe()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idEquipe").value(equipe.getIdEquipe()))
                .andExpect(jsonPath("$.nameEquipe").value("FC Nantes"));
    }

    /**
     * Teste la suppression d'une équipe
     */
    @Test
    void DeleteEquipeById() throws Exception {

        //Créer une équipe
        Equipe equipe = new Equipe();
        equipe.setNameEquipe("Autres");
        equipe.setAcronym("A");
        equipe.setBudget(100000);
        equipe = equipeRepository.save(equipe);

        //Vérifie qur l'endpoint "delete" supprime bien une équipe.
        mockMvc.perform(delete("/equipes/" + equipe.getIdEquipe()))
                .andExpect(status().isOk());
    }

    /**
     *  Teste la récupération des joueurs d'une équipe
     */
    @Test
    void ReturnJoueursEquipe() throws Exception {

        //Créer un joueeur
        Joueur joueur = new Joueur();
        joueur.setNameJoueur("Joueurs");
        joueur.setPosition(4);

        //Créer une équipe
        Equipe equipe = new Equipe();
        equipe.setNameEquipe("ball");
        equipe.setAcronym("B");
        equipe.setBudget(100000);
        equipe.setJoueurs(List.of(joueur));
        joueur.setEquipe(equipe);

        equipe = equipeRepository.save(equipe);

        //Vérifie qur l'endpoint "get" affiche bien le nom des joueurs d'une équipe et que les données associéz existes.
        mockMvc.perform(get("/equipes/" + equipe.getIdEquipe()+ "/joueurs"))
                .andExpect(status().isOk())
                .andExpect((ResultMatcher) jsonPath("$[0].nameJoueur").exists());
    }

    /**
     * Teste la pagination des équipes
     */
    @Test
    void ReturnPagedEquipes() throws Exception {

        //Vérifie qur l'endpoint "get" affiche les differentes page des équipes.
        mockMvc.perform(get("/equipes/page")
                        .param("page", "0")
                        .param("size", "5")
                        .param("sortBy", "nameEquipe")
                        .param("direction", "asc"))
                .andExpect(status().isOk())
                .andExpect((ResultMatcher) jsonPath("$.content").isArray());
    }
}
