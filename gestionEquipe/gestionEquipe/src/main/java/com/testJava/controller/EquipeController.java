package com.testJava.controller;

import java.util.List;

import com.testJava.entities.Joueur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.testJava.entities.Equipe;
import com.testJava.service.interfaces.IEquipeService;

@RestController
@RequestMapping("/equipes")
public class EquipeController {

	@Autowired
    IEquipeService equipeService;

	/**
	 * Cette méthode affiche une liste des équipes crées.
	 * @return Une liste des équipes crées.
	 */
	@GetMapping
	public List<Equipe> findAll() {
		return equipeService.findAll();
	}

	/**
	 * Cette méthode affiche une équipe en passant par son ID.
	 * @param id
	 * @return une équipe à partir de son ID.
	 */
	@GetMapping("/{idEquipe}")
	public Equipe findOne(@PathVariable("idEquipe") Long id) {
		return equipeService.findOne(id);
	}

	/**
	 * Cette méthode crée une équipe avec ou sans joueurs.
	 * @param equipe
	 * @return une équipe crée.
	 */
	@PostMapping
	public ResponseEntity<?> createEquipe(@RequestBody Equipe equipe) {
		try {
			Equipe saved = equipeService.createEquipe(equipe);
			return ResponseEntity.status(HttpStatus.CREATED).body(saved);
		} catch (IllegalArgumentException e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
		}
	}

	/**
	 * Cette méthode permet de supprimer une équipe.
	 * @param id
	 */
	@DeleteMapping("/{idEquipe}")
	public void deleteEquipe(@PathVariable("idEquipe") Long id) {
		equipeService.delete(id);
	}

	/**
	 * Cette méthode affiche la liste de joueur d'une équipe.
	 * @param idEquipe
	 * @return une liste de joueur.
	 */
	@GetMapping("/{idEquipe}/joueurs")
	public List<Joueur> getJoueursEquipe(@PathVariable("idEquipe") Long idEquipe){
		Equipe equipe = equipeService.findById(idEquipe);
		return equipe.getJoueurs();
	}

	/**
	 * Cette méthode retourne des pages contenant une liste d'équipes qui contiennt chacune sa liste de joueur.
	 * @param page numéro de la page à afficher.
	 * @param size nombre d'éléments par page.
	 * @param sortBy tri, ici sur le nom de l'équipe.
	 * @param direction ascendant ou descendant.
	 * @return
	 */
	@GetMapping("/page")
	public Page<Equipe> getEquipesPageable(
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "5") int size,
			@RequestParam(defaultValue = "nameEquipe") String sortBy,
			@RequestParam(defaultValue = "asc") String direction
	) {
		return equipeService.getEquipesPaged(page, size, sortBy, direction);
	}
}
