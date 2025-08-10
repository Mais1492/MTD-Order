export enum OrderStatus {
  OPEN = 'OPEN',
  PROCESSING = 'PROCESSING',
  FINISHED = 'FINISHED'
}

export namespace OrderStatus {
  export const Display: { [key in OrderStatus]: string } = {
    [OrderStatus.OPEN]: 'Offen',
    [OrderStatus.PROCESSING]: 'In Bearbeitung',
    [OrderStatus.FINISHED]: 'Fertig'
  };

  // Optional: you can also add helper functions if desired.
  export function getDisplay(status: OrderStatus): string {
    return Display[status];
  }
}