import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Lunette } from '../model/lunette.model';
import { LunetteService } from '../lunette.service';
import { RouterLink } from '@angular/router';
@Component({
  selector: 'app-lunettes',
  standalone: true,
  imports: [CommonModule,RouterLink],
  templateUrl: './lunettes.component.html',
  styleUrls: ['./lunettes.component.css']
})
export class LunettesComponent {
  lunettes: Lunette[];

  constructor(private LunetteService: LunetteService ) {
    this.lunettes = LunetteService.listeLunettes(); 
  }
  supprimerLunette(l: Lunette) 
{ 
  //console.log(l); 
  let conf = confirm("Etes-vous sûr ?"); 
  if (conf)
    this.LunetteService.supprimerLunette(l); 
} 
}
