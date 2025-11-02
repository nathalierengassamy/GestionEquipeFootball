package com.testJava.service.impl;

import java.util.List;

import com.testJava.entities.Joueur;
import com.testJava.repositories.EquipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.testJava.entities.Equipe;
import com.testJava.service.interfaces.IEquipeService;

@Service
public class EquipeService implements IEquipeService {

	@Autowired
	EquipeRepository equipeRepository;

	/**
	 *
	 * @return Une liste de toute les équipes créent.
	 */
	@Override
	public List<Equipe> findAll() {

		return equipeRepository.findAll();
	}

	/**
	 *
	 * @param id
	 * @return retourne une équipe crée en cherchant avec son ID.
	 */
	@Override
	public Equipe findOne(Long id) {

		return equipeRepository.findById(id).orElse(null);
	}

	/**
	 *
	 * @param id
	 * @return une équipe crée avec son ID.
	 */
	@Override
	public Equipe findById(Long id) {
		return equipeRepository.findById(id).orElse(null);
	}

	/**
	 *
	 * @param equipe
	 * @return Crée une équipe sans condition.
	 */
	@Override
	public Equipe save(Equipe equipe) {

		return equipeRepository.save(equipe);
	}

	/**
	 * Cette fonction supprime une équipe.
	 * @param id
	 */
	@Override
	public void delete(Long id) {
		equipeRepository.deleteById(id);
	}

	/**
	 *
	 * @param page
	 * @param size
	 * @param sortBy
	 * @param direction
	 * @return une liste paginée d'équipe contenant une liste des joueurs.
	 */
	@Override
	public Page<Equipe> getEquipesPaged(int page, int size, String sortBy, String direction) {

		Sort sort;

		//Conditions pour déterminer le sens du tri.
		if (direction != null && direction.equals("desc")) {
			sort = Sort.by(sortBy).descending();
		} else {
			sort = Sort.by(sortBy).ascending();;
		}

		//Crée un objet pageable qui regroupe les informations de pagination et de tri.
		Pageable pageable = PageRequest.of(page, size, sort);

		return equipeRepository.findAll(pageable);
	}

	/**
	 *
	 * @param equipe
	 * @return crée une équipe avec ou sans joueurs mais tout les autres champs sont obligatoires
	 */
	public Equipe createEquipe(Equipe equipe) {

		//Si les champs nameEquipe, acronyme et budget ne sont pas présent ça renvoie une exception.
		if (equipe.getNameEquipe() == null || equipe.getNameEquipe().trim().isEmpty()
				|| equipe.getAcronym() == null || equipe.getAcronym().trim().isEmpty()
				|| equipe.getBudget() <= 0) {
			throw new IllegalArgumentException("Les champs nom, acronyme et budget sont obligatoires et doivent être valides.");
		}

		//Si on crée des joueurs en créant l'équipe on lit ces joueurs à l'équipe.
		if (equipe.getJoueurs() != null) {
			for (Joueur joueur : equipe.getJoueurs()) {
				joueur.setEquipe(equipe);
			}
		}

		return equipeRepository.save(equipe);
	}

}
