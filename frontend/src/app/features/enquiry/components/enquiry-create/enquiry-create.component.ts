import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, FormArray } from '@angular/forms';
import { Router } from '@angular/router';
import { Observable, of } from 'rxjs';
import { map, catchError } from 'rxjs/operators';

import { EnquiryService } from '@core/services/enquiry.service';
import { CustomerService } from '@core/services/customer.service';
import {
  EnquiryCreateRequest,
  EnquiryVehicleDetailRequest,
  Customer,
  User,
  Microhub,
  VehicleModel
} from '@core/models/interfaces';
import {
  CustomerType,
  CustomerCategory,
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
  Priority,
  EnumLabels
} from '@core/models/enums';

@Component({
  selector: 'app-enquiry-create',
  templateUrl: './enquiry-create.component.html',
  styleUrls: ['./enquiry-create.component.scss']
})
export class EnquiryCreateComponent implements OnInit {
  enquiryForm!: FormGroup;
  loading = false;
  submitted = false;

  // Enum references for templates
  CustomerType = CustomerType;
  CustomerCategory = CustomerCategory;
  EnquiryStage = EnquiryStage;
  SourceOfEnquiry = SourceOfEnquiry;
  Segment = Segment;
  VehicleCategory = VehicleCategory;
  GearBox = GearBox;
  CabinType = CabinType;
  SuspensionType = SuspensionType;
  HVACType = HVACType;
  ABSType = ABSType;
  SteeringType = SteeringType;
  EmissionNorms = EmissionNorms;
  YesNo = YesNo;
  Priority = Priority;
  EnumLabels = EnumLabels;

  // Data arrays for dropdowns
  customers: Customer[] = [];
  users: User[] = [];
  microhubs: Microhub[] = [];
  vehicleModels: VehicleModel[] = [];

  // Dropdown options
  customerTypes = Object.values(CustomerType);
  customerCategories = Object.values(CustomerCategory);
  enquiryStages = Object.values(EnquiryStage);
  sourceOfEnquiries = Object.values(SourceOfEnquiry);
  segments = Object.values(Segment);
  vehicleCategories = Object.values(VehicleCategory);
  gearBoxes = Object.values(GearBox);
  cabinTypes = Object.values(CabinType);
  suspensionTypes = Object.values(SuspensionType);
  hvacTypes = Object.values(HVACType);
  absTypes = Object.values(ABSType);
  steeringTypes = Object.values(SteeringType);
  emissionNorms = Object.values(EmissionNorms);
  yesNoOptions = Object.values(YesNo);
  priorities = Object.values(Priority);

  constructor(
    private fb: FormBuilder,
    private enquiryService: EnquiryService,
    private customerService: CustomerService,
    private router: Router
  ) {
    this.initializeForm();
  }

  ngOnInit(): void {
    this.loadMasterData();
    this.setDefaultValues();
  }

  private initializeForm(): void {
    this.enquiryForm = this.fb.group({
      // Enquiry Information Section
      prospectNo: [''],
      prospectDate: [''],
      enquiryDate: [new Date().toISOString().split('T')[0], Validators.required],
      customerId: ['', Validators.required],
      customerType: [{ value: '', disabled: true }],
      customerName: [{ value: '', disabled: true }],
      contactNo: [{ value: '', disabled: true }],
      emailId: [{ value: '', disabled: true }],
      customerCategory: [{ value: '', disabled: true }],
      role: [''],
      userId: ['', Validators.required],
      enquiryStage: [EnquiryStage.PROSPECT],
      sourceOfEnquiry: ['', Validators.required],
      microhubId: [''],
      segment: ['', Validators.required],
      multipleContacts: [false],
      exchangeVehicleInfo: [''],

      // Interested Model Information Section
      vehicleDetails: this.fb.array([this.createVehicleDetailGroup()])
    });

    // Watch for customer ID changes
    this.enquiryForm.get('customerId')?.valueChanges.subscribe(customerId => {
      if (customerId) {
        this.loadCustomerDetails(customerId);
      }
    });
  }

  private createVehicleDetailGroup(): FormGroup {
    return this.fb.group({
      modelCode: [''],
      modelOffered: [''],
      vehicleCategory: [''],
      platform: [''],
      gearBox: [GearBox.MANUAL],
      cabin: [''],
      wheelbase: [''],
      suspension: [SuspensionType.LEAF_SPRING],
      loadBodyType: [''],
      hvac: [HVACType.NON_AC],
      abs: [ABSType.WITHOUT_ABS],
      tyre: [''],
      colour: [''],
      seatingCapacity: [''],
      sittingLayout: [''],
      steering: [SteeringType.MANUAL_STEERING],
      speedGovernor: [YesNo.NO],
      emissionNorms: [EmissionNorms.BS6],
      gps: [YesNo.NO],
      vehicleLength: [''],
      quantityRequired: [1, [Validators.min(1)]],
      expectedPrice: [''],
      deliveryTimeline: ['']
    });
  }

  get vehicleDetailsArray(): FormArray {
    return this.enquiryForm.get('vehicleDetails') as FormArray;
  }

  addVehicleDetail(): void {
    this.vehicleDetailsArray.push(this.createVehicleDetailGroup());
  }

  removeVehicleDetail(index: number): void {
    if (this.vehicleDetailsArray.length > 1) {
      this.vehicleDetailsArray.removeAt(index);
    }
  }

  private setDefaultValues(): void {
    // Set today's date as default
    const today = new Date().toISOString().split('T')[0];
    this.enquiryForm.patchValue({
      enquiryDate: today,
      prospectDate: today
    });
  }

