import { Component } from '@angular/core';
import { MyResourcesService } from './my-resources.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterLink, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-my-resources',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './my-resources.html',
  styleUrl: './my-resources.css',
})
export class MyResources {
  resources: any[] = [];
  username: string = '';

  constructor(private myResourcesService: MyResourcesService) {}

  ngOnInit() {
    this.username = localStorage.getItem('username') || '';
    
    if (this.username) {
      this.myResourcesService.getMyResources(this.username as any).subscribe({
        next: (res: any) => {
          this.resources = res.data || res;
        },
        error: (err) => console.error(err)
      });
    }
  }
}
