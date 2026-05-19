import { Injectable, signal } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class LanguageService {
  private currentLang = signal('es');

  private translations: any = {
    en: {
      TITLE: 'Credit Evaluation Ecosystem',
      DNI_LABEL: 'Ecuadorian DNI (Cédula)',
      DNI_PLACEHOLDER: '10 digits',
      AMOUNT_LABEL: 'Requested Amount ($)',
      TIME_LABEL: 'Time (Years)',
      SALARY_LABEL: 'Monthly Salary ($)',
      EVALUATE_BTN: 'Evaluate Credit',
      HISTORY_TITLE: 'Evaluation History',
      DNI: 'DNI',
      AMOUNT: 'Amount',
      SALARY: 'Salary',
      TIME: 'Time',
      YEARS: 'years',
      APPROVED: 'APPROVED',
      REJECTED: 'RECHAZADO',
      INVALID_DNI_TITLE: 'Identity Error',
      ERROR_FILL_FIELDS: 'Please fill all required fields correctly.',

      SYSTEM_ERROR: 'Backend service unavailable or failed.',
      NAV_TITLE: 'Credit App',
      THEME_TOGGLE: 'Switch Theme',
      LANG_TOGGLE: 'Language',
      STATUS: 'Status',
      DATE: 'Date',
      HISTORY_DESC: 'Perform a simulation to see your results here.',
      RECORDS: 'records'
    },
    es: {
      TITLE: 'Ecosistema de Evaluación de Crédito',
      DNI_LABEL: 'Cédula Ecuatoriana',
      DNI_PLACEHOLDER: '10 dígitos',
      AMOUNT_LABEL: 'Monto Solicitado ($)',
      TIME_LABEL: 'Tiempo (Años)',
      SALARY_LABEL: 'Salario Mensual ($)',
      EVALUATE_BTN: 'Evaluar Crédito',
      HISTORY_TITLE: 'Historial de Evaluaciones',
      DNI: 'Cédula',
      AMOUNT: 'Monto',
      SALARY: 'Salario',
      TIME: 'Tiempo',
      YEARS: 'años',
      APPROVED: 'APROBADO',
      REJECTED: 'RECHAZADO',
      INVALID_DNI_TITLE: 'Error de Identidad',
      ERROR_FILL_FIELDS: 'Por favor complete todos los campos correctamente.',
      SYSTEM_ERROR: 'El servicio backend no está disponible o falló.',
      NAV_TITLE: 'App Crédito',
      THEME_TOGGLE: 'Cambiar Tema',
      LANG_TOGGLE: 'Idioma',
      STATUS: 'Estado',
      DATE: 'Fecha',
      HISTORY_DESC: 'Realiza una simulación para ver tus resultados aquí.',
      RECORDS: 'registros'
    }
  };

  get current() {
    return this.currentLang();
  }

  translate(key: string): string {
    return this.translations[this.currentLang()][key] || key;
  }

  setLanguage(lang: string) {
    this.currentLang.set(lang);
  }
}
