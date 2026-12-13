import { OrderStatus } from "./order-status.enum";

export interface Order {
    id: number;
    status: OrderStatus;
    commission: string;
    commissionNumber: string;
    origin: string;
    creationDate: string;
    deliveryDate: string; 
    strictDeliveryDate: boolean;
    companyName: string;
  }
