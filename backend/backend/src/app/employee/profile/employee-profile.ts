import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-profile',
  standalone:true,
  imports:[CommonModule,FormsModule],
  templateUrl:'./employee-profile.html',
  styleUrls:['./employee-profile.css']
})
export class ProfileComponent implements OnInit {

  username = 'Employee';
  email = 'employee@company.com';

  avatarUrl:any = null;

  editMode = false;

  showPasswordModal = false;

  newPassword = '';

  activities = [
    'Logged in today',
    'Requested Hardware',
    'Viewed Analytics'
  ];

  ngOnInit() {
    this.username = localStorage.getItem('username') || 'Employee';
    this.email = localStorage.getItem('profileEmail') || 'employee@company.com';
    this.avatarUrl = localStorage.getItem('profileAvatar') || null;
  }

  uploadAvatar(event:any){
    const file = event.target.files[0];
    if(!file) return;

    const reader = new FileReader();
    reader.onload = ()=>{
      this.avatarUrl = reader.result;
      localStorage.setItem('profileAvatar', this.avatarUrl);
    }
    reader.readAsDataURL(file);
  }

  saveProfile(){
    localStorage.setItem('username', this.username);
    localStorage.setItem('profileEmail', this.email);
    this.editMode=false;
  }

  openPasswordModal(){
    this.showPasswordModal=true;
  }

  changePassword(){
    this.showPasswordModal=false;
    this.newPassword='';
  }

}