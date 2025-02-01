import { bootstrapApplication } from '@angular/platform-browser';
import { appConfig } from './app/app.config';
import { AppComponent } from './app/app.component';
import { OrderComponent } from './app/features/order/components/order/order.component';
import { provideHttpClient } from '@angular/common/http';
import { provideRouter } from '@angular/router';
import { routes } from './app/app.routes';

bootstrapApplication(OrderComponent, {
  providers: [
    provideRouter(routes),  // Provide routes for your app
    provideHttpClient()  // Provide HTTP client if needed
  ]
});