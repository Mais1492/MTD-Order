import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Product } from '../../models/product.model';
import { environment } from '../../../environments/environment';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ProductService {
  private apiUrl = `${environment.apiBaseUrl}/products`;

  constructor(private http: HttpClient) { }


  // TODO use this
  getProductsByOrderId(orderId: number): Observable<Product[]> {
    return this.http.get<Product[]>(`${this.apiUrl}/order/${orderId}`);
  }
}
