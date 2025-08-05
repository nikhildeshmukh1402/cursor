import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '@environments/environment';
import {
  ApiResponse,
  PageResponse,
  Customer,
  CustomerCreateRequest,
  CustomerSearchCriteria,
  CustomerType,
  CustomerCategory
} from '@core/models/interfaces';

@Injectable({
  providedIn: 'root'
})
export class CustomerService {
  private readonly apiUrl = `${environment.apiUrl}/customers`;

  constructor(private http: HttpClient) {}

  /**
   * Create a new customer
   */
  createCustomer(request: CustomerCreateRequest): Observable<ApiResponse<Customer>> {
    return this.http.post<ApiResponse<Customer>>(this.apiUrl, request);
  }

  /**
   * Get customer by ID
   */
  getCustomerById(customerId: string): Observable<ApiResponse<Customer>> {
    return this.http.get<ApiResponse<Customer>>(`${this.apiUrl}/${customerId}`);
  }

  /**
   * Get all customers with pagination
   */
  getAllCustomers(page: number = 0, size: number = 20, sort?: string): Observable<ApiResponse<PageResponse<Customer>>> {
    let params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());
    
    if (sort) {
      params = params.set('sort', sort);
    }

    return this.http.get<ApiResponse<PageResponse<Customer>>>(this.apiUrl, { params });
  }

  /**
   * Update customer
   */
  updateCustomer(customerId: string, request: CustomerCreateRequest): Observable<ApiResponse<Customer>> {
    return this.http.put<ApiResponse<Customer>>(`${this.apiUrl}/${customerId}`, request);
  }

  /**
   * Delete customer (soft delete)
   */
  deleteCustomer(customerId: string): Observable<ApiResponse<void>> {
    return this.http.delete<ApiResponse<void>>(`${this.apiUrl}/${customerId}`);
  }

  /**
   * Search customers
   */
  searchCustomers(criteria: CustomerSearchCriteria): Observable<ApiResponse<PageResponse<Customer>>> {
    let params = new HttpParams();

    if (criteria.searchTerm) {
      params = params.set('q', criteria.searchTerm);
    }
    if (criteria.customerType) {
      params = params.set('type', criteria.customerType);
    }
    if (criteria.customerCategory) {
      params = params.set('category', criteria.customerCategory);
    }
    if (criteria.page !== undefined) {
      params = params.set('page', criteria.page.toString());
    }
    if (criteria.size !== undefined) {
      params = params.set('size', criteria.size.toString());
    }
    if (criteria.sort) {
      params = params.set('sort', criteria.sort);
    }

    return this.http.get<ApiResponse<PageResponse<Customer>>>(`${this.apiUrl}/search`, { params });
  }

  /**
   * Get customers by type
   */
  getCustomersByType(type: CustomerType): Observable<ApiResponse<Customer[]>> {
    return this.http.get<ApiResponse<Customer[]>>(`${this.apiUrl}/type/${type}`);
  }

  /**
   * Get customers by category
   */
  getCustomersByCategory(category: CustomerCategory): Observable<ApiResponse<Customer[]>> {
    return this.http.get<ApiResponse<Customer[]>>(`${this.apiUrl}/category/${category}`);
  }

  /**
   * Validate customer existence
   */
  validateCustomer(customerId: string): Observable<ApiResponse<boolean>> {
    return this.http.get<ApiResponse<boolean>>(`${this.apiUrl}/${customerId}/validate`);
  }

  /**
   * Check if customer ID is available
   */
  checkCustomerIdAvailability(customerId: string): Observable<ApiResponse<boolean>> {
    return this.http.get<ApiResponse<boolean>>(`${this.apiUrl}/check-availability/${customerId}`);
  }

  /**
   * Get customer enquiry history
   */
  getCustomerEnquiries(customerId: string): Observable<ApiResponse<any[]>> {
    return this.http.get<ApiResponse<any[]>>(`${this.apiUrl}/${customerId}/enquiries`);
  }

  /**
   * Export customers to Excel/CSV
   */
  exportCustomers(criteria: CustomerSearchCriteria, format: 'excel' | 'csv' = 'excel'): Observable<Blob> {
    let params = new HttpParams().set('format', format);

    if (criteria.searchTerm) {
      params = params.set('q', criteria.searchTerm);
    }
    if (criteria.customerType) {
      params = params.set('type', criteria.customerType);
    }
    if (criteria.customerCategory) {
      params = params.set('category', criteria.customerCategory);
    }

    return this.http.get(`${this.apiUrl}/export`, {
      params,
      responseType: 'blob'
    });
  }
}