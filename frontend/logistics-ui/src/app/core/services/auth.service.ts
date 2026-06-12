import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { LoginRequest } from '../models/login-request.model';
import { Observable } from 'rxjs';
import { BehaviorSubject } from 'rxjs';
import { UserSession } from '../models/user-session.model';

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
  private logoutTimer: any;
  private idleTimer: any;

  /*
  private roleSubject = new BehaviorSubject<string | null>(
    localStorage.getItem('role'),
  );
  role$ = this.roleSubject.asObservable();
  */
  private userSessionSubject = new BehaviorSubject<UserSession | null>(null);

  userSession$ = this.userSessionSubject.asObservable();

  constructor(private http: HttpClient) {
    const existingUser = this.getUserDetailsFromToken();

    if (existingUser) {
      this.userSessionSubject.next(existingUser);
    }
  }

  login(request: LoginRequest): Observable<any> {
    return this.http.post(`${this.baseUrl}/login`, request);
  }

  /*
  saveToken(token: string) {
    localStorage.setItem('token', token);
  }
    */

  /*
  startTokenExpiryTimer(): void {
    const exp = this.getTokenExpiry();

    if (!exp) {
      return;
    }

    const timeout = exp * 1000 - Date.now();

    if (timeout <= 0) {
      this.logout();
      return;
    }

    this.logoutTimer = setTimeout(() => {
      alert('Session expired. Please login again.');
      this.logout();
      location.href = '/user-login';
    }, timeout);
  }
    */

  startTokenExpiryTimer(): void {
    if (this.logoutTimer) {
      clearTimeout(this.logoutTimer);
    }

    const exp = this.getTokenExpiry();

    if (!exp) {
      return;
    }

    const timeout = exp * 1000 - Date.now();

    if (timeout <= 0) {
      this.logout();
      return;
    }

    this.logoutTimer = setTimeout(() => {
      alert('Session expired. Please login again.');
      this.logout();
      location.href = '/user-login';
    }, timeout);
  }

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

    // Login timestamp
    localStorage.setItem('loginTime', new Date().toISOString());

    // 🔥 Notify navbar
    //this.roleSubject.next(role);
    const userSession = this.getUserDetailsFromToken();

    if (userSession) {
      this.userSessionSubject.next(userSession);
    }

    this.startTokenExpiryTimer();
  }

  resetIdleTimer(): void {
    if (this.idleTimer) {
      clearTimeout(this.idleTimer);
    }

    this.idleTimer = setTimeout(
      () => {
        alert('Session expired due to inactivity.');

        this.logout();

        location.href = '/user-login';
      },
      10 * 60 * 1000,
    ); // 10 minutes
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

  /*
  logout() {
    localStorage.clear();

    this.roleSubject.next(null);
  }
    */

  logout() {
    if (this.logoutTimer) {
      clearTimeout(this.logoutTimer);
      this.logoutTimer = null;
    }

    localStorage.clear();

    //this.roleSubject.next(null);
    this.userSessionSubject.next(null);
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

  /*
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
    */

  getUserDetailsFromToken() {
    const token = this.getToken();

    if (!token) {
      return null;
    }

    try {
      const payload = JSON.parse(atob(token.split('.')[1]));

      return {
        userId: payload.userId,
        username: payload.sub,
        role: payload.role,
        permissions: payload.permissions || [],
        branchId: Number(payload.branchId),
        regionalId: Number(payload.regionalId),
        issuedAt: payload.iat,
        expiresAt: payload.exp,
      };
    } catch (e) {
      console.error('Invalid JWT token', e);

      return null;
    }
  }

  getLoginTime(): string | null {
    return localStorage.getItem('loginTime');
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

  getTokenExpiry(): number | null {
    const token = this.getToken();

    if (!token) {
      return null;
    }

    try {
      const payload = JSON.parse(atob(token.split('.')[1]));

      return payload.exp ?? null;
    } catch {
      return null;
    }
  }

  isTokenExpired(): boolean {
    const exp = this.getTokenExpiry();

    if (!exp) {
      return true;
    }

    // JWT exp is in seconds
    return Date.now() >= exp * 1000;
  }

  isLoggedIn(): boolean {
    const token = this.getToken();

    return !!token && !this.isTokenExpired();
  }
}
