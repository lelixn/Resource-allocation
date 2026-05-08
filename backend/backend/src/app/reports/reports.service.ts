import { Injectable } from "@angular/core";
import { HttpClient } from "@angular/common/http";

@Injectable({ providedIn: 'root' })
export class ReportsService {

  private API="http://localhost:8080/api/reports";

  constructor(private http:HttpClient){}

  getSummary(){
    return this.http.get<any>(this.API+"/summary");
  }

}