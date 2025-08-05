export enum CustomerType {
  INDIVIDUAL = 'INDIVIDUAL',
  CORPORATE = 'CORPORATE',
  GOVERNMENT = 'GOVERNMENT',
  FLEET_OPERATOR = 'FLEET_OPERATOR'
}

export enum CustomerCategory {
  RETAIL = 'RETAIL',
  ENTERPRISE = 'ENTERPRISE',
  GOVERNMENT = 'GOVERNMENT',
  LEASING = 'LEASING'
}

export enum UserRole {
  DEALER_ADMIN = 'DEALER_ADMIN',
  SALES_EXECUTIVE = 'SALES_EXECUTIVE',
  MANAGER = 'MANAGER',
  SUPERVISOR = 'SUPERVISOR'
}

export enum EnquiryStage {
  PROSPECT = 'PROSPECT',
  QUALIFIED = 'QUALIFIED',
  PROPOSAL = 'PROPOSAL',
  NEGOTIATION = 'NEGOTIATION',
  CLOSED_WON = 'CLOSED_WON',
  CLOSED_LOST = 'CLOSED_LOST'
}

export enum SourceOfEnquiry {
  WALK_IN = 'WALK_IN',
  PHONE_CALL = 'PHONE_CALL',
  WEBSITE = 'WEBSITE',
  REFERRAL = 'REFERRAL',
  EXHIBITION = 'EXHIBITION',
  CAMPAIGN = 'CAMPAIGN',
  SOCIAL_MEDIA = 'SOCIAL_MEDIA'
}

export enum Segment {
  SCV = 'SCV',
  ICV = 'ICV',
  MHCV = 'MHCV',
  BUS_PASSENGER = 'BUS_PASSENGER',
  BUS_SCHOOL = 'BUS_SCHOOL'
}

export enum VehicleCategory {
  TRUCK = 'TRUCK',
  BUS = 'BUS',
  PICKUP = 'PICKUP',
  TRAILER = 'TRAILER',
  TIPPER = 'TIPPER'
}

export enum GearBox {
  MANUAL = 'MANUAL',
  AMT = 'AMT',
  AUTOMATIC = 'AUTOMATIC'
}

export enum CabinType {
  DAY_CAB = 'DAY_CAB',
  SLEEPER_CAB = 'SLEEPER_CAB',
  CREW_CAB = 'CREW_CAB',
  SINGLE_CAB = 'SINGLE_CAB',
  DOUBLE_CAB = 'DOUBLE_CAB'
}

export enum SuspensionType {
  LEAF_SPRING = 'LEAF_SPRING',
  AIR_SUSPENSION = 'AIR_SUSPENSION',
  PARABOLIC_LEAF = 'PARABOLIC_LEAF'
}

export enum HVACType {
  AC = 'AC',
  NON_AC = 'NON_AC',
  HEATER = 'HEATER'
}

export enum ABSType {
  WITH_ABS = 'WITH_ABS',
  WITHOUT_ABS = 'WITHOUT_ABS'
}

export enum SteeringType {
  POWER_STEERING = 'POWER_STEERING',
  MANUAL_STEERING = 'MANUAL_STEERING'
}

export enum EmissionNorms {
  BS6 = 'BS6',
  BS4 = 'BS4',
  BSVI_PHASE2 = 'BSVI_PHASE2'
}

export enum YesNo {
  YES = 'YES',
  NO = 'NO'
}

export enum Priority {
  HIGH = 'HIGH',
  MEDIUM = 'MEDIUM',
  LOW = 'LOW'
}

// Helper functions for display labels
export const EnumLabels = {
  CustomerType: {
    [CustomerType.INDIVIDUAL]: 'Individual',
    [CustomerType.CORPORATE]: 'Corporate',
    [CustomerType.GOVERNMENT]: 'Government',
    [CustomerType.FLEET_OPERATOR]: 'Fleet Operator'
  },
  CustomerCategory: {
    [CustomerCategory.RETAIL]: 'Retail',
    [CustomerCategory.ENTERPRISE]: 'Enterprise',
    [CustomerCategory.GOVERNMENT]: 'Government',
    [CustomerCategory.LEASING]: 'Leasing'
  },
  EnquiryStage: {
    [EnquiryStage.PROSPECT]: 'Prospect',
    [EnquiryStage.QUALIFIED]: 'Qualified',
    [EnquiryStage.PROPOSAL]: 'Proposal',
    [EnquiryStage.NEGOTIATION]: 'Negotiation',
    [EnquiryStage.CLOSED_WON]: 'Closed Won',
    [EnquiryStage.CLOSED_LOST]: 'Closed Lost'
  },
  SourceOfEnquiry: {
    [SourceOfEnquiry.WALK_IN]: 'Walk-in',
    [SourceOfEnquiry.PHONE_CALL]: 'Phone Call',
    [SourceOfEnquiry.WEBSITE]: 'Website',
    [SourceOfEnquiry.REFERRAL]: 'Referral',
    [SourceOfEnquiry.EXHIBITION]: 'Exhibition',
    [SourceOfEnquiry.CAMPAIGN]: 'Campaign',
    [SourceOfEnquiry.SOCIAL_MEDIA]: 'Social Media'
  },
  Segment: {
    [Segment.SCV]: 'Small Commercial Vehicle',
    [Segment.ICV]: 'Intermediate Commercial Vehicle',
    [Segment.MHCV]: 'Medium & Heavy Commercial Vehicle',
    [Segment.BUS_PASSENGER]: 'Bus - Passenger',
    [Segment.BUS_SCHOOL]: 'Bus - School'
  },
  VehicleCategory: {
    [VehicleCategory.TRUCK]: 'Truck',
    [VehicleCategory.BUS]: 'Bus',
    [VehicleCategory.PICKUP]: 'Pickup',
    [VehicleCategory.TRAILER]: 'Trailer',
    [VehicleCategory.TIPPER]: 'Tipper'
  },
  YesNo: {
    [YesNo.YES]: 'Yes',
    [YesNo.NO]: 'No'
  }
};