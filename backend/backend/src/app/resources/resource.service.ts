import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ResourceService {
  updateResource(id: number, data: any) {
  return this.http.put(
    `http://localhost:8080/api/resources/${id}`,
    data
  );
}

  private baseUrl = 'http://localhost:8080/api/resources';

  constructor(private http: HttpClient) {}

  getResources(): Observable<any> {
    return this.http.get(this.baseUrl);
  }
  createResource(data: any) {
  return this.http.post(
    'http://localhost:8080/api/resources',
    data,
    { responseType: 'json' }
  );
}

deleteResource(id: number) {
  return this.http.delete<any>(`${this.baseUrl}/${id}`);
}

allocateResource(id: number, username: string) {
  return this.http.post(
    `http://localhost:8080/api/allocations/${id}?username=${username}`,
    {}
  );
}

returnResource(id: number) {
  return this.http.put(
    `http://localhost:8080/api/allocations/return/${id}`,
    {}
  );
}

updateStatus(id: number, status: string) {
  return this.http.patch(
    `${this.baseUrl}/${id}/status`,
    { status }
  );
}

getStats() {
  return this.http.get<any>(`${this.baseUrl}/stats`);
}

getAllocations() {
  return this.http.get<any>('http://localhost:8080/api/allocations');
}
}