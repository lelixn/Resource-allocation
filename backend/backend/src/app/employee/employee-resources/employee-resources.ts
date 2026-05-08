import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-employee-resources',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './employee-resources.html',
  styleUrls: ['./employee-resources.css']
})
export class EmployeeResourcesComponent implements OnInit {

  resources: any[] = [];

  constructor(private http: HttpClient) {}

  ngOnInit() {
    const username = localStorage.getItem("username");

    this.http.get(`http://localhost:8080/api/my-resources/${username}`).subscribe({
      next: (res: any) => {
        this.resources = res.data || res;
      },
      error: (err: any) => {
        console.log("Error fetching resources:", err);
      }
    });
  }
}