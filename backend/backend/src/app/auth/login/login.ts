import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { AuthService } from '../auth.service';
import { getUserRole } from '../../core/auth.util';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './login.html',
  styleUrls: ['./login.css'],
})
export class LoginComponent {
  username = '';
  password = '';
  showPassword = false;
  loading = false;
  errorMessage = '';

  constructor(
    private authService: AuthService,
    private router: Router,
  ) {}

  onLogin() {
    if (!this.username || !this.password) {
      this.errorMessage = 'All fields are required.';
      return;
    }

    this.loading = true;
    this.errorMessage = '';

    this.authService.login(this.username, this.password).subscribe({
      next: (token: any) => {
        console.log('TOKEN:', token);

        localStorage.setItem('token', token);

        const payload = JSON.parse(atob(token.split('.')[1]));

        const role = payload.role || payload.roles;

        localStorage.setItem('role', role);
        localStorage.setItem('username', payload.sub);

        if (role === 'ADMIN') {
          this.router.navigate(['/admin/dashboard']);
        } else {
          this.router.navigate(['/employee/dashboard']);
        }

        localStorage.setItem('role', role);
        localStorage.setItem('username', payload.sub);

        this.loading = false;

        if (role === 'ADMIN') {
          this.router.navigate(['/admin/dashboard']);
        } else {
          this.router.navigate(['/employee/dashboard']);
        }
      },

      error: () => {
        this.loading = false;
        this.errorMessage = 'Invalid credentials.';
      },
    });
  }
}

