import { Injectable } from '@angular/core';

import { HttpClient } from '@angular/common/http';

import { Observable } from 'rxjs';

import { Invoice } from '../models/invoice.model';

@Injectable({
  providedIn: 'root',
})
export class InvoiceService {
  private apiUrl = 'http://localhost:8098/api/v1/invoices';

  constructor(private http: HttpClient) {}

  getAllInvoices(): Observable<Invoice[]> {
    return this.http.get<Invoice[]>(this.apiUrl);
  }

  getInvoiceById(id: number): Observable<Invoice> {
    return this.http.get<Invoice>(`${this.apiUrl}/${id}`);
  }

  getInvoiceByParcelId(parcelId: number): Observable<Invoice> {
    return this.http.get<Invoice>(`${this.apiUrl}/parcel/${parcelId}`);
  }

  getInvoiceByTracking(trackingNumber: string): Observable<Invoice> {
    return this.http.get<Invoice>(`${this.apiUrl}/tracking/${trackingNumber}`);
  }
}
