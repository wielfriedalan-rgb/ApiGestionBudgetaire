package com.gestionBudgetaire.api.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity @Data
@Table(name = "utilisateur")
public class User {

	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name = "nom_utilisateur", nullable = false, unique = true)
	private String username;
	
	@Column(name = "mot_de_passe", nullable = false)
	private String password;
	
}
