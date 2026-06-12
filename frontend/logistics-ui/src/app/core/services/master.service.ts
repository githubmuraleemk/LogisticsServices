import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

export interface Article {
  articleId?: number;
  articleName: string;
  description: string;
}

export interface Status {
  statusId?: number;
  statusCode: string;
  statusDescription: string;
  statusType: string;
  sequenceOrder: number;
  active: boolean;
}

// RATE CARD
export interface RateCard {
  rateId?: number;
  articleId: number;
  //fromZoneId: number;
  //toZoneId: number;
  fromRegionalId: number;
  toRegionalId: number;
  slabId: number;
  basePrice: number;
  perKgPrice: number;
  effectiveFrom: string; // yyyy-MM-dd
  effectiveTo: string;
  status: string;
}

// WEIGHT SLAB
export interface WeightSlab {
  slabId?: number;
  minWeight: number;
  maxWeight: number;
  description: string;
}

// ZONE MASTER
export interface ZoneMaster {
  zoneId?: number;
  zoneName: string;
  description: string;
}

@Injectable({
  providedIn: 'root',
})
export class MasterService {
  constructor(private http: HttpClient) {}

  baseUrl = 'http://localhost:8093/api/v1';
  articleUrl = 'http://localhost:8095/api/v1/master';
  officeUrl = 'http://localhost:8093/api/v1';
  statusUrl = 'http://localhost:8095/api/v1/master/status';
  rateCardUrl = 'http://localhost:8095/api/v1/master/rate-cards';
  weightSlabUrl = 'http://localhost:8095/api/v1/master/weight-slabs';
  zoneMasterUrl = 'http://localhost:8095/api/v1/master/zone-master';
  customerUrl = 'http://localhost:8097/api/v1';

  getAllBranches() {
    return this.http.get<any[]>(`${this.baseUrl}/office/branch-offices`);
  }
  getRegions() {
    console.log('called getRegions()...');
    return this.http.get<any[]>(`${this.baseUrl}/office/regional-offices`);
    //return this.http.get<any[]>(`${this.officeUrl}/office/regional-offices`);
  }

  getBranches(regionId: number) {
    return this.http.get<any[]>(
      `${this.baseUrl}/office/branch-offices/filter?regionId=${regionId}`,
    );

    /*return this.http.get<any[]>(
      `${this.officeUrl}/office/branch-offices/filter?regionId=${regionId}`,
    );*/
  }

  getCustomers(): Observable<any[]> {
    return this.http.get<any[]>(`${this.customerUrl}/customers`);
  }

  getArticles() {
    return this.http.get<any[]>(`${this.articleUrl}/articles`);
    //return this.http.get<any[]>(`${this.articleUrl}`);
  }

  // ================= ARTICLE =================

  getAllArticles(): Observable<Article[]> {
    return this.http.get<Article[]>(`${this.articleUrl}/articles`);
  }

  getArticleById(id: number): Observable<Article> {
    return this.http.get<Article>(`${this.articleUrl}/articles/${id}`);
  }

  createArticle(payload: Article): Observable<Article> {
    return this.http.post<Article>(`${this.articleUrl}/articles`, payload);
  }

  updateArticle(id: number, payload: Article): Observable<Article> {
    return this.http.put<Article>(`${this.articleUrl}/articles/${id}`, payload);
  }

  deleteArticle(id: number): Observable<void> {
    return this.http.delete<void>(`${this.articleUrl}/articles/${id}`);
  }

  // ================= STATUS =================

  // GET ALL
  getAllStatus() {
    return this.http.get<Status[]>(this.statusUrl);
  }

  // GET BY ID
  getStatusById(id: number) {
    return this.http.get<Status>(`${this.statusUrl}/${id}`);
  }

  // CREATE
  createStatus(data: Status) {
    return this.http.post<Status>(this.statusUrl, data);
  }

  // UPDATE
  updateStatus(id: number, data: Status) {
    return this.http.put(`${this.statusUrl}/${id}`, data);
  }

  // DELETE
  deleteStatus(id: number) {
    return this.http.delete(`${this.statusUrl}/${id}`);
  }

  // ================= RATE CARD =================

  // GET ALL
  getAllRateCards() {
    return this.http.get<RateCard[]>(this.rateCardUrl);
  }

  // GET BY ID
  getRateCardById(id: number) {
    return this.http.get<RateCard>(`${this.rateCardUrl}/${id}`);
  }

  // CREATE
  createRateCard(data: RateCard) {
    return this.http.post<RateCard>(this.rateCardUrl, data);
  }

  // UPDATE
  updateRateCard(id: number, data: RateCard) {
    return this.http.put(`${this.rateCardUrl}/${id}`, data);
  }

  // DELETE
  deleteRateCard(id: number) {
    return this.http.delete(`${this.rateCardUrl}/${id}`);
  }

  // ================= WEIGHT SLAB =================

  // GET ALL
  getAllWeightSlabs() {
    return this.http.get<WeightSlab[]>(this.weightSlabUrl);
  }

  // GET BY ID
  getWeightSlabById(id: number) {
    return this.http.get<WeightSlab>(`${this.weightSlabUrl}/${id}`);
  }

  // CREATE
  createWeightSlab(data: WeightSlab) {
    return this.http.post<WeightSlab>(this.weightSlabUrl, data);
  }

  // UPDATE
  updateWeightSlab(id: number, data: WeightSlab) {
    return this.http.put(`${this.weightSlabUrl}/${id}`, data);
  }

  // DELETE
  deleteWeightSlab(id: number) {
    return this.http.delete(`${this.weightSlabUrl}/${id}`);
  }

  // ================= ZONE MASTER =================

  // ✅ GET ALL
  /*
  getZones() {
    return this.http.get<ZoneMaster[]>(this.zoneMasterUrl);
  }
    */

  // (Optional but Recommended) Add Type Safety Improvement
  getZones(): Observable<ZoneMaster[]> {
    return this.http.get<ZoneMaster[]>(this.zoneMasterUrl);
  }

  // ✅ GET BY ID
  getZoneById(id: number) {
    return this.http.get<ZoneMaster>(`${this.zoneMasterUrl}/${id}`);
  }

  // ✅ CREATE
  createZone(zone: ZoneMaster) {
    return this.http.post<ZoneMaster>(this.zoneMasterUrl, zone);
  }

  // ✅ UPDATE
  updateZone(id: number, zone: ZoneMaster) {
    return this.http.put<ZoneMaster>(`${this.zoneMasterUrl}/${id}`, zone);
  }

  // ✅ DELETE
  deleteZone(id: number) {
    return this.http.delete(`${this.zoneMasterUrl}/${id}`);
  }
}
