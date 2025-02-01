import { Component } from '@angular/core';
import { RouterModule } from '@angular/router';
import { OrderComponent } from './features/order/components/order/order.component';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterModule],
  templateUrl: './app.component.html',
  styleUrls: ['./app.component.css']
})
export class AppComponent {
  title = 'mtd-order';
}
