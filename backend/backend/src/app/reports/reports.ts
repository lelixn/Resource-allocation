
import { Component,OnInit } from '@angular/core';
import { ReportsService } from './reports.service';
import { Chart,registerables } from 'chart.js';

Chart.register(...registerables);

@Component({
  selector: 'app-reports',
  standalone: true,
  imports: [],
  templateUrl: './reports.html',
  styleUrl: './reports.css',
})
export class Reports {
  summary:any={};

 constructor(private reportsService:ReportsService){}

 ngOnInit(){

  this.reportsService.getSummary()
  .subscribe(res=>{

    this.summary=res;

    this.renderCharts();

  });

 }

  renderCharts(){
    // Set global default font color for beautiful dark mode compatibility
    Chart.defaults.color = '#888';
    Chart.defaults.font.family = "'Inter', 'Segoe UI', sans-serif";

    // Primary Pie Chart
    new Chart("usageChart", {
      type: 'doughnut',
      data: {
        labels: ['Allocated', 'Available'],
        datasets: [{
          data: [
            this.summary.allocated || 0,
            this.summary.available || 0
          ],
          backgroundColor: ['#8b5cf6', '#10b981'],
          borderWidth: 0,
          hoverOffset: 4
        }]
      },
      options: {
        responsive: true,
        maintainAspectRatio: false,
        plugins: {
          legend: { position: 'bottom', labels: { padding: 20, usePointStyle: true } }
        },
        cutout: '70%'
      }
    });

    // Secondary Bar Chart
    new Chart("funnelChart", {
      type: 'bar',
      data: {
        labels: ['Total', 'Allocated', 'Available', 'Requests'],
        datasets: [{
          label: 'Volume',
          data: [
            this.summary.totalResources || 0,
            this.summary.allocated || 0,
            this.summary.available || 0,
            this.summary.pendingRequests || 0
          ],
          backgroundColor: [
            'rgba(109, 40, 217, 0.8)',
            'rgba(139, 92, 246, 0.8)',
            'rgba(16, 185, 129, 0.8)',
            'rgba(245, 158, 11, 0.8)'
          ],
          borderRadius: 6
        }]
      },
      options: {
        responsive: true,
        maintainAspectRatio: false,
        plugins: {
          legend: { display: false }
        },
        scales: {
          y: {
            beginAtZero: true,
            grid: { color: 'rgba(255, 255, 255, 0.05)' }
          },
          x: {
            grid: { display: false }
          }
        }
      }
    });
  }
}
