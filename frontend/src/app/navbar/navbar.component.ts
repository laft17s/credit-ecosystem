import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MenubarModule } from 'primeng/menubar';
import { ButtonModule } from 'primeng/button';
import { TooltipModule } from 'primeng/tooltip';
import { ThemeService } from '../services/theme.service';
import { LanguageService } from '../services/language.service';

import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [CommonModule, MenubarModule, ButtonModule, TooltipModule, RouterModule],
  template: `
    <p-menubar [model]="[]" styleClass="border-none bg-transparent pt-4 pb-2 px-6">
      <ng-template pTemplate="start">
        <div class="flex align-items-center gap-2">
          <i class="pi pi-wallet text-3xl" style="color: var(--primary-color)"></i>
          <span class="font-bold text-2xl text-color">{{ lang.translate('NAV_TITLE') }}</span>
        </div>
      </ng-template>
      <ng-template pTemplate="end">
        <div class="flex gap-2 align-items-center">
          <p-button 
            [routerLink]="['/']"
            [text]="true"
            severity="secondary"
            icon="pi pi-home"
            [pTooltip]="'Simulador'"
            tooltipPosition="bottom">
          </p-button>

          <p-button 
            [routerLink]="['/history']"
            [text]="true"
            severity="secondary"
            icon="pi pi-history"
            [pTooltip]="lang.translate('HISTORY_TITLE')"
            tooltipPosition="bottom">
          </p-button>

          <p-button 
            [icon]="isDark ? 'pi pi-sun' : 'pi pi-moon'" 
            (onClick)="toggleTheme()" 
            [text]="true"
            severity="secondary"
            [pTooltip]="lang.translate('THEME_TOGGLE')"
            tooltipPosition="bottom">
          </p-button>
          
          <p-button 
            [label]="lang.current === 'es' ? 'EN' : 'ES'" 
            (onClick)="toggleLanguage()" 
            [text]="true"
            severity="secondary"
            icon="pi pi-language"
            [pTooltip]="lang.translate('LANG_TOGGLE')"
            tooltipPosition="bottom">
          </p-button>
        </div>
      </ng-template>
    </p-menubar>
  `
})
export class NavbarComponent {
  private themeService = inject(ThemeService);
  lang = inject(LanguageService);
  
  isDark = false;

  toggleTheme() {
    this.isDark = !this.isDark;
    const theme = this.isDark ? 'lara-dark-blue' : 'lara-light-blue';
    this.themeService.switchTheme(theme);
  }

  toggleLanguage() {
    const nextLang = this.lang.current === 'es' ? 'en' : 'es';
    this.lang.setLanguage(nextLang);
  }
}
