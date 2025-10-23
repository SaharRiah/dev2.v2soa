package com.sahar.lunettes.entities;

import groovyjarjarantlr4.v4.runtime.misc.NotNull;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

@Entity
public class Lunette {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idLunette;
	@NotNull 
	@Size (min = 4,max = 15) 
	private String marque;
    private String modele;
    @Min(value = 10) 
    @Max(value = 10000)
    private double prix;
    @ManyToOne
    private Fournisseur fournisseur;

	    // Constructeur par défaut (obligatoire pour JPA)
	    public Lunette() {
	    	super();
	    }

	    public Lunette(String marque, String modele, double prix) {
	    	super();
	        this.marque = marque;
	        this.modele = modele;
	        this.prix = prix;
	    }

	    // Getters et Setters
	    public Long getIdLunette() {
	        return idLunette;
	    }

	    public void setIdLunette(Long id) {
	        this.idLunette = id;
	    }

	    public String getMarque() {
	        return marque;
	    }

	    public void setMarque(String marque) {
	        this.marque = marque;
	    }

	    public String getModele() {
	        return modele;
	    }

	    public void setModele(String modele) {
	        this.modele = modele;
	    }

	    public double getPrix() {
	        return prix;
	    }

	    public void setPrix(double prix) {
	        this.prix = prix;
	    }

	    // Méthode toString
	    @Override
	    public String toString() {
	        return "Lunette{" +
	                "idLunette=" + idLunette +
	                ", marque='" + marque + '\'' +
	                ", modele='" + modele + '\'' +
	                ", prix=" + prix +
	                '}';
	    }

		public Fournisseur getFournisseur() {
			return fournisseur;
		}

		public void setFournisseur(Fournisseur fournisseur) {
			this.fournisseur = fournisseur;
		}
}


