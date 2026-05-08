import { Component } from '@angular/core';
import { ActivityService } from './activity.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-activity',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './activity.html',
  styleUrl: './activity.css',
})
export class Activity {
  activities: any[] = [];

  constructor(private activityService: ActivityService) {}

  ngOnInit() {
    this.activityService.getAll().subscribe({
      next: (res: any) => {
        // Map the backend real data to UI format
        const rawActivities = Array.isArray(res) ? res : (res.data || []);
        
        this.activities = rawActivities.map((a: any) => {
          return {
            action: this.mapActionLabel(a.actionType),
            user: a.username,
            resource: a.resourceName,
            details: a.details,
            date: this.formatDate(a.createdAt),
            type: a.actionType,
            icon: this.getActionIcon(a.actionType)
          };
        });
      },
      error: (err) => console.error('Activity API Error', err)
    });
  }

  mapActionLabel(type: string): string {
    const labels: any = {
      'RESOURCE_ADDED': 'Inventory Added',
      'RESOURCE_DELETED': 'Inventory Removed',
      'REQUEST_CREATED': 'New Request',
      'REQUEST_APPROVED': 'Request Approved',
      'REQUEST_REJECTED': 'Request Denied',
      'RESOURCE_ALLOCATED': 'Allocation',
      'RESOURCE_RETURNED': 'Return'
    };
    return labels[type] || type;
  }

  getActionIcon(type: string): string {
    if (type.includes('ADDED') || type.includes('APPROVED') || type.includes('ALLOCATED')) return 'success';
    if (type.includes('DELETED') || type.includes('REJECTED')) return 'danger';
    if (type.includes('CREATED')) return 'info';
    return 'neutral';
  }

  formatDate(dateObj: any): Date | null {
    if (!dateObj) return null;
    // Spring Boot Jackson often serializes LocalDateTime as arrays [2026, 3, 21, 15, 30]
    if (Array.isArray(dateObj)) {
      return new Date(dateObj[0], dateObj[1] - 1, dateObj[2] || 1, dateObj[3] || 0, dateObj[4] || 0, dateObj[5] || 0);
    }
    return new Date(dateObj);
  }
}
