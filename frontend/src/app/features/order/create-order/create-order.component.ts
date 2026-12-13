import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
import { HttpErrorResponse } from '@angular/common/http';
import { FormArray, FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { Router } from '@angular/router';
import { OrderService } from '../../../core/services/order.service';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatDialogModule } from '@angular/material/dialog';
import { MatInputModule } from '@angular/material/input';
import { MatOptionModule } from '@angular/material/core';
import { MatSelectModule } from '@angular/material/select';
import { OrderCreate } from '../../../models/order-create.model';
import { DetailFiles } from '../../../models/detail.model';

/** Must match spring.servlet.multipart.max-file-size in the backend. */
const MAX_FILE_SIZE_BYTES = 10 * 1024 * 1024;

@Component({
  selector: 'app-create-order',
  templateUrl: './create-order.component.html',
  styleUrls: ['./create-order.component.scss'],
  imports: [
    CommonModule,
    MatButtonModule,
    MatCardModule,
    MatDialogModule,
    MatFormFieldModule,
    MatInputModule,
    MatOptionModule,
    MatSelectModule,
    ReactiveFormsModule
  ]
})
export class CreateOrderComponent {
  orderForm: FormGroup;
  submitting = false;
  errorMessage: string | null = null;

  positions: string[] = [];

  /**
   * Placeholder that will later show which number belongs to which print position.
   * Replace the file (or this path) once the final graphic is available.
   */
  readonly positionGuideImage = 'assets/images/position-guide-placeholder.svg';

  /** File types accepted for print files and proofs. */
  readonly acceptedFileTypes = 'image/*,.pdf,.ai,.eps,.svg';

  constructor(
    private fb: FormBuilder,
    private orderService: OrderService,
    private router: Router,
  ) {
    // Status, company, creation date and commission number are set by the backend.
    this.orderForm = this.fb.group({
      commission: ['', Validators.required],
      origin: ['', Validators.required],
      deliveryDate: ['', Validators.required],
      strictDeliveryDate: [false],
      products: this.fb.array([this.createProduct()]),
      details: this.fb.array([this.createDetail()]),
    });

    for (let i = 1; i <= 8; i++) {
      this.positions.push(i.toString());
    }
    this.positions.push("Eigene Position");
  }

  get products(): FormArray {
    return this.orderForm.get('products') as FormArray;
  }

  get details(): FormArray {
    return this.orderForm.get('details') as FormArray;
  }

  // Create a new product FormGroup
  createProduct(): FormGroup {
    return this.fb.group({
      name: ['', Validators.required],
      articleNumber: ['', Validators.required],
      color: ['', Validators.required],
      size: ['', Validators.required],
      amount: ['', [Validators.required, Validators.pattern(/^\d+$/)]]
    });
  }

  // Add a new product field to the form
  addProduct() {
    this.products.push(this.createProduct());
  }

  // Remove a product field from the form
  removeProduct(index: number) {
    if (this.products.length > 1) {
      this.products.removeAt(index);
    }
  }

  /** Create a new detail FormGroup. The selected File objects are kept in the form until submit. */
  createDetail(): FormGroup {
    return this.fb.group({
      position: ['', Validators.required],
      comment: [''],
      color: [''],
      referenceImage: [null as File | null],
      proof: [null as File | null]
    });
  }

  /** Add a new detail field to the form */
  addDetail(): void {
    this.details.push(this.createDetail());
  }

  /** Remove a detail field; ensure at least one detail exists */
  removeDetail(index: number): void {
    if (this.details.length > 1) {
      this.details.removeAt(index);
    }
  }

  onFileChange(event: Event, index: number, controlName: 'referenceImage' | 'proof'): void {
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0] ?? null;

    if (file && file.size > MAX_FILE_SIZE_BYTES) {
      this.errorMessage = `Die Datei "${file.name}" ist zu groß (max. 10 MB).`;
      input.value = '';
      this.details.at(index).patchValue({ [controlName]: null });
      return;
    }

    this.errorMessage = null;
    this.details.at(index).patchValue({ [controlName]: file });
  }

  /** Submit the form data as multipart/form-data so the files reach the backend. */
  submitOrder(): void {
    if (this.orderForm.invalid || this.submitting) {
      this.orderForm.markAllAsTouched();
      return;
    }

    const formValue = this.orderForm.getRawValue();
    const orderData: OrderCreate = {
      commission: formValue.commission,
      origin: formValue.origin,
      deliveryDate: formValue.deliveryDate,
      strictDeliveryDate: formValue.strictDeliveryDate,
      products: formValue.products,
      details: formValue.details.map((detail: any) => ({
        position: detail.position,
        comment: detail.comment || null,
        color: detail.color || null,
      })),
    };
    const files: DetailFiles[] = formValue.details.map((detail: any) => ({
      referenceImage: detail.referenceImage,
      proof: detail.proof,
    }));

    this.submitting = true;
    this.errorMessage = null;
    this.orderService.createOrder(orderData, files).subscribe({
      next: (newOrder) => {
        this.submitting = false;
        this.router.navigate(['/orders', newOrder.order.id]);
      },
      error: (err: HttpErrorResponse) => {
        this.submitting = false;
        console.error('Error creating order:', err);
        this.errorMessage = err.status === 413
          ? 'Die Dateien sind zu groß (max. 10 MB pro Datei, 20 MB pro Bestellung).'
          : 'Die Bestellung konnte nicht gespeichert werden. Bitte versuchen Sie es erneut.';
      }
    });
  }

  cancel(): void {
    if (window.confirm('Are sure you want to cancel order creation?')) {
      this.router.navigate(['/orders']);
    }
  }
}
