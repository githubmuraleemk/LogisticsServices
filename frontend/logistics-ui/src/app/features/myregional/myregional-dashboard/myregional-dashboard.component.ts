import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { RouterModule } from '@angular/router';

import {
  ParcelService,
  RegionalDashboardCount,
} from '../../../core/services/parcel.service';

import { AuthService } from '../../../core/services/auth.service';

@Component({
  selector: 'app-myregional-dashboard',
  imports: [CommonModule, RouterModule],
  templateUrl: './myregional-dashboard.component.html',
  styleUrl: './myregional-dashboard.component.css',
})
export class MyregionalDashboardComponent implements OnInit {
  bookedCount = 0;
  readyForDestinationCount = 0;
  arrivedCount = 0;
  readyForBranchCount = 0;

  constructor(
    private parcelService: ParcelService,
    private authService: AuthService,
  ) {}

  ngOnInit(): void {
    this.loadDashboardCounts();
  }

  loadDashboardCounts(): void {
    const regionalId = this.authService.getRegionalId();

    this.parcelService.getRegionalDashboardCounts(regionalId).subscribe({
      next: (data: RegionalDashboardCount) => {
        this.bookedCount = data.bookedCount;
        this.readyForDestinationCount = data.readyForDestinationCount;
        this.arrivedCount = data.arrivedCount;
        this.readyForBranchCount = data.readyForBranchCount;
      },

      error: (err) => {
        console.error('Dashboard count load failed', err);
      },
    });
  }
}
