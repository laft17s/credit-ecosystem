import { Injectable, Inject } from '@angular/core';
import { DOCUMENT } from '@angular/common';

@Injectable({
  providedIn: 'root'
})
export class ThemeService {

  constructor(@Inject(DOCUMENT) private document: Document) {}

  switchTheme(theme: string) {
    let themeLink = this.document.getElementById('app-theme') as HTMLLinkElement;

    if (themeLink) {
        const url = `https://cdn.jsdelivr.net/npm/primeng@17.18.15/resources/themes/${theme}/theme.css`;
        themeLink.href = url;
        
        // Move to the end of head to ensure higher priority
        this.document.head.appendChild(themeLink);

        // Toggle dark-mode class on body for custom CSS variables
        if (theme.includes('dark')) {
          this.document.body.classList.add('dark-mode');
        } else {
          this.document.body.classList.remove('dark-mode');
        }
    } else {
        console.error('Could not find app-theme element!');
    }
  }
}
