package com.sahar.lunettes.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.sahar.lunettes.dto.LunetteDTO;
import com.sahar.lunettes.entities.Fournisseur;
import com.sahar.lunettes.entities.Lunette;
import com.sahar.lunettes.repos.FournisseurRepository;
import com.sahar.lunettes.repos.LunetteRepository;
@Service
public class LunetteServiceImpl implements LunetteService {
	
	@Autowired
	LunetteRepository lunetteRepository;
	
	
	@Override
	public Lunette saveLunette(Lunette l) {
		return lunetteRepository.save(l);
		
	}

	@Override
	public Lunette updateLunette(Lunette l) {
		return lunetteRepository.save(l);
		
	}

	@Override
	public void deleteLunette(Lunette l) {
		lunetteRepository.delete(l);

	}

   @Override
	public void deleteLunetteById(Long id) {
		lunetteRepository.deleteById(id);
		
	}

	@Override
	public Lunette getLunette(Long id) {
		return  lunetteRepository.findById(id).get();
	
	}

	@Override
	public List<Lunette> getAllLunettes() {
		return lunetteRepository.findAll();
	}
	

}
