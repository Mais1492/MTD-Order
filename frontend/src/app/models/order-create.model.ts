import { Order } from "./order.model";
import { Product } from "./product.model";

export interface OrderCreate {
    order: Order;
    products: Product[];
}
