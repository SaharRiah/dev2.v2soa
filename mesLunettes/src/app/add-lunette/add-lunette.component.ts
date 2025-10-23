import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms'; 
import { Lunette } from '../model/lunette.model';
import { LunetteService } from '../lunette.service';
@Component({
  selector: 'app-add-lunette',
  imports: [FormsModule],
  templateUrl: './add-lunette.component.html',
  styleUrl: './add-lunette.component.css'
})
export class AddLunetteComponent {
   newLunette = new Lunette();
   constructor(private lunetteService: LunetteService) { } 
   addLunette(){ 
    //console.log(this.newLunette);
    this.lunetteService.ajouterLunette(this.newLunette);  
  } 

}
