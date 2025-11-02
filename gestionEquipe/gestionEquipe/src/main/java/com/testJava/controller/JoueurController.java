package com.testJava.controller;

import java.util.List;

import com.testJava.entities.Equipe;
import com.testJava.repositories.EquipeRepository;
import com.testJava.service.interfaces.IEquipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.testJava.entities.Joueur;
import com.testJava.service.interfaces.IJoueurService;

@RestController
@RequestMapping("/joueurs")
public class JoueurController {
	@Autowired
    IJoueurService joueurService;

	@Autowired
	IEquipeService equipeService;
	/**
	 * Cette méthode affiche une liste des joueurs crées.
	 * @return Une liste des joueurs crées.
	 */
	@GetMapping
	public List<Joueur> findAll() {
		return joueurService.findAll();
	}

	/**
	 * Cette méthode affiche un joueur en passant par son ID.
	 * @param id
	 * @return un joueur à partir de son ID.
	 */
	@GetMapping("/{idJoueurs}")
	public Joueur findOne(@PathVariable("idJoueurs") Long id) {
		return joueurService.findOne(id);
	}

	/**
	 * Cette méthode crée un joueur.
	 * @param joueur
	 * @return un joueur crée.
	 */
	@PostMapping
	public ResponseEntity<?> saveJoueur(@RequestBody Joueur joueur) {
		try {
			Joueur saved = joueurService.save(joueur);
			return ResponseEntity.status(HttpStatus.CREATED).body(saved);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
	}

	/**
	 * Cette méthode permet de supprimer un joueur.
	 * @param id
	 */
	@DeleteMapping("/{idJoueurs}")
	public void deleteJoueur(@PathVariable("idJoueurs") Long id) {
		joueurService.delete(id);
	}

	/**
	 * Cette méthode permet de mettre à jour les données d'un joueur.
	 * @param id
	 * @param joueur
	 * @return un joueur modifiée.
	 */
	@PutMapping("/{idJoueurs}")
	public Joueur updateJoueurWithPut(@PathVariable("idJoueurs") Long id,
										   @RequestBody Joueur joueur) { //
		Joueur currentJoueur = joueurService.findOne(id);
		System.out.println(currentJoueur.toString());
		currentJoueur.setNameJoueur(joueur.getNameJoueur());
		currentJoueur.setPosition(joueur.getPosition());
		return joueurService.save(currentJoueur);
	}

	/**
	 * Cette méthode permet de créer un joueur et de l'ajouter à une équipe.
	 * @param equipeId
	 * @param joueur
	 * @return Le joueur crée.
	 */
	@PostMapping("/equipe/{equipeId}")
	public Joueur addJoueur(@PathVariable("equipeId") Long equipeId, @RequestBody Joueur joueur) {
		Equipe equipe = equipeService.findById(equipeId);
		joueur.setEquipe(equipe);
		return joueurService.save(joueur);
	}

	/**
	 * Cette méthode permet d'ajouter un joueur existant à une équipe existante.
	 * @param equipeId
	 * @param joueurId
	 * @return le joueur ajouter à l'équipe.
	 */
	@PutMapping("/{idJoueurs}/equipe/{idEquipe}")
	public Joueur addExistingJoueurToExistingEquipe(@PathVariable("idEquipe") Long equipeId, @PathVariable("idJoueurs") Long joueurId) {
		Joueur joueur = joueurService.findById(joueurId);
		Equipe equipe = equipeService.findById(equipeId);
		joueur.setEquipe(equipe);
		return joueurService.save(joueur);
	}
}
