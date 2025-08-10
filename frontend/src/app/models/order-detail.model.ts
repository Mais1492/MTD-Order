import { Detail } from "./detail.model";
import { Order } from "./order.model";
import { Product } from "./product.model";

export interface OrderDetail {
    // TODO change to order without creation date and status that includes deliveryName
    order: Order;
    products: Product[];
    // TODO add data
    details: Detail[];
}
