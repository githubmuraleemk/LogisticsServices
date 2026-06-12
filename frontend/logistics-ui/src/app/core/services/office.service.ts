import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface RegionalOffice {
  regionalId?: number;
  regionalCode: string;
  regionalName: string;
  city: string;
  state: string;
  postalCode: string;
  address: string;
  phone: string;
  status?: string;
}

export interface BranchOffice {
  branchId?: number;
  regionalId: number;
  branchCode: string;
  branchName: string;
  city: string;
  postalCode: string;
  address: string;
  phone: string;
  status?: string;
}

@Injectable({
  providedIn: 'root',
})
export class OfficeService {
  private baseUrl = 'http://localhost:8093/api/v1/office';

  constructor(private http: HttpClient) {}

  // 🔹 GET ALL
  getAllRegions(): Observable<RegionalOffice[]> {
    return this.http.get<RegionalOffice[]>(`${this.baseUrl}/regional-offices`);
  }

  // 🔹 GET BY ID
  getRegionById(id: number): Observable<RegionalOffice> {
    return this.http.get<RegionalOffice>(
      `${this.baseUrl}/regional-offices/${id}`,
    );
  }

  // 🔹 UPDATE
  updateRegion(
    id: number,
    payload: RegionalOffice,
  ): Observable<RegionalOffice> {
    return this.http.put<RegionalOffice>(
      `${this.baseUrl}/regional-offices/${id}`,
      payload,
    );
  }

  // 🔹 DELETE
  deleteRegion(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/regional-offices/${id}`);
  }

  // 🔹 GET ALL
  getAllBranches() {
    return this.http.get<BranchOffice[]>(`${this.baseUrl}/branch-offices`);
  }

  // 🔹 GET BY ID
  getBranchById(id: number) {
    return this.http.get<BranchOffice>(`${this.baseUrl}/branch-offices/${id}`);
  }

  // 🔹 UPDATE
  updateBranch(id: number, payload: BranchOffice) {
    return this.http.put(`${this.baseUrl}/branch-offices/${id}`, payload);
  }

  // 🔹 DELETE
  deleteBranch(id: number) {
    return this.http.delete(`${this.baseUrl}/branch-offices/${id}`);
  }

  createRegion(region: any) {
    return this.http.post(`${this.baseUrl}/regional-offices`, region);
  }

  createBranch(branch: BranchOffice) {
    return this.http.post(`${this.baseUrl}/branch-offices`, branch);
  }
}
