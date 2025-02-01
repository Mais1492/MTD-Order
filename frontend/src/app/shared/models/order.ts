export interface Order {
    id?: number;
    status: string;
    commission: string;
    commissionNumber: number;
    creationDate: string;
    deliveryDate?: string;
    products: any[]; // Replace with a proper Product interface if available
    details: any[];  // Replace with a proper Detail interface if available
    company: {
      id: number;
      name: string; // Assuming Company has a name field
    };  
}
