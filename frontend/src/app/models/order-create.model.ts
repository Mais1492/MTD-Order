import { DetailCreate } from "./detail.model";
import { Product } from "./product.model";

/** Payload for POST /orders; server-owned fields are intentionally excluded. */
export interface OrderCreate {
    commission: string;
    origin: string;
    deliveryDate: string;
    strictDeliveryDate: boolean;
    products: Omit<Product, 'id'>[];
    details?: DetailCreate[];
}
