import { Component, OnInit } from '@angular/core';
import { Router, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { DashboardService } from './dashboard.service';
import { Chart, registerables } from 'chart.js';
import { getUserRole } from '../core/auth.util';

Chart.register(...registerables);

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './dashboard.html',
  styleUrl: './dashboard.css'
})
export class Dashboard implements OnInit {

  userRole: string | null = null;

  totalResources = 0;
  allocated = 0;
  available = 0;
  totalUsers = 0;
  stats: { total: any; available: any; allocated: any; } | undefined;

  constructor(
    private router: Router,
    private dashboardService: DashboardService
  ) {}

  ngOnInit(): void {

  this.userRole = getUserRole();

  this.dashboardService.getStats().subscribe({
    next: (res: any) => {

      console.log("Dashboard API response:", res);

      this.totalResources = res.totalResources;
      this.allocated = res.allocated;
      this.available = res.available;
      this.totalUsers = res.totalUsers;

      this.stats = {
        total: res.totalResources,
        available: res.available,
        allocated: res.allocated
      };

      this.animateCounters();
      this.renderCharts();
    },
    error: (err) => {
      console.error("Dashboard API error:", err);
    }
  });

}
  animateCounters() {
    // Optional animation logic here
  }

  loadStats() {

    this.dashboardService.getStats().subscribe({
      next: (res) => {

        console.log("Dashboard API response:", res);

        this.totalResources = res.totalResources;
        this.allocated = res.allocated;
        this.available = res.available;
        this.totalUsers = res.totalUsers;

        this.renderCharts();
      },
      error: (err) => {
        console.error("Dashboard API error:", err);
      }
    });

  }

  renderCharts() {

    new Chart('barChart', {
      type: 'bar',
      data: {
        labels: ['Total', 'Available', 'Allocated'],
        datasets: [
          {
            label: 'Resources',
            data: [this.totalResources, this.available, this.allocated],
            backgroundColor: '#8f4dff'
          }
        ]
      },
      options: {
        plugins: {
          legend: { display: false }
        }
      }
    });

  }

  goToResources() {
    this.router.navigate(['/resources']);
  }

  logout() {
    localStorage.removeItem('token');
    this.router.navigate(['']);
  }

}