import { Component, inject, effect } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { CardModule } from 'primeng/card';
import { InputTextModule } from 'primeng/inputtext';
import { InputNumberModule } from 'primeng/inputnumber';
import { ButtonModule } from 'primeng/button';
import { MessagesModule } from 'primeng/messages';
import { Message, MessageService } from 'primeng/api';
import { ToastModule } from 'primeng/toast';
import { LanguageService } from '../services/language.service';
import { TooltipModule } from 'primeng/tooltip';
import { TableModule } from 'primeng/table';
import { SkeletonModule } from 'primeng/skeleton';
import { ProgressSpinnerModule } from 'primeng/progressspinner';
import { HttpHeaders } from '@angular/common/http';
import { InputMaskModule } from 'primeng/inputmask';
import { HistoryService } from '../services/history.service';
import { RouterLink } from '@angular/router';
import { environment } from '../../environments/environment';

import { AbstractControl, ValidationErrors, AsyncValidatorFn } from '@angular/forms';
import { Observable, of, timer } from 'rxjs';
import { map, switchMap, catchError, first } from 'rxjs/operators';

@Component({
  selector: 'app-evaluation',
  standalone: true,
  imports: [
    CommonModule, 
    ReactiveFormsModule, 
    HttpClientModule,
    CardModule,
    InputTextModule,
    InputNumberModule,
    ButtonModule,
    MessagesModule,
    ToastModule,
    TooltipModule,
    TableModule,
    SkeletonModule,
    ProgressSpinnerModule,
    InputMaskModule,
    RouterLink
  ],
  providers: [MessageService],
  templateUrl: './evaluation.component.html',
  styleUrl: './evaluation.component.css'
})
export class EvaluationComponent {
  private fb = inject(FormBuilder);
  private http = inject(HttpClient);
  lang = inject(LanguageService);
  private historyService = inject(HistoryService);
  private messageService = inject(MessageService);

  evaluationForm: FormGroup;
  loading = false;
  messages: Message[] = [];

  constructor() {
    this.evaluationForm = this.fb.group({
      cedula: ['', {
        validators: [Validators.required, Validators.pattern('^[0-9]{10}$')],
        asyncValidators: [this.dniAsyncValidator()],
        updateOn: 'change'
      }],
      montoSolicitado: [null, [Validators.required, Validators.min(1)]],
      tiempoEnAnios: [null, [Validators.required, Validators.min(1)]],
      salario: [null, [Validators.required, Validators.min(1)]]
    });
  }

  private dniAsyncValidator(): AsyncValidatorFn {
    return (control: AbstractControl): Observable<ValidationErrors | null> => {
      if (!control.value || control.value.length !== 10) {
        return of(null);
      }
      
      return timer(500).pipe(
        switchMap(() => this.http.get<any>(`${environment.apiUrl}/credit-evaluations/validate-dni/${control.value}`)),
        map(res => (res && res.valid) ? null : { invalidDni: true }),
        catchError(() => of(null)),
        first()
      );
    };
  }

  get history(): any[] {
    return this.historyService.history;
  }

  get lastEvaluation(): any {
    return this.history.length > 0 ? this.history[0] : null;
  }

  isEvaluated(): boolean {
    return this.lastEvaluation !== null && !this.loading;
  }

  isApproved(): boolean {
    return this.isEvaluated() && this.lastEvaluation.estado === 'APROBADO';
  }

  isRejected(): boolean {
    return this.isEvaluated() && this.lastEvaluation.estado === 'RECHAZADO';
  }

  onSubmit() {
    if (this.evaluationForm.invalid) {
      this.messages = [{ severity: 'error', summary: 'Error', detail: this.lang.translate('ERROR_FILL_FIELDS') }];
      return;
    }

    this.loading = true;
    this.messages = [];
    const payload = this.evaluationForm.value;
    
    const headers = new HttpHeaders().set('Accept-Language', this.lang.current);

    this.http.post(`${environment.apiUrl}/credit-evaluations`, payload, { headers }).subscribe({
      next: (response: any) => {
        this.loading = false;
        
        // Show specific toast if DNI was invalid
        if (response.mensaje.includes('Cédula') || response.mensaje.includes('DNI')) {
          this.messageService.add({ 
            severity: 'warn', 
            summary: this.lang.translate('INVALID_DNI_TITLE'), 
            detail: response.mensaje,
            life: 5000 
          });
        }

        this.historyService.addRecord({
          ...payload,
          estado: response.estado,
          mensaje: response.mensaje,
          score: response.score,
          totalDebts: response.totalDebts,
          formula: response.formula,
          debtsDetail: response.debtsDetail,
          fecha: new Date()
        });
      },
      error: (err: any) => {
        this.loading = false;
        this.messages = [{ severity: 'error', summary: 'System Error', detail: this.lang.translate('SYSTEM_ERROR') }];
      }
    });
  }
}
