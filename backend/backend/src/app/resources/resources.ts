import { Component, OnInit } from '@angular/core';
import { ResourceService } from './resource.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { getUserRole } from '../core/auth.util';
import { RouterLink } from "@angular/router";

@Component({
  selector: 'app-resources',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterLink],
  templateUrl: './resources.html',
  styleUrl: './resources.css'
})
export class ResourcesComponent implements OnInit {
editResource(resource: any) {

  const newName = prompt("Enter new name:", resource.name);
  const newType = prompt("Enter new type:", resource.type);

  if (!newName || !newType) return;

  const updated = {
    name: newName,
    type: newType
  };

  this.resourceService.updateResource(resource.id, updated)
    .subscribe({
      next: () => {
        this.loadResources();
      },
      error: (err) => {
        console.error(err);
        alert("Update failed");
      }
    });
}
filteredResources() {
  if (!this.searchTerm) return this.resources;

  return this.resources.filter(r =>
    r.name.toLowerCase().includes(this.searchTerm.toLowerCase())
  );
}
searchTerm: any;


  deleteResource(id: number) {

  if (!confirm("Are you sure you want to delete this resource?")) {
    return;
  }

  this.resourceService.deleteResource(id)
    .subscribe({
      next: () => {
        this.loadResources();
      },
      error: () => {
        alert("Delete failed");
      }
    });
}

returnResource(id: number) {

  if (!confirm("Mark this resource as returned?")) return;

  this.resourceService.returnResource(id)
    .subscribe({
      next: () => this.loadResources(),
      error: () => alert("Return failed")
    });
}

  resources: any[] = [];

  userRole: string | null = null;
  newName = '';
  newType = '';

  constructor(private resourceService: ResourceService) {}

  ngOnInit(): void {
    this.userRole = getUserRole();
    this.loadResources();
  }

  loadResources() {
  this.resourceService.getResources().subscribe({
    next: (res: any) => {
      if (res.data) {
        this.resources = res.data;
      } 
      else {
        this.resources = res;
      }

    },
    error: () => {
      alert('Failed to load resources');
    }

    
  });
}

allocate(id: number) {

  const username = prompt("Enter employee username:");

  if (!username) return;

  this.resourceService.allocateResource(id, username)
    .subscribe({
      next: () => this.loadResources(),
      error: () => alert("Allocation failed")
    });
}

toggleStatus(id: number, status: string) {
  const nextStatus = status === 'AVAILABLE' ? 'DEACTIVATED' : 'AVAILABLE';
  const action = nextStatus === 'DEACTIVATED' ? 'deactivate' : 'activate';

  if (!confirm(`Are you sure you want to ${action} this resource?`)) return;

  this.resourceService.updateStatus(id, nextStatus).subscribe({
    next: () => this.loadResources(),
    error: (err) => {
      console.error(err);
      alert(`Failed to ${action} resource`);
    }
  });
}


createResource() {

  const data = {
    name: this.newName,
    type: this.newType
  };

  this.resourceService.createResource(data).subscribe({
    next: () => {
      this.newName = '';
      this.newType = '';
      this.loadResources();
    },
    error: (err) => {
      console.error(err);
      alert('Failed to create resource');
    }
  });

}

}