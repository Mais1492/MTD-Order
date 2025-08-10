import { HttpClient, HttpParams } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Order } from '../../models/order.model';
import { OrderStatus } from '../../models/order-status.enum';
import { OrderDetail } from '../../models/order-detail.model';

@Injectable({
  providedIn: 'root',
})
export class OrderService {
  private apiUrl = `${environment.apiBaseUrl}/orders`;

  constructor(private http: HttpClient) {}

  getOrdersByStatus(status?: OrderStatus[]): Observable<Order[]> {
    let params = new HttpParams();
    if (status) {
      status.forEach(statusKey => {
        params = params.append('status', statusKey);
      });
    }
    return this.http.get<Order[]>(this.apiUrl, { params });
  }

  getOrderDetails(orderId: number): Observable<OrderDetail> {
    return this.http.get<OrderDetail>(`${this.apiUrl}/${orderId}`);
  }

  createOrder(orderData: any): Observable<OrderDetail> {
    return this.http.post<OrderDetail>(this.apiUrl, orderData);
  }
}