  private loadMasterData(): void {
    // Load customers, users, microhubs, vehicle models
    // This would typically be done via services
    this.loadCustomers();
    this.loadUsers();
    this.loadMicrohubs();
    this.loadVehicleModels();
  }

  private loadCustomers(): void {
    this.customerService.getAllCustomers(0, 1000).subscribe({
      next: (response) => {
        if (response.success && response.data) {
          this.customers = response.data.content;
        }
      },
      error: (error) => {
        console.error('Error loading customers:', error);
      }
    });
  }

  private loadUsers(): void {
    // Implement user service call
    // For now, using mock data
    this.users = [
      { userId: 1, username: 'sales001', fullName: 'Rajesh Kumar', role: 'SALES_EXECUTIVE' } as User,
      { userId: 2, username: 'manager001', fullName: 'Priya Sharma', role: 'MANAGER' } as User
    ];
  }

  private loadMicrohubs(): void {
    // Implement microhub service call
    // For now, using mock data
    this.microhubs = [
      { microhubId: 1, microhubName: 'Tarawade Motors Main', location: 'Pune, Maharashtra' } as Microhub,
      { microhubId: 2, microhubName: 'Tarawade Motors Branch', location: 'Mumbai, Maharashtra' } as Microhub
    ];
  }

  private loadVehicleModels(): void {
    // Implement vehicle model service call
    // For now, using mock data
    this.vehicleModels = [
      { modelId: 1, modelCode: 'BOLERO_PU', modelName: 'Bolero Pickup', vehicleCategory: VehicleCategory.PICKUP } as VehicleModel,
      { modelId: 2, modelCode: 'FURIO_7', modelName: 'Furio 7 Truck', vehicleCategory: VehicleCategory.TRUCK } as VehicleModel
    ];
  }

  private loadCustomerDetails(customerId: string): void {
    this.customerService.getCustomerById(customerId).subscribe({
      next: (response) => {
        if (response.success && response.data) {
          const customer = response.data;
          this.enquiryForm.patchValue({
            customerName: customer.customerName,
            customerType: customer.customerType,
            customerCategory: customer.customerCategory,
            contactNo: customer.contactNo,
            emailId: customer.emailId
          });
        }
      },
      error: (error) => {
        console.error('Error loading customer details:', error);
      }
    });
  }

  onModelCodeChange(index: number): void {
    const modelCode = this.vehicleDetailsArray.at(index).get('modelCode')?.value;
    const selectedModel = this.vehicleModels.find(m => m.modelCode === modelCode);
    
    if (selectedModel) {
      this.vehicleDetailsArray.at(index).patchValue({
        modelOffered: selectedModel.modelName,
        vehicleCategory: selectedModel.vehicleCategory,
        platform: selectedModel.platform,
        wheelbase: selectedModel.wheelbase
      });
    }
  }

  onCustomerTypeChange(): void {
    // Handle customer type change logic if needed
    const customerType = this.enquiryForm.get('customerType')?.value;
    // You can add specific logic based on customer type
  }

  onVehicleCategoryChange(index: number): void {
    const vehicleCategory = this.vehicleDetailsArray.at(index).get('vehicleCategory')?.value;
    // Filter models based on category
    // You can implement specific logic here
  }

  getModelCode(): void {
    // Implement get model code functionality
    // This could open a modal or navigate to model selection
    console.log('Get Model Code clicked');
  }

  onSubmit(): void {
    this.submitted = true;

    if (this.enquiryForm.valid) {
      this.loading = true;
      const formData = this.enquiryForm.value;
      
      const enquiryRequest: EnquiryCreateRequest = {
        prospectNo: formData.prospectNo,
        enquiryDate: formData.enquiryDate,
        prospectDate: formData.prospectDate,
        customerId: formData.customerId,
        userId: formData.userId,
        microhubId: formData.microhubId,
        enquiryStage: formData.enquiryStage,
        sourceOfEnquiry: formData.sourceOfEnquiry,
        segment: formData.segment,
        exchangeVehicleInfo: formData.exchangeVehicleInfo,
        multipleContacts: formData.multipleContacts,
        vehicleDetails: formData.vehicleDetails
      };

      this.enquiryService.createEnquiry(enquiryRequest).subscribe({
        next: (response) => {
          this.loading = false;
          if (response.success) {
            alert('Enquiry created successfully!');
            this.router.navigate(['/enquiries']);
          } else {
            alert('Error creating enquiry: ' + response.error);
          }
        },
        error: (error) => {
          this.loading = false;
          console.error('Error creating enquiry:', error);
          alert('Error creating enquiry. Please try again.');
        }
      });
    } else {
      this.markFormGroupTouched(this.enquiryForm);
    }
  }

  onClear(): void {
    this.enquiryForm.reset();
    this.setDefaultValues();
    this.submitted = false;
  }

  onBack(): void {
    this.router.navigate(['/enquiries']);
  }

  private markFormGroupTouched(formGroup: FormGroup): void {
    Object.keys(formGroup.controls).forEach(key => {
      const control = formGroup.get(key);
      control?.markAsTouched();

      if (control instanceof FormGroup) {
        this.markFormGroupTouched(control);
      }
    });
  }

  // Helper methods for template
  isFieldInvalid(fieldName: string): boolean {
    const field = this.enquiryForm.get(fieldName);
    return !!(field && field.invalid && (field.dirty || field.touched || this.submitted));
  }

  isVehicleFieldInvalid(index: number, fieldName: string): boolean {
    const field = this.vehicleDetailsArray.at(index).get(fieldName);
    return !!(field && field.invalid && (field.dirty || field.touched || this.submitted));
  }

  getEnumLabel(enumObj: any, value: any): string {
    return EnumLabels[enumObj.constructor.name]?.[value] || value;
  }
}