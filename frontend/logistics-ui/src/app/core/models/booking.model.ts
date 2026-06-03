export interface ParcelBooking {
  bookingBranchId: number;
  bookingRegionalId: number;
  destinationRegionId: number | null;
  destinationBranchId: number | null;
  articleId: number | null;
  quantity: number;
  weight: number;
  paymentMode: string;
  deliveryType: string;
  destinationAddress: string;
  contactNumber: string;
  customerId?: number;
}
