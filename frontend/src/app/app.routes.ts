import { Routes } from '@angular/router';
import { DashboardComponent } from './features/dashboard/components/dashboard.component';
import { EnquiryCreateComponent } from './features/enquiry/components/enquiry-create/enquiry-create.component';
import { EnquiryListComponent } from './features/enquiry/components/enquiry-list/enquiry-list.component';
import { CustomerListComponent } from './features/customer/components/customer-list/customer-list.component';

export const appRoutes: Routes = [
  { path: '', redirectTo: '/dashboard', pathMatch: 'full' },
  { path: 'dashboard', component: DashboardComponent },
  { path: 'enquiries', component: EnquiryListComponent },
  { path: 'enquiries/create', component: EnquiryCreateComponent },
  { path: 'enquiries/edit/:id', component: EnquiryCreateComponent },
  { path: 'customers', component: CustomerListComponent },
  { path: 'sales', redirectTo: '/enquiries', pathMatch: 'full' },
  { path: '**', redirectTo: '/dashboard' }
];