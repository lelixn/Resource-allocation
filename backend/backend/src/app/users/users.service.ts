import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";

@Injectable({ providedIn: 'root' })
export class UsersService {

  private API = 'http://localhost:8080/api/users';

  constructor(private http: HttpClient) {}

  getUsers() {
    return this.http.get<any[]>(this.API);
  }

  deleteUser(id:number) {
    return this.http.delete(this.API + "/" + id);
  }

  updateRole(id:number, role:string) {
    return this.http.put(this.API + "/role", { id, role });
  }

}