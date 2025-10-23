import { Injectable } from '@angular/core';
import { Lunette } from './model/lunette.model';

@Injectable({
  providedIn: 'root'
})
export class LunetteService {
  lunettes: Lunette[]; // un tableau de Lunette
  lunette! : Lunette; 

  constructor() {
    this.lunettes = [
      { idLunette: 1, marque: "Ray-Ban", modele: "Aviator", prix: 300 },
      { idLunette: 2, marque: "Gucci", modele: "GG0061S", prix: 450 },
      { idLunette: 3, marque: "Dior", modele: "So Real", prix: 500 }
    ];
  }

  listeLunettes(): Lunette[] {
    return this.lunettes;
  }

  ajouterLunette(lunette: Lunette) {
    this.lunettes.push(lunette);
  }
  supprimerLunette( lunette: Lunette){  
      const index = this.lunettes.indexOf(lunette, 0); 
      if (index > -1) { 
        this.lunettes.splice(index, 1); 
      } 
      //ou Bien
      /*this.produits.forEach((cur, index) => {
         if(prod.idProduit === cur.idProduit) {
               this.produits.splice(index, 1);   
            }
      });*/
    }
    consulterProduit(id:number): Lunette{    
      this.lunette =  this.lunettes.find(p => p.idLunette == id)!; 
      return this.lunette; 
} 
}
