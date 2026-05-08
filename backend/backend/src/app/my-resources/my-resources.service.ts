import { Injectable } from "@angular/core";
import { HttpClient } from "@angular/common/http";

@Injectable({ providedIn: 'root' })
export class MyResourcesService {

  private API="http://localhost:8080/api/my-resources";

  constructor(private http:HttpClient){}

  getMyResources(username: string) {
    return this.http.get<any>(this.API + "/" + username);
  }

}