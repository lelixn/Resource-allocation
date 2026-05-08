import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-settings',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './settings.html',
  styleUrl: './settings.css',
})
export class Settings implements OnInit {
  editMode = false;
  username = localStorage.getItem('username') || 'A';
  role = localStorage.getItem('role') || 'EMPLOYEE';
  email = localStorage.getItem('email') || 'admin@example.com';
  profileImage = localStorage.getItem('profileImage') || '';
  
  darkMode = localStorage.getItem('darkMode') !== 'false';
  emailNotifications = localStorage.getItem('emailNotifications') !== 'false';
  
  showPasswordModal = false;

  newPassword = '';
  confirmPassword = '';
  message = '';

  ngOnInit() {
    this.applyDarkMode();
  }

  saveProfile() {
    localStorage.setItem('username', this.username);
    localStorage.setItem('email', this.email);
    this.editMode = false;
  }
  
  triggerFileInput() {
    document.getElementById('profileImageInput')?.click();
  }

  onImageSelected(event: any) {
    const file = event.target.files[0];
    if (file) {
      const reader = new FileReader();
      reader.onload = (e: any) => {
        this.profileImage = e.target.result;
        localStorage.setItem('profileImage', this.profileImage);
      };
      reader.readAsDataURL(file);
    }
  }

  toggleDarkMode() {
    this.darkMode = !this.darkMode;
    localStorage.setItem('darkMode', String(this.darkMode));
    this.applyDarkMode();
  }

  applyDarkMode() {
    if (this.darkMode) {
      document.body.classList.remove('light-theme');
    } else {
      document.body.classList.add('light-theme');
    }
  }

  toggleEmailNotifications() {
    this.emailNotifications = !this.emailNotifications;
    localStorage.setItem('emailNotifications', String(this.emailNotifications));
  }

  openPasswordModal() {
    this.showPasswordModal = true;
    this.message = '';
    this.newPassword = '';
    this.confirmPassword = '';
  }

  changePassword() {
    if (this.newPassword !== this.confirmPassword) {
      this.message = 'Passwords do not match';
      return;
    }

    if (this.newPassword.length < 6) {
      this.message = 'Password must be at least 6 characters';
      return;
    }

    localStorage.setItem('password', this.newPassword);
    this.message = 'Password updated successfully';
    
    setTimeout(() => {
      this.showPasswordModal = false;
    }, 1500);
  }

  logout() {
    localStorage.clear();
    window.location.href = '/login';
  }
}
