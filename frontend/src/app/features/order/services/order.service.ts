import { HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { HttpService } from '../../../core/services/http.service';
import { Order } from '../../../shared/models/order';
import { environment } from '../../../../environments/enivronment';

@Injectable({
  providedIn: 'root'
})

export class OrderService {

  private readonly apiUrl = `${environment.apiUrl}/orders`;

  // Define default headers as a class property
  private defaultHeaders = new HttpHeaders({
    'Content-Type': 'application/json',
    //'Authorization': 'Bearer YOUR_TOKEN',  // You can dynamically set or fetch the token
  });

  constructor(
    private httpService: HttpService
  ) {}

  // Method to update default headers if needed
  updateHeaders(headers: HttpHeaders): void {
    this.defaultHeaders = headers;
  }

  // Utility to merge default headers with any additional headers
  private mergeHeaders(additionalHeaders?: HttpHeaders): HttpHeaders {
    return additionalHeaders ? this.defaultHeaders.set('Authorization', additionalHeaders.get('Authorization') || '') : this.defaultHeaders;
  }

  // Fetch all orders
  getAll(): Observable<Order[]> {
    const headers = this.mergeHeaders();
    return this.httpService.get<Order[]>(this.apiUrl, undefined, headers);
  }

  // Fetch a specific order by ID
  getById(id: number): Observable<Order> {
    const headers = this.mergeHeaders();
    return this.httpService.get<Order>(`${this.apiUrl}/${id}`, undefined, headers);
  }

  // Fetch a specific order by company ID
  getByCompanyId(companyId: number): Observable<Order[]> {
    const headers = this.mergeHeaders();
    return this.httpService.get<Order[]>(`${this.apiUrl}/company/${companyId}`, undefined, headers);
  }

  // Create a new order
  create(order: Partial<Order>): Observable<Order> {
    const headers = this.mergeHeaders();
    return this.httpService.post<Order>(this.apiUrl, order, headers);
  }

  // Update an existing order
  update(id: number, order: Partial<Order>): Observable<Order> {
    const headers = this.mergeHeaders();
    return this.httpService.put<Order>(`${this.apiUrl}/${id}`, order, headers);
  }

  // Delete an order
  delete(id: number): Observable<void> {
    const headers = this.mergeHeaders();
    return this.httpService.delete<void>(`${this.apiUrl}/${id}`, headers);
  }
}