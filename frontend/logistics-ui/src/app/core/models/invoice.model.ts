export interface Invoice {
  id: number;
  bookingDate: string;

  invoiceNumber: string;

  invoiceDate: string;

  parcelId: number;

  trackingNumber: string;

  customerName: string;

  customerMobile: string;

  articleName: string;

  totalAmount: number;

  paymentMode: string;

  status: string;

  regionalOfficeName: string;

  branchOfficeName: string;

  destinationRegionName: string;

  destinationBranchName: string;

  destinationAddress: string;

  destinationContact: string;

  actualWeight?: number;
  chargedWeight?: number;

  freightCharge?: number;
  packingCharge?: number;
  insuranceCharge?: number;
  gstAmount?: number;

  fromBranch?: string;
  toBranch?: string;
}
