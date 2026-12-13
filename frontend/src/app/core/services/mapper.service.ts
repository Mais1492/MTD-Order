import { Injectable } from '@angular/core';
import { FormGroup } from '@angular/forms';
import { OrderCreate } from '../../models/order-create.model';

@Injectable({
  providedIn: 'root'
})
export class MapperService {

  constructor() {}

  // This function will map the FormGroup to OrderCreate
  mapToOrderCreateDTO(formGroup: FormGroup): OrderCreate {
    const formValue = formGroup.getRawValue();

    // Extract the products array from the form group
    const productsFormValue = formValue.products;

    const productsDTO = productsFormValue.map((product: any) => ({
      name: product.name,
      articleNumber: product.articleNumber,
      color: product.color,
      size: product.size,
      amount: product.amount,
    }));

    const detailsDTO = (formValue.details ?? []).map((detail: any) => ({
      position: detail.position,
      comment: detail.comment || null,
      color: detail.color || null,
    }));

    return {
      commission: formValue.commission,
      origin: formValue.origin,
      deliveryDate: formValue.deliveryDate,
      strictDeliveryDate: formValue.strictDeliveryDate,
      products: productsDTO,
      details: detailsDTO,
    };
  }
}
