import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.css'],
})
export class NavbarComponent {
  role: string | null = null;

  constructor(
    private router: Router,
    private auth: AuthService,
  ) {
    // 🔥 Subscribe to role changes
    this.auth.role$.subscribe((role) => {
      this.role = role;
    });
  }

  ngOnInit() {
    // ✅ Ensure role is loaded on refresh
    this.role = this.auth.getRole();
  }

  isLoggedIn(): boolean {
    return !!localStorage.getItem('token');
  }

  logout() {
    //localStorage.clear();
    this.auth.logout(); // ✅ important
    this.router.navigate(['/']);
  }
}
