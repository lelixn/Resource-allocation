import { Injectable } from "@angular/core";
import { HttpClient } from "@angular/common/http";


@Injectable({ providedIn: 'root' })
export class RequestsService {

  private API="http://localhost:8080/api/requests";

  constructor(private http:HttpClient){}

  getAll(){
    return this.http.get('http://localhost:8080/api/requests');
  }

  create(data:any){
    return this.http.post('http://localhost:8080/api/requests', data);
  }

  approve(data:any){
    return this.http.post('http://localhost:8080/api/requests/approve', data);
  }

  reject(data:any){
    return this.http.post('http://localhost:8080/api/requests/reject', data);
  }

  createRequest(data:any) {
  return this.http.post('http://localhost:8080/api/requests', data);
}

}