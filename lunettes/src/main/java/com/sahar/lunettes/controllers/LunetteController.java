package com.sahar.lunettes.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sahar.lunettes.dto.LunetteDTO;
import com.sahar.lunettes.entities.Fournisseur;
import com.sahar.lunettes.entities.Lunette;
import com.sahar.lunettes.service.LunetteService;

import jakarta.validation.Valid;

@Controller
public class LunetteController {

    
    /*@Autowired 
    LunetteService lunetteService; 
    @GetMapping(value = "/") 
    public String welcome() { 
    return "index"; 
    }

    @RequestMapping("/ListeLunettes") 
    public String listeLunettes(ModelMap modelMap, 
        @RequestParam(name = "page", defaultValue = "0") int page, 
        @RequestParam(name = "size", defaultValue = "2") int size) 
    { 
        Page<Lunette> luns = lunetteService.getAllLunettesParPage(page, size); 
        modelMap.addAttribute("lunettes", luns); // ✅ minuscule et cohérent avec la vue
        modelMap.addAttribute("pages", new int[luns.getTotalPages()]);  
        modelMap.addAttribute("currentPage", page);    
        return "listeLunettes";   
    } 

    @RequestMapping("/showCreate") 
    public String showCreate(ModelMap modelMap) 
    { 
    	List<Fournisseur> fourns = lunetteService.getAllFournisseurs();
    	modelMap.addAttribute("lunette", new Lunette()); 
    	modelMap.addAttribute("mode", "new");
    	modelMap.addAttribute("fournisseurs", fourns); 
    	return "formLunette"; 
    }

    @RequestMapping("/saveLunette") 
    public String saveLunette(@Valid Lunette lunette, BindingResult bindingResult,
    		@RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "2") int size) { 
    	int currentPage; 
    	boolean isNew = false;
    	if (bindingResult.hasErrors()) return "formLunette"; 
    	if (bindingResult.hasErrors()) return "formProduit";       
    	if (lunette.getIdLunette()==null) //ajout 
    	isNew=true; 
        lunetteService.saveLunette(lunette); 
        if (isNew) //ajout 
        { 
        Page<Lunette> luns = lunetteService.getAllLunettesParPage(page, size); 
        currentPage = luns.getTotalPages()-1; 
        } 
        else //modif 
        currentPage=page;
        //return "formLunette";
        return ("redirect:/ListeLunettes?page="+currentPage+"&size="+size);
    }

    @RequestMapping("/supprimerLunette")
    public String supprimerLunette(@RequestParam("id") Long id,
                                   ModelMap modelMap,
                                   @RequestParam(name = "page", defaultValue = "0") int page,
                                   @RequestParam(name = "size", defaultValue = "2") int size) {
        
        lunetteService.deleteLunetteById(id);

        Page<Lunette> luns = lunetteService.getAllLunettesParPage(page, size);

        modelMap.addAttribute("lunettes", luns);
        modelMap.addAttribute("pages", new int[luns.getTotalPages()]);
        modelMap.addAttribute("currentPage", page);
        modelMap.addAttribute("size", size);

        return "listeLunettes";
    }


    @RequestMapping("/modifierLunette") 
    public String editerLunette(@RequestParam("id") Long id, ModelMap modelMap,
    		@RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "2") int size) {
    	
        //Lunette lunette = lunetteService.getLunette(id);
    	LunetteDTO lunette = lunetteService.getLunette(id);
        List<Fournisseur> fourns = lunetteService.getAllFournisseurs();
        modelMap.addAttribute("lunette", lunette);
        modelMap.addAttribute("mode", "edit");
        modelMap.addAttribute("fournisseurs", fourns);
        modelMap.addAttribute("page", page);
        modelMap.addAttribute("size", size);
        return "formLunette";  
    } 

    @RequestMapping("/updateLunette") 
    public String updateLunette(@ModelAttribute("lunette") Lunette lunette, ModelMap modelMap) {   
        lunetteService.updateLunette(lunette); 
        //List<Lunette> luns = lunetteService.getAllLunettes();
        List<LunetteDTO> luns = lunetteService.getAllLunettes();
        modelMap.addAttribute("lunettes", luns);  
        return "listeLunettes"; 
    }
   */
}
