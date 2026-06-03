import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import {
  ParcelDetails,
  ParcelService,
} from '../../core/services/parcel.service';
import { Location } from '@angular/common';

@Component({
  selector: 'app-parcel-details',
  imports: [CommonModule],
  templateUrl: './parcel-details.component.html',
  styleUrls: ['./parcel-details.component.css'],
})
export class ParcelDetailsComponent implements OnInit {
  parcel!: ParcelDetails;

  loading = true;

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private parcelService: ParcelService,
    private location: Location,
  ) {}

  ngOnInit(): void {
    const parcelId = Number(this.route.snapshot.paramMap.get('parcelId'));

    //this.loadParcelDetails(parcelId);
    console.log('ParcelDetails parcelId:', parcelId);

    if (parcelId) {
      this.loadParcelDetails(parcelId);
    }
  }

  loadParcelDetails(id: number): void {
    this.loading = true;

    this.parcelService.getParcelDetails(id).subscribe({
      next: (data: ParcelDetails) => {
        this.parcel = data;

        this.loading = false;
      },

      error: (err) => {
        console.error(err);

        this.loading = false;

        alert('Unable to load parcel details');
      },
    });
  }

  /*
  close(): void {
    this.router.navigate(['../'], {
      relativeTo: this.route,
    });
  }
    */

  close(): void {
    this.location.back();
  }
}
