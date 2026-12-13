import { HttpClient, HttpParams, HttpResponse } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Order } from '../../models/order.model';
import { OrderStatus } from '../../models/order-status.enum';
import { OrderDetail } from '../../models/order-detail.model';
import { OrderCreate } from '../../models/order-create.model';
import { DetailFiles, DetailFileType } from '../../models/detail.model';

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

  /**
   * Creates an order as multipart/form-data: the order itself as a JSON part named "order",
   * and every file as its own part named "referenceImage-{index}" / "proof-{index}",
   * where index is the position of the detail in orderData.details.
   */
  createOrder(orderData: OrderCreate, files: DetailFiles[] = []): Observable<OrderDetail> {
    const formData = new FormData();
    formData.append('order', new Blob([JSON.stringify(orderData)], { type: 'application/json' }));

    files.forEach((detailFiles, index) => {
      if (detailFiles?.referenceImage) {
        formData.append(`referenceImage-${index}`, detailFiles.referenceImage, detailFiles.referenceImage.name);
      }
      if (detailFiles?.proof) {
        formData.append(`proof-${index}`, detailFiles.proof, detailFiles.proof.name);
      }
    });

    // Do not set Content-Type manually: the browser adds the multipart boundary itself.
    return this.http.post<OrderDetail>(this.apiUrl, formData);
  }

  /** Downloads an uploaded file of a print detail. The full response is returned so the filename header can be read. */
  downloadDetailFile(detailId: number, fileType: DetailFileType): Observable<HttpResponse<Blob>> {
    return this.http.get(`${this.apiUrl}/details/${detailId}/files/${fileType}`, {
      observe: 'response',
      responseType: 'blob',
    });
  }
}
