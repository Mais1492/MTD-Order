import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { Observable } from 'rxjs';
import { HttpResponse } from '@angular/common/http';
import { OrderService } from '../../../core/services/order.service';
import { OrderDetail } from '../../../models/order-detail.model';
import { Detail, DetailFileType } from '../../../models/detail.model';
import { MatButtonModule } from '@angular/material/button';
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
    MatButtonModule,
    MatCardModule,
    MatProgressSpinnerModule,
    MatTableModule
  ]
})

export class OrderDetailComponent implements OnInit {
  order$!: Observable<OrderDetail>;
  displayedColumns: string[] = ['name', 'articleNumber', 'color', 'size', 'amount'];  // Columns for the product table
  loading = true;
  downloadError: string | null = null;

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
    this.order$.subscribe({
      next: () => this.loading = false,
      error: () => this.loading = false,
    });
  }

  /** Downloads a stored file from the backend and saves it under its original filename. */
  downloadFile(detail: Detail, fileType: DetailFileType): void {
    this.downloadError = null;
    const fallbackName = fileType === 'proof'
      ? detail.proofFilename || `abzug_${detail.id}`
      : detail.referenceImageFilename || `druckdatei_${detail.id}`;

    this.orderService.downloadDetailFile(detail.id, fileType).subscribe({
      next: (response) => this.saveBlob(response, fallbackName),
      error: (err) => {
        console.error('Error downloading file:', err);
        this.downloadError = 'Die Datei konnte nicht heruntergeladen werden.';
      }
    });
  }

  private saveBlob(response: HttpResponse<Blob>, fallbackName: string): void {
    if (!response.body) {
      return;
    }
    const filename = this.filenameFromHeader(response.headers.get('Content-Disposition')) ?? fallbackName;
    const url = URL.createObjectURL(response.body);
    const link = document.createElement('a');
    link.href = url;
    link.download = filename;
    document.body.appendChild(link);
    link.click();
    link.remove();
    // Give the browser a moment to start the download before releasing the blob.
    setTimeout(() => URL.revokeObjectURL(url), 1000);
  }

  /** Reads the filename from a Content-Disposition header, preferring the UTF-8 (filename*) variant. */
  private filenameFromHeader(header: string | null): string | null {
    if (!header) {
      return null;
    }
    const encoded = /filename\*=UTF-8''([^;]+)/i.exec(header);
    if (encoded) {
      try {
        return decodeURIComponent(encoded[1]);
      } catch {
        // fall through to the plain filename
      }
    }
    const plain = /filename="?([^";]+)"?/i.exec(header);
    return plain ? plain[1] : null;
  }

  goBack(): void {
    this.router.navigate(['/orders']);
  }
}
