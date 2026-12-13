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
import { Order } from '../../models/order.model';
import { OrderStatus } from '../../models/order-status.enum';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { MatOptionModule } from '@angular/material/core';
import { MatSelectModule } from '@angular/material/select';
import { Router } from '@angular/router';



@Component({
  selector: 'app-order',
  templateUrl: './order.component.html',
  styleUrls: ['./order.component.scss'],
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatButtonModule,
    MatCardModule,
    MatInputModule,
    MatOptionModule,
    MatPaginatorModule,
    MatProgressSpinnerModule,
    MatSelectModule,
    MatSortModule,
    MatTableModule
  ]
})
export class OrderComponent implements OnInit, AfterViewInit {
  // TODO define naming conventions for columns
  // TODO define naming conventions for data sources
  // TODO make status editable for admins
  // TODO display correct status OrderStatus.Display[]
  displayedColumns: string[] = ['user', 'commission', 'commissionNumber', 'deliveryDate', 'companyName', 'origin', 'status'];  
  dataSource = new MatTableDataSource<Order>();
  loading = false;

  orderStatusOptions = Object.values(OrderStatus).filter(v => typeof v === 'string') as OrderStatus[];

  OrderStatus = OrderStatus;

  @ViewChild(MatSort)
  sort: MatSort = new MatSort; 

  columnLabels: { [key: string]: string } = {
    user: 'Username',
    commission: 'Kommission',
    commissionNumber: 'Bestellnummer',
    deliveryDate: 'Lieferdatum',
    companyName: 'Firma',
    origin: 'Ware kommt von',
    status: 'Status'
  };

  orderForm: FormGroup;

  constructor(
    private orderService: OrderService,
    private fb: FormBuilder,
    private router: Router
  ) {
    this.orderForm = this.fb.group({
      status: [[OrderStatus.OPEN]]
    });
  }

  ngOnInit() {
    console.log(this.orderForm.get('status')?.value);
    this.orderForm.get('status')?.valueChanges.subscribe((status) => {

      if (status.length === 0) {
        this.orderForm.patchValue({ status: this.orderStatusOptions });
      } else {
        this.loadOrders();
      }
    });
    this.loadOrders();
    console.log(this.orderStatusOptions);

  }

  ngAfterViewInit() {
    this.dataSource.sort = this.sort;
  }

  loadOrders() {
    const hasAll = this.orderForm.get('selectAll')?.value;
    const statusFilter = hasAll ? undefined : this.orderForm.get('status')?.value;
    this.loading = true;   
    
    this.orderService.getOrdersByStatus(statusFilter).subscribe({
      next: (data) => {
        console.log(data);
        this.dataSource.data = data;
        this.loading = false;
      },
      error: () => {
        console.error('Error fetching orders');
        this.loading = false;
      },
    });
  }

  onOrderSelect(order: Order) {
    this.router.navigate(['/orders', order.id]);
  }

  navigateToCreateOrder() {
    this.router.navigate(['/create-order']);
  }
}