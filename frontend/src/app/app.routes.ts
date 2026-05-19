import { Routes } from '@angular/router';
import { EvaluationComponent } from './evaluation/evaluation.component';
import { HistoryComponent } from './history/history.component';
import { DetailsComponent } from './details/details.component';

export const routes: Routes = [
  { path: '', component: EvaluationComponent },
  { path: 'history', component: HistoryComponent },
  { path: 'details', component: DetailsComponent },
  { path: '**', redirectTo: '' }
];
