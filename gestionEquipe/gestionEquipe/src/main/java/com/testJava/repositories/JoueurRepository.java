package com.testJava.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.testJava.entities.Joueur;

@Repository
public interface JoueurRepository extends JpaRepository<Joueur,Long>{
	List<Joueur> findByNameJoueur(String nameJoueur);
	Joueur findById(long id);
}
