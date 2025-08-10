import { Routes } from '@angular/router';
import { LoginComponent } from './features/login/login.component';
import { OrderComponent } from './features/order/order.component';
import { OrderDetailComponent } from './features/order/order-detail/order-detail.component';
import { CreateOrderComponent } from './features/order/create-order/create-order.component';

export const routes: Routes = [
    { path: 'orders', component: OrderComponent },
    { path: 'orders/:id', component: OrderDetailComponent },
    { path: 'create-order', component: CreateOrderComponent  },
    { path: 'login', component: LoginComponent },
    { path: '', redirectTo: '/login', pathMatch: 'full' },  
    { path: '**', redirectTo: '/login' }
];
