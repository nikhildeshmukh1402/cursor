# Dealer Management System - Angular Frontend

This is a complete Angular frontend application for the Mahindra Truck and Bus Dealer Management System. It provides a modern, responsive interface that perfectly replicates the original form design while offering enhanced user experience and functionality.

## 🚀 Features

- **Pixel-Perfect Design**: Exact replica of the original Mahindra Dealer Management System interface
- **Responsive Layout**: Mobile-first design that works on all devices
- **Real-time Validation**: Comprehensive form validation with instant feedback
- **Dynamic Forms**: Reactive forms with conditional fields and dynamic arrays
- **API Integration**: Full integration with Spring Boot backend
- **Modern UI/UX**: Clean, professional interface with smooth animations
- **Accessibility**: WCAG compliant with keyboard navigation and screen reader support
- **Performance Optimized**: Lazy loading, OnPush change detection, and optimized builds

## 🏗️ Architecture

### Technology Stack
- **Framework**: Angular 17
- **UI Library**: Bootstrap 5.3 + Custom CSS
- **Forms**: Angular Reactive Forms
- **HTTP Client**: Angular HttpClient with RxJS
- **Icons**: Font Awesome 4.7
- **Build Tool**: Angular CLI with Webpack
- **Package Manager**: npm

### Project Structure
```
src/
├── app/
│   ├── core/                          # Core module (singleton services, models)
│   │   ├── models/
│   │   │   ├── enums.ts              # All enum definitions
│   │   │   └── interfaces.ts         # TypeScript interfaces
│   │   └── services/
│   │       ├── enquiry.service.ts    # Enquiry API service
│   │       └── customer.service.ts   # Customer API service
│   ├── features/                      # Feature modules
│   │   ├── enquiry/
│   │   │   └── components/
│   │   │       └── enquiry-create/   # Main enquiry form
│   │   ├── customer/
│   │   └── dashboard/
│   ├── shared/                        # Shared components and utilities
│   ├── app.component.ts               # Root component
│   ├── app.module.ts                  # Root module
│   └── app.routes.ts                  # Application routing
├── environments/                      # Environment configurations
├── assets/                           # Static assets
└── styles.scss                      # Global styles
```

## 🛠️ Setup Instructions

### Prerequisites
- Node.js 18+ and npm
- Angular CLI: `npm install -g @angular/cli`
- Running Spring Boot backend (see BACKEND_README.md)

### Installation & Running

1. **Navigate to Frontend Directory**:
   ```bash
   cd /workspace/frontend
   ```

2. **Install Dependencies**:
   ```bash
   npm install
   ```

3. **Start Development Server**:
   ```bash
   npm start
   # or
   ng serve
   ```

4. **Open Application**:
   ```
   http://localhost:4200
   ```

5. **Build for Production**:
   ```bash
   npm run build:prod
   # or
   ng build --configuration production
   ```

### Backend Integration

Ensure the Spring Boot backend is running on `http://localhost:8080/api`. The frontend automatically connects to this endpoint.

To change the API URL, update `src/environments/environment.ts`:
```typescript
export const environment = {
  production: false,
  apiUrl: 'http://your-api-url/api'  // Change this
};
```

## 📋 Core Components

### 1. Enquiry Creation Form (`EnquiryCreateComponent`)

**Location**: `src/app/features/enquiry/components/enquiry-create/`

**Features**:
- **Reactive Forms**: Robust form handling with validation
- **Dynamic Vehicle Details**: Add/remove multiple vehicle specifications
- **Auto-population**: Customer details auto-fill when Customer ID is selected
- **Real-time Validation**: Instant feedback for required fields
- **Responsive Design**: Works perfectly on mobile and desktop

**Form Sections**:
1. **Enquiry Information**:
   - Prospect No., Prospect Date (auto-generated)
   - Enquiry No., Enquiry Date (auto-generated)
   - Customer details (ID, Name, Type, Category, Contact)
   - User, Source of Enquiry, Segment, Microhub
   - Multiple Contacts, Exchange Vehicle Info

2. **Interested Model Information**:
   - Model Code, Vehicle Category, Platform
   - Model Offered, Gear box, Cabin, Wheelbase
   - Suspension, Load Body Type, HVAC, ABS
   - Tyre, Colour, Seating Capacity, Sitting Layout
   - Steering, Speed Governor, Emission Norms
   - GPS, Vehicle Length, Quantity, Expected Price

