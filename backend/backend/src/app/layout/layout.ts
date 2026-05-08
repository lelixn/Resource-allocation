import { CommonModule } from '@angular/common';
import { Component, OnInit, HostListener, ElementRef } from '@angular/core';
import { Router, RouterLink, RouterOutlet } from '@angular/router';
import { FormsModule } from '@angular/forms';
import { getUserRole } from '../core/auth.util';
import { ResourceService } from '../resources/resource.service';
import { UsersService } from '../users/users.service';
import { RequestsService } from '../requests/requests.service';

@Component({
  selector: 'app-layout',
  standalone: true,
  imports: [RouterOutlet, RouterLink, CommonModule, FormsModule],
  templateUrl: './layout.html',
  styleUrl: './layout.css',
})
export class Layout implements OnInit {
  isCollapsed = false;
  role = getUserRole();
  username = '';
  
  searchQuery = '';
  showSearchDropdown = false;
  allResources: any[] = [];
  allUsers: any[] = [];
  filteredResources: any[] = [];
  filteredUsers: any[] = [];
  
  showNotifications = false;
  pendingRequests: any[] = [];

  constructor(
    private router: Router,
    private resourceService: ResourceService,
    private usersService: UsersService,
    private requestsService: RequestsService,
    private eRef: ElementRef
  ) {}

  ngOnInit() {
    this.username = localStorage.getItem('username') || 'Admin';
    if (this.role === 'ADMIN') {
      this.resourceService.getResources().subscribe((res: any) => this.allResources = res);
      this.usersService.getUsers().subscribe((res: any) => this.allUsers = res);
      this.requestsService.getAll().subscribe((res: any) => {
        this.pendingRequests = res.filter((r: any) => r.status === 'PENDING').slice(0, 5);
      });
    }
  }

  toggleSidebar(){
    this.isCollapsed = !this.isCollapsed;
  }

  onSearchChange() {
    if (!this.searchQuery.trim()) {
      this.showSearchDropdown = false;
      return;
    }
    const q = this.searchQuery.toLowerCase();
    this.filteredResources = this.allResources.filter(r => r.name?.toLowerCase().includes(q) || r.type?.toLowerCase().includes(q)).slice(0, 5);
    this.filteredUsers = this.allUsers.filter(u => u.username?.toLowerCase().includes(q) || u.email?.toLowerCase().includes(q)).slice(0, 5);
    this.showSearchDropdown = true;
  }

  goToResource() {
    this.showSearchDropdown = false;
    this.router.navigate(['/admin/resources']);
  }
  
  goToUser() {
    this.showSearchDropdown = false;
    this.router.navigate(['/admin/users']);
  }

  toggleNotifications() {
    this.showNotifications = !this.showNotifications;
    this.showSearchDropdown = false;
  }

  @HostListener('document:click', ['$event'])
  clickout(event: Event) {
    if(!this.eRef.nativeElement.contains(event.target)) {
      this.showSearchDropdown = false;
      this.showNotifications = false;
    }
  }

  logout() {
    localStorage.clear();
    window.location.href = '/login';
  }
}
