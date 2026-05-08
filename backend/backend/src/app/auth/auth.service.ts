import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private baseUrl = 'http://localhost:8080/api/auth';

  constructor(private http: HttpClient) {}

  register(data: any) {
  return this.http.post('http://localhost:8080/api/auth/register', data);
}

  login(username: string, password: string) {
  return this.http.post(
    'http://localhost:8080/api/auth/login',
    {
      username: username,
      password: password
    },
    {
      responseType: 'text'
    }
  );
}
}