package com.sahar.lunettes.service;

import java.util.List;


import com.sahar.lunettes.entities.Lunette;

public interface LunetteService {
	
	 Lunette saveLunette(Lunette l);
	 Lunette updateLunette(Lunette l);
	 void deleteLunette(Lunette l);
    void deleteLunetteById(Long id);
	 Lunette getLunette(Long id);
	 List<Lunette> getAllLunettes();
	

}