import { Routes } from '@angular/router';
import { LunettesComponent } from './lunettes/lunettes.component';
import { AddLunetteComponent } from './add-lunette/add-lunette.component';
import { UpdateLunetteComponent } from './update-lunette/update-lunette.component';
import { UserProfileComponent } from './user-profile/user-profile.component';
import { canActivateAuthRole } from './guards/auth-role.guard';
import { ForbiddenComponent } from './forbidden/forbidden.component';
export const routes: Routes = [
    {path: "lunettes", component : LunettesComponent,
        canActivate: [canActivateAuthRole],     
         data: { role: 'ADMIN' } 
    } ,
    {path: "add-lunette", component : AddLunetteComponent} ,
    {path: "updateLunette/:id",  component: UpdateLunetteComponent},
    { path: 'profile', component: UserProfileComponent,},
    {path:"forbidden" , component : ForbiddenComponent} ,
    {path: "", redirectTo: "lunettes", pathMatch: "full"} 


];
