import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { OrderDetail } from '../../models/order-detail.model';

@Injectable({
  providedIn: 'root',
})
export class OrderService {
  private apiUrl = `${environment.apiBaseUrl}/orders`;

  constructor(private http: HttpClient) {}

  getOrdersByStatus(status?: string): Observable<OrderDetail[]> {
    return this.http.post<OrderDetail[]>(this.apiUrl, { status });
  }
}