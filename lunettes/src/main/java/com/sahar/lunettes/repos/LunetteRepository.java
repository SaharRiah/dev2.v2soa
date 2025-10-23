package com.sahar.lunettes.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.sahar.lunettes.entities.Fournisseur;
import com.sahar.lunettes.entities.Lunette;
@RepositoryRestResource(path = "rest")
public interface LunetteRepository extends JpaRepository<Lunette, Long> {
	List <Lunette> findByMarque(String marque);
	List <Lunette> findByMarqueContains(String marque);
	/*@Query("select l from Lunette l where l.marque like %?1 and l.prix > ?2") //requette JPQL(jpa query language)
	List<Lunette> findByNomPrix (String nom, Double prix); */
	@Query("select l from Lunette l where l.marque like %:m and l.prix > :prix") 
	List<Lunette> findByNomPrix (@Param("m") String nom,@Param("prix") Double prix);
	@Query("select l from Lunette l where l.fournisseur = ?1") 
	List<Lunette> findByFournisseur (Fournisseur fournisseur); 
	
	List<Lunette> findByFournisseurIdFour(Long id);
	
	List<Lunette> findByOrderByMarqueAsc();
	@Query("select l from Lunette l order by l.marque ASC, l.prix DESC") 
	List<Lunette> trierLunettesMarquesPrix (); 


}
