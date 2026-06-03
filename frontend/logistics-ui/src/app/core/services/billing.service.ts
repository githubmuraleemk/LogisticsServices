import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

/* =========================
   PAYMENT INTERFACE
========================= */
export interface Payment {
  paymentId: number;
  parcelId: number;
  paymentMode: string;
  amount: number;
  paymentStatus: string;
  paymentDate: string; // ISO string
  calculatedAmount: number;
  taxAmount: number;
  totalAmount: number;
}

// 📦 Parcel DTO
export interface Parcel {
  parcelId: number;
  trackingNumber: string;
  weight: number;
  fromCity: number | null;
  toCity: number | null;
}

// 📄 Invoice DTO
export interface Invoice {
  invoiceId: number;
  customerId: number;
  customerName: string;
  invoiceDate: string;
  totalAmount: number;
  paymentStatus: string;
  parcelIds: number[];
  parcels: Parcel[]; // ✅ NEW
}

@Injectable({
  providedIn: 'root',
})
export class BillingService {
  private baseUrl = 'http://localhost:8080/api/v1/billing';
  private paymentUrl = 'http://localhost:8094/api/v1/payments';

  constructor(private http: HttpClient) {}

  calculate(payload: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/calculate`, payload);
  }

  pay(payload: any): Observable<any> {
    return this.http.post(`${this.baseUrl}/pay`, payload);
  }

  // ✅ GET ALL
  getAll(): Observable<Payment[]> {
    return this.http.get<Payment[]>(this.paymentUrl);
  }

  // ✅ GET BY ID
  getById(id: number): Observable<Payment> {
    return this.http.get<Payment>(`${this.paymentUrl}/${id}`);
  }

  // 🌐 API Base URL
  invoiceUrl = 'http://localhost:8080/api/v1/billing/invoices';

  // 📡 APIs
  getAllInvoices() {
    return this.http.get<Invoice[]>(this.invoiceUrl);
  }

  getInvoiceById(id: number) {
    return this.http.get<Invoice>(`${this.invoiceUrl}/${id}`);
  }

  getInvoicesByCustomer(customerId: number) {
    return this.http.get<Invoice[]>(
      `${this.invoiceUrl}/customer/${customerId}`,
    );
  }
}
