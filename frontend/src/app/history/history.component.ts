import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HistoryService } from '../services/history.service';
import { LanguageService } from '../services/language.service';
import { TableModule } from 'primeng/table';
import { CardModule } from 'primeng/card';
import { ScrollerModule } from 'primeng/scroller';
import { TagModule } from 'primeng/tag';

@Component({
  selector: 'app-history',
  standalone: true,
  imports: [CommonModule, TableModule, CardModule, ScrollerModule, TagModule],
  templateUrl: './history.component.html'
})
export class HistoryComponent {
  historyService = inject(HistoryService);
  lang = inject(LanguageService);

  get history() {
    return this.historyService.history;
  }
}