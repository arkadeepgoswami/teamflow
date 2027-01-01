
import { ApplicationConfig, provideBrowserGlobalErrorListeners } from '@angular/core';

import { provideRouter } from '@angular/router';
import { provideHttpClient } from '@angular/common/http';

import { provideStore } from '@ngrx/store';
import { provideEffects } from '@ngrx/effects';
import { provideStoreDevtools } from '@ngrx/store-devtools';

import { routes } from './app.routes';

export const appConfig: ApplicationConfig = {
  providers: [
    provideBrowserGlobalErrorListeners(),

    // Angular Router
    provideRouter(routes),

    // HTTP Client
    provideHttpClient(),

    // NgRx Store
    provideStore(),

    // NgRx Effects
    provideEffects(),

    // NgRx DevTools
    provideStoreDevtools({
      maxAge: 25,
      logOnly: false
    })
  ]
};