**Key Methods**:
```typescript
onSubmit()              // Form submission with validation
addVehicleDetail()      // Add new vehicle detail row
removeVehicleDetail()   // Remove vehicle detail row
onModelCodeChange()     // Auto-populate model details
loadCustomerDetails()   // Fetch customer info by ID
```

### 2. Services Architecture

#### EnquiryService (`src/app/core/services/enquiry.service.ts`)
```typescript
// Key methods
createEnquiry(request)          // POST /enquiries
getEnquiryById(id)             // GET /enquiries/{id}
getAllEnquiries(page, size)     // GET /enquiries
updateEnquiryStage(id, stage)   // PUT /enquiries/{id}/stage/{stage}
searchEnquiries(criteria)       // GET /enquiries/search
```

#### CustomerService (`src/app/core/services/customer.service.ts`)
```typescript
// Key methods
createCustomer(request)         // POST /customers
getCustomerById(id)            // GET /customers/{id}
getAllCustomers(page, size)     // GET /customers
searchCustomers(criteria)       // GET /customers/search
```

## 🎨 UI/UX Features

### Design System
- **Colors**: Mahindra Red (#dc3545) primary theme
- **Typography**: Inter font family for modern readability
- **Layout**: Bootstrap grid system with custom components
- **Components**: Form controls, buttons, cards, navigation

### Responsive Breakpoints
- **Mobile**: 0-576px (Single column layout)
- **Tablet**: 577-768px (Adjusted column layout)
- **Desktop**: 769px+ (Full 6-column layout as per original)

### Accessibility Features
- ARIA labels and roles
- Keyboard navigation support
- Focus management
- Screen reader compatibility
- High contrast support

## 🔧 Form Validation

### Built-in Validators
```typescript
// Required fields
Validators.required

// Email validation
Validators.email

// Custom validators
Validators.min(1)              // Minimum quantity
Validators.maxLength(100)      // Maximum text length
```

### Custom Validation Messages
The form provides contextual error messages for:
- Required field validation
- Format validation (email, phone)
- Business rule validation
- API error responses

### Validation States
- **Pristine**: Field not touched
- **Dirty**: Field has been modified
- **Touched**: Field has been focused
- **Valid/Invalid**: Validation state
- **Pending**: Async validation in progress

## 📱 Responsive Design

### Mobile Optimizations
- **Stacked Layout**: Single column on mobile devices
- **Touch-Friendly**: Larger touch targets for mobile
- **Optimized Forms**: Better mobile form experience
- **Collapsible Sections**: Accordion-style sections on small screens

### Tablet Optimizations
- **Hybrid Layout**: 2-3 columns on tablets
- **Optimized Navigation**: Touch-friendly navigation
- **Readable Text**: Appropriate font sizes

### Desktop Experience
- **Full Layout**: Original 6-column grid layout
- **Rich Interactions**: Hover effects and transitions
- **Keyboard Shortcuts**: Enhanced keyboard navigation

## 🔄 State Management

### Form State
```typescript
// Form initialization
private initializeForm(): void {
  this.enquiryForm = this.fb.group({
    // Form controls with validators
  });
}

// Form submission
onSubmit(): void {
  if (this.enquiryForm.valid) {
    // Submit to API
  } else {
    // Show validation errors
  }
}
```

### Loading States
- **Global Loading**: Overlay during API calls
- **Button Loading**: Disabled state with spinner
- **Form Loading**: Skeleton loading for form data

### Error Handling
- **Form Errors**: Field-level validation errors
- **API Errors**: Server response error handling
- **Network Errors**: Connection failure handling
- **User Feedback**: Toast notifications and alerts

## 🚀 Performance Optimizations

### Build Optimizations
- **Tree Shaking**: Unused code elimination
- **Code Splitting**: Lazy-loaded feature modules
- **Bundle Analysis**: Optimized bundle sizes
- **Compression**: Gzip compression enabled

### Runtime Optimizations
- **OnPush Change Detection**: Reduced change detection cycles
- **TrackBy Functions**: Optimized *ngFor rendering
- **Lazy Loading**: Feature modules loaded on demand
- **Service Workers**: Caching strategies (production)

### Loading Performance
- **Critical CSS**: Inlined critical styles
- **Font Loading**: Optimized web font loading
- **Image Optimization**: Responsive images with srcset
- **Preloading**: Strategic resource preloading

## 🧪 Development Workflow

### Development Commands
```bash
# Start development server
npm start

# Run tests
npm test

# Run e2e tests
npm run e2e

# Lint code
npm run lint

# Build for production
npm run build:prod

# Analyze bundle
npm run analyze
```

### Code Quality
- **TypeScript**: Strict type checking enabled
- **ESLint**: Code linting with Angular rules
- **Prettier**: Code formatting
- **Husky**: Pre-commit hooks

### Testing Strategy
- **Unit Tests**: Component and service testing
- **Integration Tests**: API integration testing
- **E2E Tests**: End-to-end user workflow testing
- **Accessibility Tests**: a11y compliance testing

## 🔐 Security Features

### Input Sanitization
- **XSS Protection**: Angular's built-in sanitization
- **CSRF Protection**: Token-based protection
- **Input Validation**: Client and server-side validation

### Authentication Integration
- **JWT Support**: Ready for JWT token integration
- **Route Guards**: Protected routes implementation
- **Session Management**: Automatic session handling

## 📊 Browser Support

### Supported Browsers
- **Chrome**: 90+
- **Firefox**: 88+
- **Safari**: 14+
- **Edge**: 90+
- **Mobile Chrome**: 90+
- **Mobile Safari**: 14+

### Progressive Enhancement
- **Core Functionality**: Works in all supported browsers
- **Enhanced Features**: Advanced features in modern browsers
- **Graceful Degradation**: Fallbacks for older browsers

## 🚀 Deployment

### Build Commands
```bash
# Development build
ng build

# Production build
ng build --configuration production

# Staging build
ng build --configuration staging
```

### Deployment Options
1. **Static Hosting**: Netlify, Vercel, GitHub Pages
2. **CDN Deployment**: AWS CloudFront, Azure CDN
3. **Container Deployment**: Docker with nginx
4. **Traditional Hosting**: Apache, nginx servers

### Environment Configuration
```typescript
// development
export const environment = {
  production: false,
  apiUrl: 'http://localhost:8080/api'
};

// production
export const environment = {
  production: true,
  apiUrl: 'https://api.dealermanagement.com/api'
};
```

## 🔄 Integration with Backend

### API Integration
```typescript
// Service example
createEnquiry(request: EnquiryCreateRequest): Observable<ApiResponse<Enquiry>> {
  return this.http.post<ApiResponse<Enquiry>>(`${this.apiUrl}/enquiries`, request);
}
```

### Data Flow
1. **User Input**: Form data capture
2. **Validation**: Client-side validation
3. **API Call**: HTTP request to backend
4. **Response Handling**: Success/error handling
5. **UI Update**: Form state and user feedback

### Error Handling
```typescript
// Error handling pattern
this.enquiryService.createEnquiry(request).subscribe({
  next: (response) => {
    // Handle success
  },
  error: (error) => {
    // Handle error
    console.error('Error creating enquiry:', error);
  }
});
```

## 📞 Support & Troubleshooting

### Common Issues

1. **API Connection Issues**:
   - Check backend server is running
   - Verify API URL in environment.ts
   - Check CORS configuration

2. **Build Issues**:
   - Clear node_modules: `rm -rf node_modules && npm install`
   - Clear Angular cache: `ng cache clean`
   - Check TypeScript version compatibility

3. **Form Issues**:
   - Check form validation rules
   - Verify field names match API
   - Check reactive form structure

### Debug Commands
```bash
# Enable verbose logging
ng serve --verbose

# Check bundle size
ng build --stats-json
npx webpack-bundle-analyzer dist/dealer-management-frontend/stats.json

# Check for unused code
npx depcheck
```

### Development Tips
1. **Use Angular DevTools**: Browser extension for debugging
2. **Enable Source Maps**: For better debugging experience
3. **Use RxJS Operators**: For better reactive programming
4. **Follow Angular Style Guide**: Consistent code structure

---

**Note**: This frontend perfectly integrates with the Spring Boot backend and provides a complete, production-ready dealer management solution with modern web standards and exceptional user experience.