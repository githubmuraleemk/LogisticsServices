import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { ParcelResponse } from '../models/parcel-response.model';
import { Observable } from 'rxjs';

export interface Parcel {
  parcelId: number;
  trackingNumber: string;
  customerId: number;
  bookingBranchId: number;
  bookingRegionalId: number;
  destinationRegionId: number;
  destinationBranchId: number;
  articleId: number;
  quantity: number;
  weight: number;
  paymentMode: string;
  deliveryType: string;
  destinationAddress: string;
  contactNumber: string;
  statusId: number | null;
  bookingDate: string;
  statusName?: string;
  // UI checkbox support
  selected?: boolean;
}

export interface ParcelDetails {
  trackingNumber: string;
  customerName: string;
  contactNumber: string;
  bookingDate: string;
  bookingBranchName: string;
  bookingRegionalName: string;
  destinationRegionName: string;
  destinationBranchName: string;
  articleName: string;
  quantity: number;
  weight: number;
  paymentMode: string;
  deliveryType: string;
  statusName: string;
  destinationAddress: string;
  paymentStatus: string;
}

export interface DispatchBulkRequest {
  trackingNumbers: string[];
  vehicleId: number;
  fromBranchId: number;
  toRegionalId: number;
}

export interface RegionalDashboardCount {
  bookedCount: number;
  readyForDestinationCount: number;
  arrivedCount: number;
  readyForBranchCount: number;
}

export interface BranchDashboardCount {
  bookedCount: number;
  arrivedCount: number;
  shiftToRegionalCount: number;
  readyForDeliveryCount: number;
  outForDeliveryCount: number;
  doorDeliveryCount: number;
}

@Injectable({
  providedIn: 'root',
})
export class ParcelService {
  //private baseUrl = 'http://localhost:8080/api';

  private baseUrl = 'http://localhost:8080/api/v1/parcels';

  private dispatchUrl = 'http://localhost:8080/api/v1/parcels/dispatch';

  private apiUrl = 'http://localhost:8080/api/v1/parcels';

  constructor(private http: HttpClient) {}

  /*
  bookParcel(payload: any) {
    return this.http.post('http://localhost:8080/api/parcels', payload);
  }
    */

  bookParcel(payload: any): Observable<ParcelResponse> {
    //return this.http.post<ParcelResponse>(`${this.baseUrl}/parcels`, payload);
    return this.http.post<ParcelResponse>(`${this.baseUrl}`, payload);
  }

  getAllParcels(): Observable<Parcel[]> {
    return this.http.get<Parcel[]>(this.baseUrl);
  }

  getParcelById(parcelId: number): Observable<Parcel> {
    return this.http.get<Parcel>(`${this.baseUrl}/getById/${parcelId}`);
  }

  getParcelDetails(id: number) {
    return this.http.get<ParcelDetails>(`${this.apiUrl}/details/${id}`);
  }

  updateParcel(parcelId: number, parcel: Parcel): Observable<any> {
    return this.http.put(`${this.baseUrl}/${parcelId}`, parcel);
  }

  dispatchParcelBulk(request: DispatchBulkRequest): Observable<any> {
    return this.http.post(`${this.dispatchUrl}/bulk`, request);
  }

  /*
  getReadyForDispatchParcels(): Observable<Parcel[]> {
    return this.http.get<Parcel[]>(`${this.baseUrl}/ready-for-dispatch`);
  }
    */

  getReadyForDispatchParcels(branchId: number): Observable<Parcel[]> {
    return this.http.get<Parcel[]>(
      `${this.baseUrl}/ready-for-dispatch/${branchId}`,
    );
  }

  // ----------------------------------------
  // Regional Booked Parcels
  // ----------------------------------------

  getRegionalBookedParcels(regionalId: number): Observable<Parcel[]> {
    return this.http.get<Parcel[]>(
      `${this.apiUrl}/region/booked/${regionalId}`,
    );
  }

  // ----------------------------------------
  // Bulk Arrive
  // ----------------------------------------

  arriveParcelsBulk(payload: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/arrive/bulk`, payload, {
      responseType: 'text',
    });
  }

  // -----------------------------------------
  // Ready For Destination
  // -----

  getReadyForDestinationParcels(regionalId: number): Observable<Parcel[]> {
    return this.http.get<Parcel[]>(
      `${this.apiUrl}/region/ready-for-destination/${regionalId}`,
    );
  }

  // -----------------------------------------
  // Move To Destination Region (Bulk)
  // -----------------------------------------

  moveToDestinationBulk(payload: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/move-to-region/bulk`, payload, {
      responseType: 'text',
    });
  }

  getDestinationArrivedParcels(regionalId: number): Observable<Parcel[]> {
    return this.http.get<Parcel[]>(
      `${this.apiUrl}/region/arrived/${regionalId}`,
    );
  }

  arriveDestinationBulk(payload: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/arrive-destination/bulk`, payload, {
      responseType: 'text',
    });
  }

  getReadyForBranchDispatch(regionalId: number): Observable<Parcel[]> {
    return this.http.get<Parcel[]>(
      `${this.apiUrl}/region/ready-for-branch/${regionalId}`,
    );
  }

  dispatchToBranchBulk(payload: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/dispatch-to-branch/bulk`, payload, {
      responseType: 'text',
    });
  }

  getArrivedBranchParcels(branchId: number): Observable<Parcel[]> {
    return this.http.get<Parcel[]>(`${this.apiUrl}/branch/arrived/${branchId}`);
  }

  moveToBranchBulk(payload: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/move-to-branch/bulk`, payload, {
      responseType: 'text',
    });
  }

  getReadyForDeliveryParcels(branchId: number): Observable<Parcel[]> {
    return this.http.get<Parcel[]>(
      `${this.apiUrl}/branch/ready-for-delivery/${branchId}`,
    );
  }

  deliverParcel(payload: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/deliver`, payload, {
      responseType: 'text',
    });
  }

  /*
  outForDelivery(payload: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/out-for-delivery`, payload, {
      responseType: 'text',
    });
  }
    */

  outForDelivery(payload: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/out-for-delivery/bulk`, payload, {
      responseType: 'text',
    });
  }

  getOutForDeliveryParcels(branchId: number) {
    return this.http.get<any[]>(
      `${this.baseUrl}/branch/out-for-delivery/${branchId}`,
    );
  }

  getDoorDeliveryParcels(branchId: number) {
    return this.http.get<any[]>(
      `${this.baseUrl}/branch/door-delivery/${branchId}`,
    );
  }

  deliverParcelBulk(payload: any) {
    return this.http.post(`${this.baseUrl}/deliver/bulk`, payload, {
      responseType: 'text',
    });
  }

  // =============================
  // MYREGIONAL DASHBOARD COUNTS
  // =============================

  getRegionalDashboardCounts(
    regionalId: number,
  ): Observable<RegionalDashboardCount> {
    return this.http.get<RegionalDashboardCount>(
      `${this.baseUrl}/dashboard/regional/${regionalId}`,
    );
  }

  getBranchDashboardCounts(branchId: number) {
    return this.http.get<BranchDashboardCount>(
      `${this.apiUrl}/dashboard/branch/${branchId}`,
    );
  }
}
