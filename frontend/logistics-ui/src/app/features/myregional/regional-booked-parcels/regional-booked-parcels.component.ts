import { Component, OnInit } from '@angular/core';
import { ParcelService, Parcel } from '../../../core/services/parcel.service';
import { AuthService } from '../../../core/services/auth.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MasterService } from '../../../core/services/master.service';

@Component({
  selector: 'app-regional-booked-parcels',
  imports: [CommonModule, FormsModule],
  standalone: true,
  templateUrl: './regional-booked-parcels.component.html',
  styleUrls: ['./regional-booked-parcels.component.css'],
})
export class RegionalBookedParcelsComponent implements OnInit {
  parcels: Parcel[] = [];

  filteredParcels: Parcel[] = [];

  selectedTrackingNumbers: string[] = [];

  branches: any[] = [];

  // Search Fields

  trackingNumber = '';

  fromBranch = '';

  bookingDate = '';

  status = '';

  constructor(
    private parcelService: ParcelService,
    private authService: AuthService,
    private masterService: MasterService,
  ) {}

  ngOnInit(): void {
    this.loadBranches();
    const regionalId = this.authService.getRegionalId();

    this.parcelService.getRegionalBookedParcels(regionalId).subscribe({
      next: (data: Parcel[]) => {
        this.parcels = data;

        this.filteredParcels = data;
      },

      error: (err) => {
        console.error('Failed to load parcels', err);
      },
    });
  }

  loadBranches(): void {
    this.masterService.getAllBranches().subscribe({
      next: (data) => {
        this.branches = data;
      },

      error: (err) => {
        console.error('Failed to load branches', err);
      },
    });
  }

  applyFilters(): void {
    this.filteredParcels = this.parcels.filter((parcel) => {
      const trackingMatch =
        !this.trackingNumber ||
        parcel.trackingNumber
          ?.toLowerCase()
          .includes(this.trackingNumber.toLowerCase());

      /*
          const branchMatch =
        !this.fromBranch ||
        parcel.bookingBranchId?.toString().includes(this.fromBranch);
        */
      const branchName = this.getBranchName(parcel.bookingBranchId);

      const branchMatch =
        !this.fromBranch ||
        branchName.toLowerCase().includes(this.fromBranch.toLowerCase());

      const statusMatch =
        !this.status ||
        parcel.statusName?.toLowerCase().includes(this.status.toLowerCase());

      const bookingDateMatch =
        !this.bookingDate ||
        this.formatDate(parcel.bookingDate) === this.bookingDate;

      return trackingMatch && branchMatch && statusMatch && bookingDateMatch;
    });
  }

  formatDate(date: string): string {
    const d = new Date(date);

    return d.toISOString().split('T')[0];
  }

  toggleParcel(trackingNumber: string, event: any): void {
    if (event.target.checked) {
      this.selectedTrackingNumbers.push(trackingNumber);
    } else {
      this.selectedTrackingNumbers = this.selectedTrackingNumbers.filter(
        (t) => t !== trackingNumber,
      );
    }
  }

  toggleMarkAll(event: any): void {
    if (event.target.checked) {
      this.selectedTrackingNumbers = this.filteredParcels.map(
        (p) => p.trackingNumber,
      );
    } else {
      this.selectedTrackingNumbers = [];
    }
  }

  markArrived(): void {
    if (this.selectedTrackingNumbers.length === 0) {
      alert('Please select parcels');

      return;
    }

    const payload = {
      trackingNumbers: this.selectedTrackingNumbers,

      regionalId: this.authService.getRegionalId(),
    };

    this.parcelService.arriveParcelsBulk(payload).subscribe({
      next: () => {
        alert('Parcels marked as arrived');

        this.ngOnInit();
      },

      error: (err) => {
        console.error('Arrival failed', err);

        alert('Failed to mark arrived');
      },
    });
  }

  getBranchName(branchId: number): string {
    return (
      this.branches.find((b) => b.branchId === branchId)?.branchName || '-'
    );
  }
}
