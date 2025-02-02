import { Routes } from '@angular/router';

export const routes: Routes = [
    { path: 'order', loadComponent: () => import('./order/order.component').then(m => m.OrderComponent) },
    { path: '', redirectTo: '/order', pathMatch: 'full' },  // Redirect root to /order
    { path: '**', redirectTo: '/order' } // Catch-all for unknown routes
];
