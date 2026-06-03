import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { LoginRequest } from '../models/login-request.model';
import { Observable } from 'rxjs';
import { BehaviorSubject } from 'rxjs';

// 👤 Role DTO
export interface Role {
  roleId: number;
  roleName: string;
  description?: string;
}

// 👤 User DTO
export interface User {
  userId: number;
  username: string;
  status: string;
  regionalId?: number;
  branchId?: number;
  createdDate: string;
  role: Role;
  password?: string; // only for create/update
}

@Injectable({
  providedIn: 'root',
})
export class AuthService {
  private baseUrl = 'http://localhost:8080/auth';

  private roleSubject = new BehaviorSubject<string | null>(
    localStorage.getItem('role'),
  );
  role$ = this.roleSubject.asObservable();

  constructor(private http: HttpClient) {}

  login(request: LoginRequest): Observable<any> {
    return this.http.post(`${this.baseUrl}/login`, request);
  }

  /*
  saveToken(token: string) {
    localStorage.setItem('token', token);
  }
    */

  saveToken(token: string) {
    localStorage.setItem('token', token);

    const payload = JSON.parse(atob(token.split('.')[1]));
    const role = payload.role;

    const branchId = payload.branchId;
    const regionalId = payload.regionalId;

    localStorage.setItem('role', role);
    localStorage.setItem('branchId', branchId);
    localStorage.setItem('regionalId', regionalId);

    console.log('ROLE FROM JWT:', role);
    console.log('Branch ID FROM JWT:', branchId);
    console.log('Regional ID FROM JWT:', regionalId);

    // 🔥 Notify navbar
    this.roleSubject.next(role);
  }

  getRole() {
    return localStorage.getItem('role');
  }

  getBranchId(): number {
    return Number(localStorage.getItem('branchId'));
  }

  getRegionalId(): number {
    return Number(localStorage.getItem('regionalId'));
  }

  getToken(): string | null {
    return localStorage.getItem('token');
  }

  logout() {
    localStorage.clear();

    this.roleSubject.next(null);
  }

  /*
  getUserDetailsFromToken() {
    const token = localStorage.getItem('token');

    if (!token) return null;

    const payload = JSON.parse(atob(token.split('.')[1]));

    return {
      userId: payload.userId,
      role: payload.role,
      branchId: payload.branchId,
      regionalId: payload.regionalId,
    };
  }
    */

  getUserDetailsFromToken() {
    const token = localStorage.getItem('token');

    if (!token) return null;

    try {
      const payload = JSON.parse(atob(token.split('.')[1]));

      return {
        username: payload.sub,
        role: payload.role,
        permissions: payload.permissions || [],
        branchId: Number(payload.branchId),
        regionalId: Number(payload.regionalId),
      };
    } catch (e) {
      console.error('Invalid JWT token', e);
      return null;
    }
  }

  // =========================
  // USER APIs
  // =========================

  private USER_API = 'http://localhost:8080/api/v1/users'; // ✅ via gateway

  getAllUsers() {
    return this.http.get<User[]>(this.USER_API);
  }

  getUserById(id: number) {
    return this.http.get<User>(`${this.USER_API}/${id}`);
  }

  /*
  updateUser(id: number, user: User) {
    return this.http.put(`${this.USER_API}/${id}`, user);
  }
    

  updateUser(id: number, user: any) {
    return this.http.put(
      `${this.USER_API}/users/${id}?roleId=${user.role.roleId}`,
      user,
    );
  }
    */

  updateUser(id: number, user: any, roleId: number) {
    return this.http.put(`${this.USER_API}/${id}?roleId=${roleId}`, user);
  }

  /*
  deleteUser(id: number) {
    return this.http.delete(`${this.USER_API}/${id}`);
  }
    */

  deleteUser(id: number) {
    return this.http.delete(`${this.USER_API}/${id}`, { responseType: 'text' });
  }

  createUser(user: any) {
    return this.http.post<any>(`${this.USER_API}`, user);
  }

  /*
  createUser(user: any) {
  return this.http.post(
    `${this.USER_API}?roleId=${user.role.roleId}`,
    user
  );
}
  */

  getAllRoles() {
    return this.http.get<Role[]>('http://localhost:8080/api/v1/roles');
  }
}
