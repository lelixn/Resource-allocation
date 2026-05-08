import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AllocationService } from './allocation.service';

@Component({
  selector: 'app-allocations',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './allocations.html',
  styleUrl: './allocations.css'
})
export class AllocationsComponent implements OnInit {

  allocations: any[] = [];
  loading = true;
  error = '';

  constructor(private allocationService: AllocationService) {}

  ngOnInit(): void {
    this.loadAllocations();
  }

  // 🔥 Load all allocations
  loadAllocations() {
    this.loading = true;

    this.allocationService.getAll().subscribe({
      next: (res: any) => {

        // handle both formats (res OR res.data)
        this.allocations = res.data || res;

        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.error = "Failed to load allocations";
        this.loading = false;
      }
    });
  }

  // 🔥 Release resource
  release(id: number) {

    const confirmAction = confirm("Release this resource?");

    if (!confirmAction) return;

    this.allocationService.release(id).subscribe({
      next: () => {
        this.loadAllocations(); // refresh UI
      },
      error: (err) => {
        console.error(err);
        alert("Release failed");
      }
    });
  }

  // 🔥 Format date (better UX)
  formatDate(date: string) {
    if (!date) return '';

    return new Date(date).toLocaleString();
  }
}