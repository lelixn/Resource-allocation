import { Component } from '@angular/core';
import { RequestsService } from './requests.service';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-requests',
  imports: [CommonModule],
  templateUrl: './requests.html',
  styleUrl: './requests.css',
})
export class Requests {
  requests:any[]=[];

constructor(private requestsService:RequestsService){}



ngOnInit() {
  this.load();
}

load() {
  this.requestsService.getAll().subscribe((res: any) => {
    this.requests = res;
  });
}

approve(r: any) {
  this.requestsService.approve({
    id: r.id,
    resourceId: r.resourceId,
    username: r.username
  }).subscribe(() => this.load());
}

reject(r: any) {
  this.requestsService.reject({
    id: r.id
  }).subscribe(() => this.load());
}
}
