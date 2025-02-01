import { Component, OnInit } from '@angular/core';
import { Order } from '../../../../shared/models/order';
import { OrderService } from '../../services/order.service';
import { Observable } from 'rxjs/internal/Observable';
import { of } from 'rxjs/internal/observable/of';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-order',
  standalone: true,
  imports: [
    CommonModule
  ],
  templateUrl: './order.component.html',
  styleUrl: './order.component.css'
})
export class OrderComponent {

  companyId: number = 1;  // Example company ID, you can dynamically set it

  // Declare an observable for orders
  orders$: Observable<Order[]> = of([]);

  constructor(private orderService: OrderService) {}

  ngOnInit(): void {
    // Fetch orders when the component initializes
    this.orders$ = this.orderService.getByCompanyId(this.companyId);
  }
}
