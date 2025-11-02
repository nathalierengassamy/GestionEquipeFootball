package com.testJava.service.impl;

import java.util.List;
import java.util.Optional;

import com.testJava.entities.Equipe;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.testJava.entities.Joueur;
import com.testJava.repositories.JoueurRepository;
import com.testJava.service.interfaces.IJoueurService;

@Service
public class JoueurService implements IJoueurService {
	@Autowired
	JoueurRepository joueurRepository;

	/**
	 *
	 * @return Une liste de tout les joueurs crées.
	 */
	@Override
	public List<Joueur> findAll() {

		return joueurRepository.findAll();
	}

	/**
	 *
	 * @param id
	 * @return un joueur en cherchant avec son ID.
	 */
	@Override
	public Joueur findOne(Long id) {

		return joueurRepository.findById(id).get();
	}

	/**
	 *
	 * @param utilisateur
	 * @return un joueur crée.
	 */
	@Override
	public Joueur save(Joueur utilisateur) {

		return joueurRepository.save(utilisateur);
	}

	/**
	 * Cette méthode supprime un joueur.
	 * @param id
	 */
	@Override
	public void delete(Long id) {
		joueurRepository.deleteById(id);
	}

	/**
	 *
	 * @param nameJoueur
	 * @return un joueur trouver avec son nom.
	 */
	@Override
	public Joueur findBynameJoueur(String nameJoueur) {

		List<Joueur> joueurs = joueurRepository.findByNameJoueur(nameJoueur);
		return joueurs.isEmpty() ? null : joueurs.get(0);
	}

	/**
	 *
	 * @param id
	 * @return un joueur trouver avec son ID.
	 */
	@Override
	public Joueur findById(Long id) {
		return joueurRepository.findById(id).orElse(null);
	}

}
