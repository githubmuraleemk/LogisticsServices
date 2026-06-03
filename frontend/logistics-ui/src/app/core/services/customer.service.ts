import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface CustomerRequest {
  customerType: string;
  name: string;
  companyName?: string;
  mobile: string;
  phone?: string;
  email?: string;
  address?: string;
  city?: string;
  postalCode?: string;
  creditAllowed: boolean;
  creditLimit?: number;
  status: string;
}

export interface CustomerResponse {
  customerId: number;
  customerType: string;
  name: string;
  companyName?: string;
  mobile: string;
  phone?: string;
  email?: string;
  address?: string;
  city?: string;
  postalCode?: string;
  creditAllowed: boolean;
  creditLimit?: number;
  status: string;
}

@Injectable({
  providedIn: 'root',
})
export class CustomerService {
  private baseUrl = 'http://localhost:8097/api/v1/customers';

  constructor(private http: HttpClient) {}

  getAll(): Observable<CustomerResponse[]> {
    return this.http.get<CustomerResponse[]>(this.baseUrl);
  }

  getById(id: number): Observable<CustomerResponse> {
    return this.http.get<CustomerResponse>(`${this.baseUrl}/${id}`);
  }

  create(data: CustomerRequest): Observable<any> {
    return this.http.post(this.baseUrl, data);
  }

  update(id: number, data: CustomerRequest): Observable<any> {
    return this.http.put(`${this.baseUrl}/${id}`, data);
  }

  delete(id: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/${id}`);
  }

  getByMobile(mobile: string) {
    return this.http.get(`${this.baseUrl}/mobile/${mobile}`);
  }

  getByEmail(email: string) {
    return this.http.get(`${this.baseUrl}/email/${email}`);
  }

  /*
  search(params: any) {
    return this.http.get(`${this.baseUrl}/search`, { params });
  }
    */

  search(params: any): Observable<CustomerResponse[]> {
    return this.http.get<CustomerResponse[]>(`${this.baseUrl}/search`, {
      params,
    });
  }
}
