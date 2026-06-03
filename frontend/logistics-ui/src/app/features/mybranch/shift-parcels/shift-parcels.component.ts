import { Component, OnInit } from '@angular/core';
import { Parcel, ParcelService } from '../../../core/services/parcel.service';
import {
  TransportService,
  Vehicle,
} from '../../../core/services/transport.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../../core/services/auth.service';
import { MasterService } from '../../../core/services/master.service';

@Component({
  selector: 'app-shift-parcels',
  imports: [CommonModule, FormsModule],
  templateUrl: './shift-parcels.component.html',
  styleUrls: ['./shift-parcels.component.css'],
})
export class ShiftParcelsComponent implements OnInit {
  parcels: Parcel[] = [];
  filteredParcels: Parcel[] = [];
  paginatedParcels: Parcel[] = [];
  vehicles: Vehicle[] = [];
  selectedParcelIds: number[] = [];
  selectedVehicleId!: number;
  selectedVehicle: Vehicle | null = null;
  selectedDriverId!: number | undefined;
  currentPage = 1;
  rowsPerPage: number | string = 5;
  showPopup = false;
  markAll = false;

  // Search Fields

  trackingNumber = '';
  bookingDate = '';
  destinationRegionId = '';

  regions: any[] = [];
  branches: any[] = [];

  constructor(
    private parcelService: ParcelService,
    private transportService: TransportService,
    private authService: AuthService,
    private masterService: MasterService,
  ) {}

  ngOnInit(): void {
    this.loadParcels();
    this.loadVehicles();
    this.loadRegions();
    this.loadBranches();
  }

  loadRegions(): void {
    this.masterService.getRegions().subscribe({
      next: (data) => {
        this.regions = data;
      },
      error: (err) => console.error(err),
    });
  }

  loadBranches(): void {
    this.masterService.getAllBranches().subscribe({
      next: (data) => {
        this.branches = data;
      },
      error: (err) => console.error(err),
    });
  }

  loadParcels(): void {
    /*
    this.parcelService.getAllParcels().subscribe({
      next: (data: Parcel[]) => {
        this.parcels = data;
        this.filteredParcels = data;

        this.updatePagination();
      },
      */
    const branchId = this.authService.getBranchId();
    console.log('Branch ID....', branchId);
    this.parcelService.getReadyForDispatchParcels(branchId).subscribe({
      next: (data: Parcel[]) => {
        this.parcels = data;
        this.filteredParcels = data;

        this.updatePagination();
      },

      error: (err: any) => {
        console.error(err);
      },
    });
  }

  loadVehicles(): void {
    this.transportService.getAllVehicles().subscribe({
      next: (data: Vehicle[]) => {
        this.vehicles = data;
      },

      error: (err: any) => {
        console.error(err);
      },
    });
  }

  /*
  applyFilters(): void {
    this.filteredParcels = this.parcels.filter((parcel) => {
      return (
        parcel.trackingNumber
          .toLowerCase()
          .includes(this.trackingNumber.toLowerCase()) &&
        parcel.bookingDate.includes(this.bookingDate) &&
        parcel.destinationRegionId.toString().includes(this.destinationRegionId)
      );
    });

    this.currentPage = 1;

    this.updatePagination();
  }
    */

  applyFilters(): void {
    this.filteredParcels = this.parcels.filter((parcel) => {
      const trackingMatch =
        !this.trackingNumber ||
        parcel.trackingNumber
          .toLowerCase()
          .includes(this.trackingNumber.toLowerCase());

      const bookingDateMatch =
        !this.bookingDate || parcel.bookingDate.includes(this.bookingDate);

      const regionName = this.getRegionName(parcel.destinationRegionId);

      const regionMatch =
        !this.destinationRegionId ||
        regionName
          .toLowerCase()
          .includes(this.destinationRegionId.toLowerCase());

      return trackingMatch && bookingDateMatch && regionMatch;
    });

    this.currentPage = 1;

    this.updatePagination();
  }

