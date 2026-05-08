import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { RequestsService } from '../../requests/requests.service';

@Component({
  selector: 'app-employee-requests',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './employee-requests.html',
  styleUrls: ['./employee-requests.css'],
})
export class EmployeeRequests implements OnInit {

  requests: any[] = [];
  availableResources: any[] = [];
  username = localStorage.getItem('username');
  resourceId = '';
  reason = '';

  constructor(private requestsService: RequestsService, private http: HttpClient) {}

  ngOnInit() {
    this.loadRequests();
    this.loadAvailableResources();
  }

  loadAvailableResources() {
    this.http.get<any>('http://localhost:8080/api/resources').subscribe({
      next: (res) => {
        this.availableResources = res.data || res;
      },
      error: (err) => console.log("ERROR fetching catalog:", err)
    });
  }

  loadRequests() {
    this.requestsService.getAll().subscribe({
      next: (res: any) => {
        const all = res.data || res;
        this.requests = all.filter((r: any) => r.username === this.username);
      },
      error: (err: any) => {
        console.log("ERROR Loading Requests:", err);
        this.requests = [];
      }
    });
  }

  submitRequest() {
    if (!this.resourceId) return;

    this.requestsService.create({
      resourceId: Number(this.resourceId),
      username: this.username
    }).subscribe({
      next: () => {
        this.resourceId = '';
        this.reason = '';
        this.loadRequests();
      },
      error: () => {
        alert("Request failed to submit. Please check resource ID.");
      }
    });
  }
}