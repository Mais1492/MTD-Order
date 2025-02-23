import { AfterViewInit, Component, OnInit, ViewChild } from '@angular/core';
import { OrderService } from '../../core/services/order.service';
import { CommonModule } from '@angular/common';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatPaginatorModule } from '@angular/material/paginator';
import { MatSort, MatSortModule } from '@angular/material/sort';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { OrderDetail } from '../../models/order-detail.model';
import { Product } from '../../models/product.model';



@Component({
  selector: 'app-order',
  templateUrl: './order.component.html',
  styleUrls: ['./order.component.scss'], // Add your CSS here
  imports: [
    CommonModule,
    MatCardModule,
    MatButtonModule,
    MatInputModule,
    MatTableModule,
    MatPaginatorModule,
    MatSortModule,
    MatProgressSpinnerModule
  ]
})
export class OrderComponent implements OnInit, AfterViewInit {
  displayedColumns: string[] = ['status', 'commission', 'commissionNumber', 'creationDate', 'deliveryDate', 'companyName'];  
  dataSource = new MatTableDataSource<OrderDetail>();
  productColumns: string[] = ['name', 'articleNumber', 'color', 'size', 'amount']; // Define columns for products table
  productDataSource = new MatTableDataSource<Product>(); // Add data source for products
  selectedOrder: OrderDetail | null = null; 
  loading = false;

  @ViewChild(MatSort)
  sort: MatSort = new MatSort; 


  constructor(
    private orderService: OrderService
  ) {}

  ngOnInit() {
    this.loadOrders();
  }

  ngAfterViewInit() {
    this.dataSource.sort = this.sort;
  }

  loadOrders() {
    this.orderService.getOrders().subscribe({
      next: (data) => {
        console.log(data);
        this.dataSource.data = data;
        this.selectedOrder = data[0];
        if (this.selectedOrder) {
          this.loadProducts(this.selectedOrder.id);
        }
        this.loading = false;
      },
      error: () => {
        console.error('Error fetching orders');
        this.loading = false;
      },
    });
  }

  onOrderSelect(order: OrderDetail) {
    console.log("selected");
    console.log(order);
    this.selectedOrder = this.selectedOrder === order ? null : order;
    if (this.selectedOrder) {
      this.loadProducts(this.selectedOrder.id);
  }
  }
  
  loadProducts(orderId: number) {
    this.orderService.getProductsByOrderId(orderId).subscribe({
      next: (data) => {
        console.log(data);
        this.productDataSource.data = data;
      },
      error: () => {
        console.error('Error fetching products');
      },
    });
  }
}