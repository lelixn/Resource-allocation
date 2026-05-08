import { Component, inject } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { AuthService } from '../auth.service';
import { Router } from '@angular/router';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './register.html',
  styleUrls: ['./register.css']
})
export class RegisterComponent {
navigateToLogin() {
throw new Error('Method not implemented.');
}
  authService = inject(AuthService);
  router = inject(Router);

  username = '';
password = '';
role = 'EMPLOYEE';
loading = false;
errorMessage = '';
successMessage = '';

onRegister() {

  if (!this.username || !this.password) {
    this.errorMessage = "All fields required.";
    return;
  }

  if (this.password.length < 4) {
    this.errorMessage = "Password must be at least 4 characters.";
    return;
  }

  this.loading = true;
  this.errorMessage = '';

  this.authService.register({
    username: this.username,
    password: this.password,
    role: this.role
  }).subscribe({
    next: () => {
      this.loading = false;
      this.successMessage = "Account created successfully!";
      setTimeout(() => this.router.navigate(['/login']), 1500);
    },
    error: () => {
      this.loading = false;
      this.errorMessage = "Registration failed.";
    }
  });
}
}