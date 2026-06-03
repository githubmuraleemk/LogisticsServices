import { Component } from '@angular/core';
import { ParcelDetailsComponent } from '../../../../shared/parcel-details/parcel-details.component';

@Component({
  selector: 'app-booked-parcel-detail',
  standalone: true,
  imports: [ParcelDetailsComponent],
  templateUrl: './booked-parcel-details.component.html',
  styleUrls: ['./booked-parcel-details.component.css'],
})
export class BookedParcelDetailsComponent {}
