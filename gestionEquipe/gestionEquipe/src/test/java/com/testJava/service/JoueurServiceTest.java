package com.testJava.service;

import com.testJava.repositories.JoueurRepository;
import com.testJava.service.impl.JoueurService;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.testJava.entities.Joueur;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class JoueurServiceTest {

    @InjectMocks
    private JoueurService joueurService;

    @Mock
    private JoueurRepository joueurRepository;

    @Test
    void testFindAll() {

        //Créer un joueur.
        Joueur testJoueur = new Joueur("Marie", 5);
        Long id = 2L;

        //Simuler la méthode qui retourne la liste de joueur crées.
        when(joueurRepository.findAll()).thenReturn(List.of(testJoueur));

        //Appel de la méthode à tester
        List<Joueur> result = joueurService.findAll();

        //Vérfie que les éléments crées sont exacts.
        assertEquals(1, result.size());
        assertEquals("Marie", result.get(0).getNameJoueur());
    }

    @Test
    void testFindOne() {

        //Créer un joueur.
        Joueur testJoueur = new Joueur("Martin", 10);
        Long id= 1L;

        //Simuler la creation de la recherche d'un joueur avec son ID.
        when(joueurRepository.findById(id)).thenReturn(Optional.of(testJoueur));

        //Appel de la méthode à tester
        Joueur result = joueurService.findOne(id);

        //Vérfie que les éléments crées sont exacts.
        Assertions.assertNotNull(result);
        assertEquals("Martin", result.getNameJoueur());
    }

    @Test
    void testSave() {

        //Créer un joueur.
        Joueur testJoueur = new Joueur("Marvin", 11);

        //Simuler la creation de joueur.
        when(joueurRepository.save(testJoueur)).thenReturn(testJoueur);

        //Appel de la méthode à tester
        Joueur result = joueurService.save(testJoueur);

        //Vérfie que les éléments crées sont exacts.
        assertEquals("Marvin", result.getNameJoueur());
        verify(joueurRepository).save(testJoueur);
    }

    @Test
    void testDelete() {

        Long idToDelete = 5L;

        //Appel de la méthode à tester
        joueurService.delete(idToDelete);

        verify(joueurRepository).deleteById(idToDelete);
    }

    @Test
    void testFindByNameJoueur() {

        //Créer un joueur.
        Joueur testJoueur = new Joueur("Jean Jacques", 11);
        Long id = 12L;

        //Simuler la creation de la recherche d'un joueur avec son nom.
        when(joueurRepository.findByNameJoueur("Jean Jacques")).thenReturn(List.of(testJoueur));

        //Appel de la méthode à tester
        Joueur result = joueurService.findBynameJoueur("Jean Jacques");

        //Vérfie que les éléments crées sont exacts.
        assertNotNull(result);
        assertEquals(11, result.getPosition());
        assertEquals("Jean Jacques", result.getNameJoueur());
    }

    @Test
    void testFindById() {

        //Créer un joueur.
        Joueur testJoueur = new Joueur("Jean", 5);
        Long id = 2L;

        //Simuler la creation de la recherche d'un joueur avec son ID.
        when(joueurRepository.findById(id)).thenReturn(Optional.of(testJoueur));

        //Appel de la méthode à tester
        Joueur result = joueurService.findById(2L);

        //Vérfie que les éléments crées sont exacts.
        assertNotNull(result);
        Assertions.assertEquals("Jean", result.getNameJoueur());
    }
}
