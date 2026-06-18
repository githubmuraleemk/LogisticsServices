import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

interface ResourceCard {
  title: string;
  route: string;
  icon: string;
  category: string;
}

@Component({
  selector: 'app-resource-dashboard',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './resource-dashboard.component.html',
  styleUrls: ['./resource-dashboard.component.css'],
})
export class ResourceDashboardComponent {
  constructor(private router: Router) {}

  cards: ResourceCard[] = [
    // 🏢 Office
    {
      title: 'Regional Office',
      route: '/regional',
      icon: '🏢',
      category: 'office',
    },
    {
      title: 'Branch Office',
      route: '/branch',
      icon: '🏬',
      category: 'office',
    },

    // 📦 Master
    {
      title: 'Article Management',
      route: '/articles',
      icon: '📦',
      category: 'master',
    },
    {
      title: 'Status Management',
      route: '/status',
      icon: '📊',
      category: 'master',
    },
    { title: 'Rate Card', route: '/rate-card', icon: '💰', category: 'master' },

    {
      title: 'Weight Slab',
      route: '/weight-slab',
      icon: '💰',
      category: 'master',
    },

    // 👤 Customer/Admin
    {
      title: 'Customer Management',
      route: '/customers',
      icon: '👤',
      category: 'user',
    },
    { title: 'User Management', route: '/users', icon: '🧑‍💼', category: 'user' },

    // 🚚 Operations
    {
      title: 'Tracking',
      route: '/tracking-admin',
      icon: '📍',
      category: 'operations',
    },
    //{ title: 'Invoice', route: '/invoice', icon: '🧾', category: 'operations' },
    {
      title: 'Parcel Invoice',
      route: '/parcel-invoice',
      icon: '🧾',
      category: 'operations',
    },
    {
      title: 'Payment',
      route: '/payments',
      icon: '💳',
      category: 'operations',
    },

    // 🚛 Transport
    { title: 'Driver', route: '/drivers', icon: '🧑‍✈️', category: 'transport' },
    { title: 'Vehicle', route: '/vehicles', icon: '🚚', category: 'transport' },
  ];

  navigate(route: string) {
    this.router.navigate([route]);
  }

  getCategoryClass(category: string) {
    return {
      office: 'card-office',
      master: 'card-master',
      user: 'card-user',
      operations: 'card-operations',
      transport: 'card-transport',
    }[category];
  }
}
