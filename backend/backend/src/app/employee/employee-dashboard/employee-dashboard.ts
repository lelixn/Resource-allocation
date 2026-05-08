import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RouterModule } from '@angular/router';
import { RequestsService } from '../../requests/requests.service';

@Component({
  selector: 'app-employee-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './employee-dashboard.html',
  styleUrls: ['./employee-dashboard.css'],
})
export class EmployeeDashboardComponent implements OnInit {
  resourceCount = 0;
  pendingCount = 0;
  approvedCount = 0;

  myResources: any[] = [];
  myRequests: any[] = [];

  username = localStorage.getItem('username');
  pendingRequests: any;
  activities: any;

  today = new Date();
  time = '';

  updateTime() {
    const now = new Date();
    this.time = now.toLocaleTimeString();
  }

  loadData() {
    this.requestsService.getAll().subscribe({
      next: (res: any) => {
        const all = res.data || res;
        this.myRequests = all.filter((r: any) => r.username === this.username);
        this.pendingCount = this.myRequests.filter((r: any) => r.status === 'PENDING').length;
        this.approvedCount = this.myRequests.filter((r: any) => r.status === 'APPROVED').length;
      }
    });
  }

  constructor(private http: HttpClient, private requestsService: RequestsService) {}

  ngOnInit() {
    const username = localStorage.getItem('username');

    this.updateTime();
    setInterval(() => this.updateTime(), 1000);

    this.loadData();
    
    this.http.get<any>(`http://localhost:8080/api/my-resources/${username}`).subscribe({
      next: (res: any) => {
        this.myResources = res.data || res;
        this.resourceCount = this.myResources.length;
      },
      error: (err: any) => {
        console.log("Error fetching dashboard resources:", err);
      }
    });
  }
}
