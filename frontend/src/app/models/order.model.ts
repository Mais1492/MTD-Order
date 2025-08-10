import { OrderStatus } from "./order-status.enum";

export interface Order {
    id: number;
    status: OrderStatus;
    commission: string;
    commissionNumber: number;
    creationDate: string;
    deliveryDate: string; 
    strictDeliveryDate: boolean;
    companyName: string;
  }
