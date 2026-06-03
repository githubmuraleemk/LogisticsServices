import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Parcel, ParcelService } from '../../../core/services/parcel.service';
import {
  TransportService,
  Vehicle,
} from '../../../core/services/transport.service';
import { AuthService } from '../../../core/services/auth.service';
import { MasterService } from '../../../core/services/master.service';

@Component({
  selector: 'app-shift-destination-branch',
  imports: [CommonModule, FormsModule],
  templateUrl: './shift-destination-branch.component.html',
  styleUrls: ['./shift-destination-branch.component.css'],
})
export class ShiftDestinationBranchComponent implements OnInit {
  parcels: Parcel[] = [];
  filteredParcels: Parcel[] = [];
  paginatedParcels: Parcel[] = [];

  regions: any[] = [];
  branches: any[] = [];

  vehicles: Vehicle[] = [];

  selectedVehicle?: Vehicle;
  selectedVehicleId?: number;

  selectedTrackingNumbers: string[] = [];

  destinationBranch = '';
  bookingDate = '';

  currentPage = 1;
  rowsPerPage: number | 'All' = 5;
  totalPages = 0;
  pages: number[] = [];

  showPopup = false;

  constructor(
    private parcelService: ParcelService,
    private authService: AuthService,
    private transportService: TransportService,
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
    const regionalId = this.authService.getRegionalId();

    this.parcelService.getReadyForBranchDispatch(regionalId).subscribe({
      next: (data: Parcel[]) => {
        this.parcels = data;
        this.filteredParcels = [...data];
        this.updatePagination();
      },

      error: (err) => console.error(err),
    });
  }

  loadVehicles(): void {
    this.transportService.getAllVehicles().subscribe({
      next: (data: Vehicle[]) => {
        this.vehicles = data;
      },

      error: (err) => console.error(err),
    });
  }

  applyFilters(): void {
    this.filteredParcels = this.parcels.filter((parcel) => {
      /*
      const branchMatch =
        !this.destinationBranch ||
        parcel.destinationBranchId?.toString().includes(this.destinationBranch);
        */

      const branchName = this.getBranchName(parcel.destinationBranchId);

      const branchMatch =
        !this.destinationBranch ||
        branchName.toLowerCase().includes(this.destinationBranch.toLowerCase());

      const formattedDate = new Date(parcel.bookingDate)
        .toISOString()
        .split('T')[0];

      const dateMatch = !this.bookingDate || formattedDate === this.bookingDate;

      return branchMatch && dateMatch;
    });

    this.currentPage = 1;
    this.updatePagination();
  }

  updatePagination(): void {
    if (this.rowsPerPage === 'All') {
      this.paginatedParcels = [...this.filteredParcels];
      this.pages = [1];
      return;
    }

    this.totalPages = Math.ceil(this.filteredParcels.length / this.rowsPerPage);

    this.pages = Array.from({ length: this.totalPages }, (_, i) => i + 1);

    const start = (this.currentPage - 1) * Number(this.rowsPerPage);

    const end = start + Number(this.rowsPerPage);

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

  toggleParcel(trackingNumber: string, event: any): void {
    if (event.target.checked) {
      this.selectedTrackingNumbers.push(trackingNumber);
    } else {
      this.selectedTrackingNumbers = this.selectedTrackingNumbers.filter(
        (tn) => tn !== trackingNumber,
      );
    }
  }

  toggleMarkAll(event: any): void {
    if (event.target.checked) {
      this.selectedTrackingNumbers = this.paginatedParcels.map(
        (p) => p.trackingNumber,
      );
    } else {
      this.selectedTrackingNumbers = [];
    }
  }

  openPopup(): void {
    if (this.selectedTrackingNumbers.length === 0) {
      alert('Select parcels');
      return;
    }

    this.showPopup = true;
  }

  closePopup(): void {
    this.showPopup = false;
    this.selectedVehicleId = undefined;
    this.selectedVehicle = undefined;
  }

  onVehicleChange(): void {
    this.selectedVehicle = this.vehicles.find(
      (v) => v.vehicleId == this.selectedVehicleId,
    );
  }

  shiftToBranch(): void {
    if (!this.selectedVehicleId) {
      alert('Select vehicle');
      return;
    }

    const selectedParcel = this.parcels.find(
      (p) => p.trackingNumber === this.selectedTrackingNumbers[0],
    );

    const payload = {
      trackingNumbers: this.selectedTrackingNumbers,

      vehicleId: this.selectedVehicleId,

      fromRegionalId: this.authService.getRegionalId(),

      toBranchId: selectedParcel?.destinationBranchId,
    };

    this.parcelService.dispatchToBranchBulk(payload).subscribe({
      next: (response) => {
        alert(response);

        this.closePopup();

        this.loadParcels();

        this.selectedTrackingNumbers = [];
      },

      error: (err) => {
        console.error(err);
        alert('Dispatch failed');
      },
    });
  }

  getRegionName(id: number): string {
    return this.regions.find((r) => r.regionalId === id)?.regionalName || '-';
  }

  getBranchName(id: number): string {
    return this.branches.find((b) => b.branchId === id)?.branchName || '-';
  }
}
