package com.testJava.service;

import com.testJava.entities.Equipe;
import com.testJava.entities.Joueur;
import com.testJava.repositories.EquipeRepository;
import com.testJava.service.impl.EquipeService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class EquipeServiceTest {

    @InjectMocks
    private EquipeService equipeService;

    @Mock
    private EquipeRepository equipeRepository;

    @Test
    void testCreateEquipeSansJoueur() {

        //Creer une équipe sans joueur
        Equipe equipe = new Equipe();

        equipe.setNameEquipe("FC Nice");
        equipe.setAcronym("FCN");
        equipe.setBudget(600000);

        //Simuler la creation de l'équipe avec la methode du repository
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        //Appel de la méthode à tester
        Equipe returnedEquipe = equipeService.createEquipe(equipe);

        //Vérfie que les éléments crées sont exacts.
        assertEquals("FC Nice", returnedEquipe.getNameEquipe());
        assertEquals("FCN", returnedEquipe.getAcronym());
        assertEquals(600000, returnedEquipe.getBudget());
        Assertions.assertNull(returnedEquipe.getIdEquipe()); // s'assurer que ça ne retourne pas de joueur
        //Vérifie que qu'il y a enregistrement de l'équipe.
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testCreateEquipeAvecJoueur() {

        //Creer une équipe avec joueur

        Joueur joueur = new Joueur();
        joueur.setNameJoueur("Joueur");

        Equipe equipe = new Equipe();

        equipe.setNameEquipe("FC Toulouse");
        equipe.setAcronym("FCT");
        equipe.setBudget(950000);
        equipe.setJoueurs(List.of(joueur));

        //Simuler la creation de l'équipe avec des joueurs avec la methode du repository
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        //Appel de la méthode à tester
        Equipe returnedEquipe = equipeService.createEquipe(equipe);

        //Vérfie que les éléments crées sont exacts.
        assertEquals("FC Toulouse", returnedEquipe.getNameEquipe());
        assertEquals("FCT", returnedEquipe.getAcronym());
        assertEquals(950000, returnedEquipe.getBudget());
        assertEquals(1, returnedEquipe.getJoueurs().size());// s'assurer qu'il y a un joueur dans l'équipe
        assertEquals(returnedEquipe, returnedEquipe.getJoueurs().get(0).getEquipe()); //s'assure que l'équipe du joueur est bien la meme tester
        //Vérifie que qu'il y a enregistrement de l'équipe avec un joueur.
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testCreateEquipeSansChamps() {

        //Creer une équipe non valide
        Equipe nonValideEqiupe = new Equipe();

        // test
        assertThrows(IllegalArgumentException.class, () -> equipeService.createEquipe(nonValideEqiupe));
    }

    @Test
    void testFindAll() {
        //Création de plusieurs équipe pour vérifier que ça retoune bien toute les équipes

        List<Equipe> testEquipes = List.of(
                new Equipe("FC Lyon", "FCL", 4500000),
                new Equipe("FC Marseille", "FCM", 150000)
        );

        //Simuler la fonction de trouver toutes les équipes
        when(equipeRepository.findAll()).thenReturn(testEquipes);

        //Appel de la méthode à tester
        List<Equipe> result = equipeService.findAll();

        ////Vérfie que les éléments crées sont exacts.
        assertEquals(2, result.size());
        assertEquals("FC Lyon", result.get(0).getNameEquipe());
        assertEquals("FC Marseille", result.get(1).getNameEquipe());
        assertEquals(4500000, result.get(0).getBudget());
        assertEquals(150000, result.get(1).getBudget());
    }

    @Test
    void testFindOne() {

        Equipe testEquipe = new Equipe("FC Toulouse", "FCT", 120000);
        Long id= 1L;

        //Simuler la fonction de trouver une équipe avec son ID.
        when(equipeRepository.findById(id)).thenReturn(Optional.of(testEquipe));

        //Appel de la méthode à tester
        Equipe result = equipeService.findOne(id);

        //Vérfie que les éléments crées sont exacts.
        Assertions.assertNotNull(result);
        assertEquals("FC Toulouse", result.getNameEquipe());
    }

    @Test
    void testFindById() {
        Equipe testEquipe = new Equipe("FC Nice", "FCN", 90000);
        Long id = 2L;

        //Simuler la fonction de trouver une équipe avec son ID.
        when(equipeRepository.findById(id)).thenReturn(Optional.of(testEquipe));

        //Appel de la méthode à tester
        Equipe result = equipeService.findById(2L);

        //Vérfie que les éléments crées sont exacts.
        Assertions.assertNotNull(result);
        assertEquals("FC Nice", result.getNameEquipe());
    }

    @Test
    void testSave() {
        Equipe equipeToSave = new Equipe("FC Bordeaux", "FCB", 110000);

        //Simuler la fonction de crée une équipe sans condition.
        when(equipeRepository.save(equipeToSave)).thenReturn(equipeToSave);

        //Appel de la méthode à tester
        Equipe result = equipeService.save(equipeToSave);

        //Vérfie que les éléments crées sont exacts.
        assertEquals("FC Bordeaux", result.getNameEquipe());
        verify(equipeRepository).save(equipeToSave);
    }

    @Test
    void testDelete() {
        Long idToDelete = 5L;

        //Appel de la méthode à tester
        equipeService.delete(idToDelete);

        verify(equipeRepository).deleteById(idToDelete);
    }

    @Test
    void testGetEquipesPaged() {

        //Crée plusieurs équipes
        Equipe equipe1 = new Equipe("FC Lille", "FCL", 95000);
        Equipe equipe2 = new Equipe("FC Rennes", "FCR", 87000);
        Page<Equipe> testPage = new PageImpl<>(List.of(equipe1, equipe2));

        //Création d'un objet page qui contient les deux équipes et simule une page de résutltats avec les informations des équipes.
        Pageable pageable = PageRequest.of(0, 2, Sort.by("nameEquipe").ascending());

        //Simuler la fonction de pagination.
        when(equipeRepository.findAll(pageable)).thenReturn(testPage);

        //Appel de la méthode à tester
        Page<Equipe> result = equipeService.getEquipesPaged(0, 2, "nameEquipe", "asc");

        //Vérfie que les éléments crées sont exacts.
        assertEquals(2, result.getContent().size());
        assertEquals("FC Lille", result.getContent().get(0).getNameEquipe());
    }
}
