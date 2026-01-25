export interface BillItem {
  id: number;
  productId: number;
  quantity: number;
  unitPrice: number;
}

export interface Bill {
  id: number;
  billingDate: string;
  customerId: number;
  items: BillItem[];
}
