package com.sahar.lunettes;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;
import org.springframework.security.crypto.password.PasswordEncoder;



@SpringBootApplication
public class LunettesApplication implements CommandLineRunner {
	@Autowired 
	private RepositoryRestConfiguration repositoryRestConfiguration;

	 @Autowired  
	 PasswordEncoder passwordEncoder; 
	
	 
	 public static void main(String[] args) { 
	  SpringApplication.run(LunettesApplication.class, args); 
	 } 
	   
	 
	 @Override 
	 public void run(String... args) throws Exception { 
	  
	   
	       //System.out.println("Password Encoded BCRYPT :******************** "); 
	       //System.out.println(passwordEncoder.encode("123"));  
	 /*produitService.saveProduit(new Produit("PC Dell", 2600.0, new Date()));  
	 */ 
	   
	 } 
	 @Bean 
	 public ModelMapper modelMapper() 
	 { 
	 return new ModelMapper(); 
	 } 

}

