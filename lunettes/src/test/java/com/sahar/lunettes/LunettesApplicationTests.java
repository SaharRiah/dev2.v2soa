package com.sahar.lunettes;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.sahar.lunettes.entities.Fournisseur;
import com.sahar.lunettes.entities.Lunette;
import com.sahar.lunettes.repos.LunetteRepository;
import com.sahar.lunettes.service.LunetteService;

@SpringBootTest
class LunettesApplicationTests {

	/*@Autowired
	private LunetteRepository lunetteRepository;
	@Autowired
	private LunetteService lunetteService;

	@Test
	public void testCreateLunette() {
		Lunette lun = new Lunette("Ray-Ban", "Soleil", 700);
		lunetteRepository.save(lun);
	}

	@Test
	public void testFindLunette() {
		Lunette l = lunetteRepository.findById(1L).get();
		System.out.println(l);
	}

	@Test
	public void testUpdateLunette() {
		Lunette l = lunetteRepository.findById(1L).get();
		l.setPrix(1000.0);
		lunetteRepository.save(l);
	}

	@Test
	public void testDeleteLunette() {
		lunetteRepository.deleteById(75L);
		;

	}

	@Test
	public void testListerTousLunette() {
		List<Lunette> lu = lunetteRepository.findAll();
		for (Lunette l : lu) {
			System.out.println(l);
		}
	}

	@Test
	public void testFindByNomLunetteContains() {
		Page<Lunette> luns = lunetteService.getAllLunettesParPage(0, 2);
		System.out.println(luns.getSize());
		System.out.println(luns.getTotalElements());
		System.out.println(luns.getTotalPages());

		luns.getContent().forEach(l -> {
			System.out.println(l.toString());
		});
		
		 //ou bien for (Produit p : prods) { System.out.println(p); }
		 //

	}

	@Test
	public void testFindLunetteByMarque() {
		List<Lunette> luns = lunetteRepository.findByMarque("Ray-Ban");
		for (Lunette l : luns) {
			System.out.println(l);
		}

	}

	@Test
	public void testFindLunetteByMarqueContains() {
		List<Lunette> luns = lunetteRepository.findByMarqueContains("Gu");
		for (Lunette l : luns) {
			System.out.println(l);
		}

	}

	@Test
	public void testfindByNomPrix() {
		List<Lunette> luns = lunetteRepository.findByNomPrix("Oakley", 100.0);
		for (Lunette l : luns) {
			System.out.println(l);
		}
	}

	@Test
	public void testfindByFournisseur() {
		Fournisseur fourn = new Fournisseur();
		fourn.setIdFour(1L);
		List<Lunette> luns = lunetteRepository.findByFournisseur(fourn);
		for (Lunette l : luns) {
			System.out.println(l);
		}
	}
	@Test
	public void testFindByFournisseurIdFour() {
	    List<Lunette> luns = lunetteRepository.findByFournisseurIdFour(1L);
	    for (Lunette l : luns) {
	        System.out.println(l);
	    }
	}
	@Test 
	 public void testfindByOrderByNomProduitAsc() 
	  { 
	  List<Lunette>  luns =  lunetteRepository.findByOrderByMarqueAsc();   
	   for (Lunette l : luns) 
	   { 
	    System.out.println(l); 
	   } 
	  }
	@Test 
	 public void testTrierLunettesMarquesPrix() 
	  { 
	  List<Lunette>  luns = lunetteRepository.trierLunettesMarquesPrix();
	   
	   for (Lunette l : luns) 
	   { 
	    System.out.println(l); 
	   } 
	  }*/
}
