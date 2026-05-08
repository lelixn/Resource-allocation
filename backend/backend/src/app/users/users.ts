import { Component } from '@angular/core';
import { UsersService } from './users.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-users',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './users.html',
  styleUrl: './users.css',
})
export class Users {
toggleRole(user: any) {
  user.role = user.role === 'ADMIN' ? 'EMPLOYEE' : 'ADMIN';
}

users: any[] = [];

constructor(private usersService:UsersService){}

ngOnInit(){
  this.loadUsers();
}

loadUsers(){
  this.usersService.getUsers()
  .subscribe(res=>{
    this.users=res;
  });
}

deleteUser(id:number){

  this.usersService.deleteUser(id)
  .subscribe(()=>{
    this.loadUsers();
  });

}

changeRole(user:any){

  const newRole =
    user.role === 'ADMIN'
      ? 'EMPLOYEE'
      : 'ADMIN';

  this.usersService.updateRole(user.id,newRole)
  .subscribe(()=>{
    this.loadUsers();
  });

}
}
