package com.sahar.lunettes.restcontrollers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.sahar.lunettes.entities.Lunette;
import com.sahar.lunettes.service.LunetteService;
import org.springframework.web.bind.annotation.RequestMethod;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class LunetteRESTController {

		@Autowired
		LunetteService lunetteService;
		
		@RequestMapping(path="all",method =RequestMethod.GET)
		public List<Lunette> getAllLunettes() {
			return lunetteService.getAllLunettes();
		 } 		
		
		@RequestMapping(value="/getbyid/{id}",method = RequestMethod.GET)
		//@GetMapping("/getbyid/{id}")
		public Lunette getLunetteById(@PathVariable("id") Long id) {	
			return lunetteService.getLunette(id);
	    }
		
		@RequestMapping(value="/addlun",method = RequestMethod.POST)
		//@PostMapping("/addprod")
		public Lunette createLunette(@RequestBody Lunette lunette) {
			return lunetteService.saveLunette(lunette);
		}

		@RequestMapping(value="/updatelun",method = RequestMethod.PUT)
		//@PutMapping("/updateprod")
		public Lunette updateLunette(@RequestBody Lunette lunette) {
			return lunetteService.updateLunette(lunette);
		}

		@RequestMapping(value="/dellun/{id}",method = RequestMethod.DELETE)
		//@DeleteMapping("/delprod/{id}")
		public void deleteLunette(@PathVariable("id") Long id)
		{
			lunetteService.deleteLunetteById(id);
		}
	

	}

