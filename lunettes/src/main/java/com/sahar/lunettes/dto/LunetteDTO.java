package com.sahar.lunettes.dto;

import com.sahar.lunettes.entities.Fournisseur;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LunetteDTO {
	private Long idLunette; 
	private String brand;
    private String modele;
    private double prix;
    private Fournisseur fournisseur;
	public String getMarque() {
		// TODO Auto-generated method stub
		return null;
	}

}
