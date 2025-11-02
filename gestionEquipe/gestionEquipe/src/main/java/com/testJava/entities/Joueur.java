
package com.testJava.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;

import javax.persistence.*;

@Entity
public class Joueur implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idJoueur;
	private String nameJoueur;
	@Column(unique = true)
	private int position;
	@ManyToOne
	@JoinColumn(name = "equipe_id")
	@JsonIgnoreProperties("joueurs")
	private Equipe equipe;

	public Joueur() {
	}

	public Joueur(String nameJoueur, int position) {
		this.idJoueur = idJoueur;
		this.nameJoueur = nameJoueur;
		this.position = position;
	}

	public Long getIdJoueur() {
		return idJoueur;
	}

	public void setIdJoueur(Long idJoueur) {
		this.idJoueur = idJoueur;
	}

	public String getNameJoueur() {
		return nameJoueur;
	}

	public void setNameJoueur(String nameJoueur) {
		this.nameJoueur = nameJoueur;
	}

	public int getPosition() {
		return position;
	}

	public void setPosition(int position) {
		this.position = position;
	}

	public Equipe getEquipe() {
		return equipe;
	}

	public void setEquipe(Equipe equipe) {
		this.equipe = equipe;
	}

	@Override
	public String toString() {
		return "Joueur{" +
				"idJoueur=" + idJoueur +
				", nameJoueur='" + nameJoueur + '\'' +
				", position=" + position +
				", equipe=" + equipe +
				'}';
	}
}