  updatePagination(): void {
    if (this.rowsPerPage === 'All') {
      this.paginatedParcels = this.filteredParcels;

      return;
    }

    const rows = Number(this.rowsPerPage);

    const start = (this.currentPage - 1) * rows;

    const end = start + rows;

    this.paginatedParcels = this.filteredParcels.slice(start, end);
  }

  onPageChange(page: number): void {
    this.currentPage = page;

    this.updatePagination();
  }

  onRowsPerPageChange(): void {
    this.currentPage = 1;

    this.updatePagination();
  }

  toggleParcel(parcelId: number, event: any): void {
    if (event.target.checked) {
      this.selectedParcelIds.push(parcelId);
    } else {
      this.selectedParcelIds = this.selectedParcelIds.filter(
        (id) => id !== parcelId,
      );
    }
  }

  toggleMarkAll(event: any): void {
    this.markAll = event.target.checked;

    if (this.markAll) {
      this.selectedParcelIds = this.paginatedParcels.map((p) => p.parcelId);
    } else {
      this.selectedParcelIds = [];
    }
  }

  /*
  openPopup(): void {
    if (this.selectedParcelIds.length === 0) {
      alert('Please select at least one parcel');

      return;
    }

    this.showPopup = true;
  }
    */

  openPopup(): void {
    if (this.selectedParcelIds.length === 0) {
      alert('Please select at least one parcel');
      return;
    }

    this.selectedVehicleId = 0;
    this.selectedVehicle = null;
    this.selectedDriverId = undefined;

    this.showPopup = true;
  }

  /*  
closePopup(): void {
    this.showPopup = false;
  }
    */

  closePopup(): void {
    this.showPopup = false;

    this.selectedVehicleId = 0;
    this.selectedVehicle = null;
    this.selectedDriverId = undefined;
  }

  /*  
onVehicleChange(): void {
    const selectedVehicle = this.vehicles.find(
      (v) => v.vehicleId == this.selectedVehicleId,
    );

    if (selectedVehicle) {
      this.selectedDriverId = selectedVehicle.driverId;
    }
  }
    */

  onVehicleChange(): void {
    this.selectedVehicle =
      this.vehicles.find((v) => v.vehicleId == this.selectedVehicleId) || null;

    if (this.selectedVehicle) {
      this.selectedDriverId = this.selectedVehicle.driverId;
    } else {
      this.selectedDriverId = undefined;
    }
  }

  /*
  shiftToRegional(): void {
    const payload = {
      vehicleId: this.selectedVehicleId,
      driverId: this.selectedDriverId,
      parcelIds: this.selectedParcelIds,
    };

    console.log(payload);

    alert('Parcels shifted successfully');

    this.closePopup();
  }
    */

  shiftToRegional(): void {
    const selectedTrackingNumbers = this.parcels
      .filter((parcel) => this.selectedParcelIds.includes(parcel.parcelId))
      .map((parcel) => parcel.trackingNumber);

    const payload = {
      trackingNumbers: selectedTrackingNumbers,
      vehicleId: this.selectedVehicleId,
      //fromBranchId: 1,
      //toRegionalId: 1,
      fromBranchId: this.authService.getBranchId(),
      toRegionalId: this.authService.getRegionalId(),
    };

    console.log('Dispatch Payload:', payload);

    this.parcelService.dispatchParcelBulk(payload).subscribe({
      next: (response: any) => {
        //alert('Parcels shifted successfully');
        alert(response.message);
        this.closePopup();
        this.selectedParcelIds = [];
        this.loadParcels();
      },

      error: (err: any) => {
        console.error('Bulk dispatch failed', err);
        alert('Failed to shift parcels');
      },
    });
  }

  get totalPages(): number {
    if (this.rowsPerPage === 'All') {
      return 1;
    }

    return Math.ceil(this.filteredParcels.length / Number(this.rowsPerPage));
  }

  get pages(): number[] {
    return Array(this.totalPages)
      .fill(0)
      .map((x, i) => i + 1);
  }

  getRegionName(id: number): string {
    return this.regions.find((r) => r.regionalId === id)?.regionalName || '-';
  }

  getBranchName(id: number): string {
    return this.branches.find((b) => b.branchId === id)?.branchName || '-';
  }
}
