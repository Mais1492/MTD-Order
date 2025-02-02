import { HttpClient, HttpClientModule, provideHttpClient, withInterceptorsFromDi } from '@angular/common/http';
import { Component } from '@angular/core';

@Component({
  selector: 'app-order',
  templateUrl: './order.component.html',
  styles: ``,
  imports: []
})
export class OrderComponent {
  responseText: string = '';

  constructor(
    private http: HttpClient
  ) {
    console.log('Order component loaded!');
  }

  fetchOrder() {
    this.http.get('http://localhost:8080/api/orders/test', { responseType: 'text' })
      .subscribe({
        next: (response) => this.responseText = response,
        error: () => this.responseText = 'Error fetching data'
      });
  }
}