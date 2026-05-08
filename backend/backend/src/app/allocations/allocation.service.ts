import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";

@Injectable({ providedIn: 'root' })
export class AllocationService {

  private API = 'http://localhost:8080/api/allocations';

  constructor(private http: HttpClient) {}

  getAll() {
    return this.http.get('http://localhost:8080/api/allocations');
  }

  allocate(data:any) {
    return this.http.post(this.API + '/allocate', data);
  }

  release(id:number) {
    return this.http.delete(`http://localhost:8080/api/allocations/${id}`);
  }

}