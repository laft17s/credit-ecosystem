import { Injectable, signal } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class HistoryService {
  private historySignal = signal<any[]>([]);

  get history() {
    return this.historySignal();
  }

  addRecord(record: any) {
    this.historySignal.update((h: any[]) => [record, ...h]);
  }
}