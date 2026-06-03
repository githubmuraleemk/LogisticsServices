import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { RouterModule } from '@angular/router';

import {
  ParcelService,
  BranchDashboardCount,
} from '../../../core/services/parcel.service';

import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-mybranch-dashboard',
  imports: [CommonModule, RouterModule],
  templateUrl: './mybranch-dashboard.component.html',
  styleUrl: './mybranch-dashboard.component.css',
})
export class MybranchDashboardComponent implements OnInit {
  bookedCount = 0;
  arrivedCount = 0;
  shiftCount = 0;
  readyForDeliveryCount = 0;
  outForDeliveryCount = 0;
  doorDeliveryCount = 0;

  constructor(
    private parcelService: ParcelService,
    private authService: AuthService,
  ) {}

  ngOnInit(): void {
    this.loadDashboardCounts();
  }

  loadDashboardCounts(): void {
    const branchId = this.authService.getBranchId();

    this.parcelService.getBranchDashboardCounts(branchId).subscribe({
      next: (data: BranchDashboardCount) => {
        this.bookedCount = data.bookedCount || 0;
        this.arrivedCount = data.arrivedCount || 0;
        this.shiftCount = data.shiftToRegionalCount || 0;
        this.readyForDeliveryCount = data.readyForDeliveryCount || 0;
        this.outForDeliveryCount = data.outForDeliveryCount || 0;
        this.doorDeliveryCount = data.doorDeliveryCount || 0;
      },

      error: (err) => {
        console.error('Failed to load branch dashboard counts', err);
      },
    });
  }
}
