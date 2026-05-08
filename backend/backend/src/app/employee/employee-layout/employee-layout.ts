import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-employee-layout',
  standalone: true,
  imports: [CommonModule, RouterOutlet, RouterLink],
  templateUrl: './employee-layout.html',
  styleUrl: './employee-layout.css',
})
export class EmployeeLayoutComponent implements OnInit {
  username = 'User';
  avatarUrl: any = null;

  ngOnInit() {
    this.username = localStorage.getItem('username') || 'User';
    this.avatarUrl = localStorage.getItem('profileAvatar') || null;
  }

  logout() {
    localStorage.clear();
    window.location.href = '/login';
  }
}
