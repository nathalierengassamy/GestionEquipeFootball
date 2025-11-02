package com.testJava.service.interfaces;

import java.util.List;
import com.testJava.entities.Joueur;

public interface IJoueurService {
	List<Joueur> findAll();

	Joueur findOne(Long id);

	Joueur save(Joueur joueur);

	void delete(Long id);
	
	Joueur findBynameJoueur(String nameJoueur);

	Joueur findById(Long id);
}
