import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';
import { OfficeService } from '../../core/services/office.service';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [CommonModule, RouterLink],
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.css'],
})
export class NavbarComponent implements OnInit {
  //role: string | null = null;

  username = '';
  role = '';
  regionalOffice = '';
  branchOffice = '';
  loginTime = '';
  sessionRemaining = 0;

  constructor(
    private router: Router,
    private auth: AuthService,
    private officeService: OfficeService,
  ) {
    /*
    this.auth.role$.subscribe((role) => {
      this.role = role;
    });
    */
  }

  private loadUserSession(user: any): void {
    console.log('*** USER SESSION ***', user);
    this.username = user.username;
    this.role = user.role;
    this.loginTime = this.auth.getLoginTime() || '';
    //this.regionalOffice = this.getRegionalName(user.regionalId);
    //this.branchOffice = this.getBranchName(user.branchId);
    this.loadSessionRemaining();
    if (user.regionalId) {
      this.officeService.getRegionById(user.regionalId).subscribe({
        next: (regional) => {
          this.regionalOffice = regional.regionalName;
        },
        error: () => {
          this.regionalOffice = '-';
        },
      });
    }
    if (user.branchId) {
      this.officeService.getBranchById(user.branchId).subscribe({
        next: (branch) => {
          this.branchOffice = branch.branchName;
        },
        error: () => {
          this.branchOffice = '-';
        },
      });
    }
  }

  /*  
ngOnInit(): void {
    const user = this.auth.getUserDetailsFromToken();

    console.log('JWT USER:', user);

    if (user) {
      this.username = user.username || '';

      this.role = user.role || '';

      // Temporary mappings
      // Replace with API calls later

      this.regionalOffice = this.getRegionalName(user.regionalId);

      this.branchOffice = this.getBranchName(user.branchId);
    }

    this.loginTime = this.auth.getLoginTime() || '';

    console.log('USERNAME:', this.username);
    console.log('ROLE:', this.role);
    console.log('REGIONAL OFFICE:', this.regionalOffice);
    console.log('BRANCH OFFICE:', this.branchOffice);
    console.log('LOGIN TIME:', this.loginTime);

    this.loadSessionRemaining();

    // Refresh countdown every minute
    setInterval(() => {
      this.loadSessionRemaining();
    }, 60000);
  }
    */
  ngOnInit(): void {
    this.auth.userSession$.subscribe((user) => {
      if (user) {
        this.loadUserSession(user);
      } else {
        this.username = '';
        this.role = '';
        this.regionalOffice = '';
        this.branchOffice = '';
        this.loginTime = '';
      }
    });

    setInterval(() => {
      this.loadSessionRemaining();
    }, 60000);
  }

  loadSessionRemaining(): void {
    const exp = this.auth.getTokenExpiry();

    if (!exp) {
      this.sessionRemaining = 0;
      return;
    }

    this.sessionRemaining = Math.max(
      0,
      Math.floor((exp * 1000 - Date.now()) / (1000 * 60)),
    );
  }

  formattedLoginTime(): string {
    if (!this.loginTime) {
      return '';
    }

    return new Date(this.loginTime).toLocaleString('en-IN', {
      dateStyle: 'medium',
      timeStyle: 'short',
    });
  }

  /*
  getRegionalName(id: number): string {
    switch (id) {
      case 1:
        return 'Salem';
      case 2:
        return 'Trichy';
      case 3:
        return 'Chennai';
      case 4:
        return 'Coimbatore';
      case 5:
        return 'Bangalore';
      default:
        return '-';
    }
  }

  getBranchName(id: number): string {
    switch (id) {
      case 1:
        return 'Salem-Junction';
      case 2:
        return 'Salem-BusStand';
      case 3:
        return 'Bangalore-Junction';
      case 4:
        return 'Chennai-TNagar';
      default:
        return '-';
    }
  }
    */

  isLoggedIn(): boolean {
    return this.auth.isLoggedIn();
  }

  logout(): void {
    this.auth.logout();
    this.router.navigate(['/']);
  }
}
