import { Component, OnInit, HostListener } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { NavbarComponent } from './shared/navbar/navbar.component';
import { AuthService } from './core/services/auth.service';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, NavbarComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css',
})
export class AppComponent implements OnInit {
  title = 'logistics-ui';

  constructor(private authService: AuthService) {}

  ngOnInit(): void {
    if (this.authService.isLoggedIn()) {
      this.authService.startTokenExpiryTimer();
      this.authService.resetIdleTimer();
    }
  }

  @HostListener('document:mousemove')
  onMouseMove() {
    this.authService.resetIdleTimer();
  }

  @HostListener('document:keydown')
  onKeyDown() {
    this.authService.resetIdleTimer();
  }

  @HostListener('document:click')
  onClick() {
    this.authService.resetIdleTimer();
  }
}
