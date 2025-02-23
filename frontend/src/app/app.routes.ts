import { Routes } from '@angular/router';
import { LoginComponent } from './features/login/login.component';
import { OrderComponent } from './features/order/order.component';

export const routes: Routes = [
    { path: 'order', component: OrderComponent },
    { path: 'login', component: LoginComponent },
    { path: '', redirectTo: '/login', pathMatch: 'full' },  
    { path: '**', redirectTo: '/login' }
];
