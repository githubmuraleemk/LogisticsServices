import { Component, Input, Output, EventEmitter } from '@angular/core';
import { Router } from '@angular/router';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-customer-card',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './customer-card.component.html',
  styleUrls: ['./customer-card.component.css'],
})
export class CustomerCardComponent {
  @Input() customer: any;
  @Output() clear = new EventEmitter();

  constructor(private router: Router) {}

  proceed() {
    this.router.navigate(['/parcel-booking'], {
      state: { customer: this.customer },
    });
  }
}
