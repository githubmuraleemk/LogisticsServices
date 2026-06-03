import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

/* =========================
   DRIVER INTERFACE
========================= */
export interface Driver {
  driverId?: number;
  name: string;
  mobile: string;
  licenseNumber: string;
  address: string;
  status: string;
}

/* =========================
   VEHICLE INTERFACE
========================= */
export interface Vehicle {
  vehicleId?: number;
  vehicleNumber: string;
  vehicleType: string;
  capacity: number;
  status: string;
  //driverId?: number;
  driverId?: number;
  driverName?: string;
  driverMobile?: string;
}

@Injectable({
  providedIn: 'root',
})
export class TransportService {
  private baseUrl = 'http://localhost:8099/api/v1/drivers';

  constructor(private http: HttpClient) {}

  // ✅ CREATE
  create(driver: Driver): Observable<Driver> {
    return this.http.post<Driver>(this.baseUrl, driver);
  }

  // ✅ GET ALL
  getAll(): Observable<Driver[]> {
    return this.http.get<Driver[]>(this.baseUrl);
  }

  // ✅ GET BY ID
  getById(id: number): Observable<Driver> {
    return this.http.get<Driver>(`${this.baseUrl}/${id}`);
  }

  // ✅ UPDATE
  update(id: number, driver: Driver): Observable<Driver> {
    return this.http.put<Driver>(`${this.baseUrl}/${id}`, driver);
  }

  // ✅ DELETE
  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }

  /* =========================
   VEHICLE APIs
========================= */

  private vehicleUrl = 'http://localhost:8099/api/v1/vehicles';

  // CREATE
  createVehicle(vehicle: Vehicle) {
    return this.http.post<Vehicle>(this.vehicleUrl, vehicle);
  }

  // GET ALL
  getAllVehicles() {
    return this.http.get<Vehicle[]>(this.vehicleUrl);
  }

  // GET BY ID
  getVehicleById(id: number) {
    return this.http.get<Vehicle>(`${this.vehicleUrl}/${id}`);
  }

  // UPDATE
  updateVehicle(id: number, vehicle: Vehicle) {
    return this.http.put<Vehicle>(`${this.vehicleUrl}/${id}`, vehicle);
  }

  // DELETE
  deleteVehicle(id: number) {
    return this.http.delete(`${this.vehicleUrl}/${id}`);
  }
}
