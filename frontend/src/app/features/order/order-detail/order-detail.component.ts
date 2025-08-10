import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Observable } from 'rxjs';
import { OrderService } from '../../../core/services/order.service';
import { OrderDetail } from '../../../models/order-detail.model';
import { MatCardModule } from '@angular/material/card';
import { MatTableModule } from '@angular/material/table';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { AsyncPipe, CommonModule, DatePipe } from '@angular/common';

@Component({
  selector: 'app-order-detail',
  templateUrl: './order-detail.component.html',
  styleUrls: ['./order-detail.component.scss'],
  imports: [
    AsyncPipe,
    DatePipe,
    CommonModule,
    MatCardModule,
    MatProgressSpinnerModule,
    MatTableModule
  ]
})

export class OrderDetailComponent implements OnInit {
  order$!: Observable<OrderDetail>;
  displayedColumns: string[] = ['name', 'articleNumber', 'color', 'size', 'amount'];  // Columns for the product table
  loading = true;

  columnLabels: { [key: string]: string } = {
    name: 'Artikelbezeichnung',
    articleNumber: 'Artikelnummer',
    color: 'Farbe',
    size: 'Größen',
    amount: 'Menge'
  };

  constructor(
    private route: ActivatedRoute,
    private orderService: OrderService,
    private router: Router
  ) {}

  ngOnInit() {
    this.route.paramMap.subscribe(params => {
      const orderId = params.get('id');
      if (orderId) {
        this.loadOrderDetails(Number(orderId));
      }
    });
  }

  loadOrderDetails(orderId: number) {
    this.order$ = this.orderService.getOrderDetails(orderId);
    this.order$.subscribe(orderDetail  => {
      this.loading = false; // 
    });
  }


  downloadFile(base64String: string, fileName: string): void {}

  goBack(): void {
    this.router.navigate(['/orders']);
  }
}
