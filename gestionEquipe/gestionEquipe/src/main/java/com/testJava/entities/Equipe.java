package com.testJava.entities;

import java.io.Serializable;
import java.util.List;

import javax.persistence.*;

@Entity
public class Equipe implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idEquipe;
	private String nameEquipe;
	private String acronym;
	private double budget;
	@OneToMany(mappedBy = "equipe", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	private List<Joueur> joueurs;

	public Equipe() {
	}

	public Equipe(String nameEquipe, String acronym, double budget) {
        this.nameEquipe = nameEquipe;
		this.acronym = acronym;
		this.budget = budget;
	}

	public Long getIdEquipe() {
		return idEquipe;
	}

	public void setIdEquipe(Long idEquipe) {
		this.idEquipe = idEquipe;
	}

	public String getNameEquipe() {
		return nameEquipe;
	}

	public void setNameEquipe(String nameEquipe) {
		this.nameEquipe = nameEquipe;
	}

	public String getAcronym() {
		return acronym;
	}

	public void setAcronym(String acronym) {
		this.acronym = acronym;
	}

	public double getBudget() {
		return budget;
	}

	public void setBudget(double budget) {
		this.budget = budget;
	}

	public List<Joueur> getJoueurs() {
		return joueurs;
	}

	public void setJoueurs(List<Joueur> joueurs) {
		this.joueurs = joueurs;
	}

	@Override
	public String toString() {
		return "Equipe{" +
				"idEquipe=" + idEquipe +
				", nameEquipe='" + nameEquipe + '\'' +
				", acronym='" + acronym + '\'' +
				", budget=" + budget +
				", joueurs=" + joueurs +
				'}';
	}
}
