import { CommonModule } from '@angular/common';
import { Component } from '@angular/core';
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

  positions: string[] = [];

  constructor(
    private fb: FormBuilder,
    private orderService: OrderService,
    private router: Router,
  ) {
    // TODO add default status in mapper +
    // TODO add creation date, commission number and company name in backend,   
    this.orderForm = this.fb.group({
      //status: [{ value:OrderStatus.OPEN, disabled: true}],
      commission: ['', Validators.required],
      //commissionNumber: ['', [Validators.required, Validators.pattern(/^\d+$/)]],
      //creationDate: ['', Validators.required],
      deliveryDate: ['', Validators.required],
      strictDeliveryDate: [false],
      //companyName: ['', Validators.required],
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

    /** Create a new detail FormGroup */
  createDetail(): FormGroup {
    return this.fb.group({
      // Position is required (assuming a numeric value)
      position: ['', Validators.required],
      comment: [''],
      // Optional color (string)
      color: [''],
      // For demonstration, we'll treat referenceImage and proof as strings.
      // In a real-world scenario, they might be file inputs handled differently.
      referenceImage: [''],
      proof: ['']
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

  onFileChange(event: Event, index: number, controlName: string): void {
    const input = event.target as HTMLInputElement;
    if (input && input.files && input.files.length > 0) {
      const file = input.files[0];
      const reader = new FileReader();
      reader.onload = () => {
        // reader.result should contain the Base64 string once the file is read
        const base64String = reader.result as string;
        // Update the corresponding control in the details FormArray.
        // We're using the "index" to select the appropriate FormGroup.
        this.details.at(index).patchValue({
          [controlName]: base64String
        });
      };
      // Read the file as a data URL (Base64)
      reader.readAsDataURL(file);
    }
  }

  /** Submit the form data */
  submitOrder(): void {
    if (this.orderForm.valid) {
      const orderData = this.orderForm.value;
      // Call your order service to save the order
      this.orderService.createOrder(orderData).subscribe({
        next: (newOrder) => {
          // After creating the order, navigate to the order detail page
          this.router.navigate(['/orders', newOrder.order.id]);
        },
        error: (err) => {
          console.error('Error creating order:', err);
        }
      });
    } else {
      console.error('Form is not valid!');
    }
  }

  cancel(): void {
    if (window.confirm('Are sure you want to cancel order creation?')) {
      this.router.navigate(['/orders']);
    }
  }
}
