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
    // Extract the order data from the form group
    const orderFormValue = formGroup.get('order')?.value;
    
    const orderDTO = {
      id: 0,  // Assume it's a new order
      status: orderFormValue.status,
      commission: orderFormValue.commission,
      commissionNumber: orderFormValue.commissionNumber,
      creationDate: orderFormValue.creationDate,
      deliveryDate: orderFormValue.deliveryDate,
      isStrictDeliveryDate: orderFormValue.isStrictDeliveryDate,
      companyName: orderFormValue.companyName,
    };

    // Extract the products array from the form group
    const productsFormValue = formGroup.get('products')?.value;

    const productsDTO = productsFormValue.map((product: any) => ({
      id: 0,  // Assume it's a new product
      name: product.name,
      articleNumber: product.articleNumber,
      color: product.color,
      size: product.size,
      amount: product.amount,
    }));

    // Return the OrderCreateDTO
    return { order: orderDTO, products: productsDTO };
  }
}