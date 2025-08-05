import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';
import { ReactiveFormsModule, FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';
import { RouterModule } from '@angular/router';

// App Components
import { AppComponent } from './app.component';
import { EnquiryCreateComponent } from './features/enquiry/components/enquiry-create/enquiry-create.component';
import { EnquiryListComponent } from './features/enquiry/components/enquiry-list/enquiry-list.component';
import { CustomerListComponent } from './features/customer/components/customer-list/customer-list.component';
import { DashboardComponent } from './features/dashboard/components/dashboard.component';

// App Routing
import { appRoutes } from './app.routes';

@NgModule({
  declarations: [
    AppComponent,
    EnquiryCreateComponent,
    EnquiryListComponent,
    CustomerListComponent,
    DashboardComponent
  ],
  imports: [
    BrowserModule,
    BrowserAnimationsModule,
    ReactiveFormsModule,
    FormsModule,
    HttpClientModule,
    RouterModule.forRoot(appRoutes)
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }