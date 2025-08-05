import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '@environments/environment';
import {
  ApiResponse,
  PageResponse,
  Enquiry,
  EnquiryCreateRequest,
  EnquirySearchCriteria,
  EnquiryStage
} from '@core/models/interfaces';

@Injectable({
  providedIn: 'root'
})
export class EnquiryService {
  private readonly apiUrl = `${environment.apiUrl}/enquiries`;

  constructor(private http: HttpClient) {}

  /**
   * Create a new enquiry
   */
  createEnquiry(request: EnquiryCreateRequest): Observable<ApiResponse<Enquiry>> {
    return this.http.post<ApiResponse<Enquiry>>(this.apiUrl, request);
  }

  /**
   * Get enquiry by ID
   */
  getEnquiryById(enquiryId: number): Observable<ApiResponse<Enquiry>> {
    return this.http.get<ApiResponse<Enquiry>>(`${this.apiUrl}/${enquiryId}`);
  }

  /**
   * Get enquiry by enquiry number
   */
  getEnquiryByNumber(enquiryNo: string): Observable<ApiResponse<Enquiry>> {
    return this.http.get<ApiResponse<Enquiry>>(`${this.apiUrl}/number/${enquiryNo}`);
  }

  /**
   * Get all enquiries with pagination
   */
  getAllEnquiries(page: number = 0, size: number = 20, sort?: string): Observable<ApiResponse<PageResponse<Enquiry>>> {
    let params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());
    
    if (sort) {
      params = params.set('sort', sort);
    }

    return this.http.get<ApiResponse<PageResponse<Enquiry>>>(this.apiUrl, { params });
  }

  /**
   * Get enquiries by customer ID
   */
  getEnquiriesByCustomer(customerId: string): Observable<ApiResponse<Enquiry[]>> {
    return this.http.get<ApiResponse<Enquiry[]>>(`${this.apiUrl}/customer/${customerId}`);
  }

  /**
   * Get enquiries by stage
   */
  getEnquiriesByStage(stage: EnquiryStage, page: number = 0, size: number = 20): Observable<ApiResponse<PageResponse<Enquiry>>> {
    const params = new HttpParams()
      .set('page', page.toString())
      .set('size', size.toString());

    return this.http.get<ApiResponse<PageResponse<Enquiry>>>(`${this.apiUrl}/stage/${stage}`, { params });
  }

  /**
   * Update enquiry stage
   */
  updateEnquiryStage(enquiryId: number, stage: EnquiryStage): Observable<ApiResponse<Enquiry>> {
    return this.http.put<ApiResponse<Enquiry>>(`${this.apiUrl}/${enquiryId}/stage/${stage}`, {});
  }

  /**
   * Delete enquiry (soft delete)
   */
  deleteEnquiry(enquiryId: number): Observable<ApiResponse<void>> {
    return this.http.delete<ApiResponse<void>>(`${this.apiUrl}/${enquiryId}`);
  }

  /**
   * Search enquiries
   */
  searchEnquiries(criteria: EnquirySearchCriteria): Observable<ApiResponse<PageResponse<Enquiry>>> {
    let params = new HttpParams();

    if (criteria.searchTerm) {
      params = params.set('q', criteria.searchTerm);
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

    return this.http.get<ApiResponse<PageResponse<Enquiry>>>(`${this.apiUrl}/search`, { params });
  }

  /**
   * Get enquiry statistics
   */
  getEnquiryStats(): Observable<any> {
    // This would be a custom endpoint for dashboard statistics
    return this.http.get<any>(`${this.apiUrl}/stats`);
  }

  /**
   * Export enquiries to Excel/CSV
   */
  exportEnquiries(criteria: EnquirySearchCriteria, format: 'excel' | 'csv' = 'excel'): Observable<Blob> {
    let params = new HttpParams().set('format', format);

    if (criteria.searchTerm) {
      params = params.set('q', criteria.searchTerm);
    }
    if (criteria.enquiryStage) {
      params = params.set('stage', criteria.enquiryStage);
    }
    if (criteria.dateFrom) {
      params = params.set('dateFrom', criteria.dateFrom);
    }
    if (criteria.dateTo) {
      params = params.set('dateTo', criteria.dateTo);
    }

    return this.http.get(`${this.apiUrl}/export`, {
      params,
      responseType: 'blob'
    });
  }

  /**
   * Get enquiry follow-up reminders
   */
  getFollowUpReminders(): Observable<ApiResponse<Enquiry[]>> {
    return this.http.get<ApiResponse<Enquiry[]>>(`${this.apiUrl}/follow-ups`);
  }

  /**
   * Update enquiry priority
   */
  updateEnquiryPriority(enquiryId: number, priority: string): Observable<ApiResponse<Enquiry>> {
    return this.http.patch<ApiResponse<Enquiry>>(`${this.apiUrl}/${enquiryId}/priority`, { priority });
  }

  /**
   * Add notes to enquiry
   */
  addEnquiryNote(enquiryId: number, note: string): Observable<ApiResponse<any>> {
    return this.http.post<ApiResponse<any>>(`${this.apiUrl}/${enquiryId}/notes`, { note });
  }

  /**
   * Get enquiry timeline/history
   */
  getEnquiryTimeline(enquiryId: number): Observable<ApiResponse<any[]>> {
    return this.http.get<ApiResponse<any[]>>(`${this.apiUrl}/${enquiryId}/timeline`);
  }
}