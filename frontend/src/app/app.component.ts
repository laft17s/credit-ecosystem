import { Component, OnInit, Inject, PLATFORM_ID, inject } from '@angular/core';
import { isPlatformBrowser, CommonModule } from '@angular/common';
import { NavbarComponent } from './navbar/navbar.component';
import { FooterComponent } from './footer/footer.component';
import { RouterModule } from '@angular/router';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { timer } from 'rxjs';
import { switchMap, retry, takeWhile } from 'rxjs/operators';
import { environment } from '../environments/environment';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [NavbarComponent, FooterComponent, RouterModule, CommonModule, HttpClientModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  private http = inject(HttpClient);
  backendReady = false;

  constructor(@Inject(PLATFORM_ID) private platformId: Object) {}

  ngOnInit() {
    if (isPlatformBrowser(this.platformId)) {
      this.checkBackend();
    }
  }

  private checkBackend() {
    // Poll every 2 seconds until backend responds
    timer(0, 2000).pipe(
      switchMap(() => this.http.get(`${environment.apiUrl}/credit-evaluations/ping`)),
      retry(), 
      takeWhile(() => !this.backendReady, true)
    ).subscribe({
      next: (res: any) => {
        if (res && res.status === 'UP') {
          this.backendReady = true;
          this.hideSplashScreen();
        }
      },
      error: () => {}
    });
  }

  private hideSplashScreen() {
    const splash = document.getElementById('splash-screen');
    if (splash) {
      splash.style.opacity = '0';
      splash.style.visibility = 'hidden';
      setTimeout(() => splash.remove(), 500);
    }
  }
}
