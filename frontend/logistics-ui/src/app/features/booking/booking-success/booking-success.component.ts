import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'app-booking-success',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './booking-success.component.html',
  styleUrls: ['./booking-success.component.css'],
})
export class BookingSuccessComponent implements OnInit {
  data: any = null;

  constructor(private router: Router) {}

  ngOnInit(): void {
    // ✅ Read navigation state
    this.data = history.state;

    // ⚠️ Safety check (very important)
    if (!this.data || !this.data.trackingNumber) {
      // If user refreshes page → state is lost
      this.router.navigate(['/customer-search']);
    }
  }
}
