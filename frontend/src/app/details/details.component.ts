import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { HistoryService } from '../services/history.service';
import { TableModule } from 'primeng/table';
import { CardModule } from 'primeng/card';
import { ButtonModule } from 'primeng/button';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-details',
  standalone: true,
  imports: [CommonModule, TableModule, CardModule, ButtonModule, RouterLink],
  templateUrl: './details.component.html',
  styleUrl: './details.component.css'
})
export class DetailsComponent {
  private historyService = inject(HistoryService);

  get evaluation() {
    return this.historyService.history.length > 0 ? this.historyService.history[0] : null;
  }

  printReport() {
    window.print();
  }
}
