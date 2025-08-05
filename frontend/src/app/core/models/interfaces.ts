import {
  CustomerType,
  CustomerCategory,
  UserRole,
  EnquiryStage,
  SourceOfEnquiry,
  Segment,
  VehicleCategory,
  GearBox,
  CabinType,
  SuspensionType,
  HVACType,
  ABSType,
  SteeringType,
  EmissionNorms,
  YesNo,
  Priority
} from './enums';

// Base Response Interface
export interface ApiResponse<T> {
  success: boolean;
  message?: string;
  data?: T;
  error?: string;
  timestamp: string;
}

// Page Response Interface
export interface PageResponse<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  size: number;
  number: number;
  first: boolean;
  last: boolean;
}

// Customer Interfaces
export interface Customer {
  customerId: string;
  customerName: string;
  customerType: CustomerType;
  customerCategory: CustomerCategory;
  contactNo: string;
  emailId?: string;
  address?: string;
  city?: string;
  state?: string;
  pincode?: string;
  gstin?: string;
  panNumber?: string;
  isActive?: boolean;
  createdAt?: string;
  updatedAt?: string;
}

export interface CustomerCreateRequest {
  customerId: string;
  customerName: string;
  customerType: CustomerType;
  customerCategory: CustomerCategory;
  contactNo: string;
  emailId?: string;
  address?: string;
  city?: string;
  state?: string;
  pincode?: string;
  gstin?: string;
  panNumber?: string;
}

// User Interfaces
export interface User {
  userId: number;
  username: string;
  fullName: string;
  email?: string;
  role: UserRole;
  isActive?: boolean;
  createdAt?: string;
  updatedAt?: string;
}

// Microhub Interfaces
export interface Microhub {
  microhubId: number;
  microhubName: string;
  location?: string;
  region?: string;
  isActive?: boolean;
  createdAt?: string;
  updatedAt?: string;
}

// Vehicle Model Interfaces
export interface VehicleModel {
  modelId: number;
  modelCode: string;
  modelName: string;
  vehicleCategory: VehicleCategory;
  platform?: string;
  wheelbase?: string;
  grossVehicleWeight?: number;
  payloadCapacity?: number;
  isActive?: boolean;
  createdAt?: string;
  updatedAt?: string;
}

// Enquiry Vehicle Detail Interfaces
export interface EnquiryVehicleDetail {
  detailId?: number;
  enquiryId?: number;
  modelCode?: string;
  modelOffered?: string;
  vehicleCategory?: VehicleCategory;
  platform?: string;
  gearBox?: GearBox;
  cabin?: CabinType;
  wheelbase?: string;
  suspension?: SuspensionType;
  loadBodyType?: string;
  hvac?: HVACType;
  abs?: ABSType;
  tyre?: string;
  colour?: string;
  seatingCapacity?: number;
  sittingLayout?: string;
  steering?: SteeringType;
  speedGovernor?: YesNo;
  emissionNorms?: EmissionNorms;
  gps?: YesNo;
  vehicleLength?: number;
  quantityRequired?: number;
  expectedPrice?: number;
  deliveryTimeline?: string;
  isActive?: boolean;
  createdAt?: string;
  updatedAt?: string;
}

export interface EnquiryVehicleDetailRequest {
  modelCode?: string;
  modelOffered?: string;
  vehicleCategory?: VehicleCategory;
  platform?: string;
  gearBox?: GearBox;
  cabin?: CabinType;
  wheelbase?: string;
  suspension?: SuspensionType;
  loadBodyType?: string;
  hvac?: HVACType;
  abs?: ABSType;
  tyre?: string;
  colour?: string;
  seatingCapacity?: number;
  sittingLayout?: string;
  steering?: SteeringType;
  speedGovernor?: YesNo;
  emissionNorms?: EmissionNorms;
  gps?: YesNo;
  vehicleLength?: number;
  quantityRequired?: number;
  expectedPrice?: number;
  deliveryTimeline?: string;
}

// Enquiry Interfaces
export interface Enquiry {
  enquiryId: number;
  enquiryNo: string;
  prospectNo?: string;
  enquiryDate: string;
  prospectDate?: string;
  customerId: string;
  userId: number;
  microhubId?: number;
  enquiryStage: EnquiryStage;
  sourceOfEnquiry: SourceOfEnquiry;
  segment: Segment;
  exchangeVehicleInfo?: string;
  multipleContacts?: boolean;
  priority?: Priority;
  expectedClosureDate?: string;
  remarks?: string;
  isActive?: boolean;
  createdAt?: string;
  updatedAt?: string;
  
  // Nested objects
  customer?: Customer;
  user?: User;
  microhub?: Microhub;
  vehicleDetails?: EnquiryVehicleDetail[];
}

export interface EnquiryCreateRequest {
  prospectNo?: string;
  enquiryDate: string;
  prospectDate?: string;
  customerId: string;
  userId: number;
  microhubId?: number;
  enquiryStage?: EnquiryStage;
  sourceOfEnquiry: SourceOfEnquiry;
  segment: Segment;
  exchangeVehicleInfo?: string;
  multipleContacts?: boolean;
  priority?: Priority;
  expectedClosureDate?: string;
  remarks?: string;
  vehicleDetails?: EnquiryVehicleDetailRequest[];
}

// Lookup Table Interface
export interface LookupTable {
  id: number;
  category: string;
  value: string;
  displayOrder: number;
  isActive?: boolean;
  createdAt?: string;
  updatedAt?: string;
}

// Form Model Interfaces (for Angular forms)
export interface EnquiryFormModel {
  // Enquiry Information
  prospectNo: string;
  prospectDate: string;
  enquiryNo: string;
  enquiryDate: string;
  customerId: string;
  customerType: CustomerType;
  customerName: string;
  contactNo: string;
  emailId: string;
  customerCategory: CustomerCategory;
  role: string;
  user: string;
  enquiryStage: EnquiryStage;
  sourceOfEnquiry: SourceOfEnquiry;
  microhub: string;
  segment: Segment;
  multipleContacts: boolean;
  exchangeVehicleInfo: string;
  
  // Vehicle Details
  modelCode: string;
  vehicleCategory: VehicleCategory;
  platform: string;
  modelOffered: string;
  gearBox: GearBox;
  cabin: CabinType;
  wheelbase: string;
  suspension: SuspensionType;
  loadBodyType: string;
  hvac: HVACType;
  abs: ABSType;
  tyre: string;
  colour: string;
  seatingCapacity: number;
  sittingLayout: string;
  steering: SteeringType;
  speedGovernor: YesNo;
  emissionNorms: EmissionNorms;
  gps: YesNo;
  vehicleLength: number;
}

// Search and Filter Interfaces
export interface EnquirySearchCriteria {
  searchTerm?: string;
  enquiryStage?: EnquiryStage;
  sourceOfEnquiry?: SourceOfEnquiry;
  segment?: Segment;
  customerId?: string;
  userId?: number;
  dateFrom?: string;
  dateTo?: string;
  page?: number;
  size?: number;
  sort?: string;
}

export interface CustomerSearchCriteria {
  searchTerm?: string;
  customerType?: CustomerType;
  customerCategory?: CustomerCategory;
  page?: number;
  size?: number;
  sort?: string;
}