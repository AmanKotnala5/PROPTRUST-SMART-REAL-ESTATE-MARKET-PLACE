[README.md](https://github.com/user-attachments/files/35747087/README.md)
# PropTrust – Smart Real Estate Marketplace

PropTrust is an enterprise-grade, trust-focused real estate marketplace engineered with **Java 21**, **Spring Boot 3**, **Spring Security (JWT)**, **Spring Data JPA (Hibernate)**, **MySQL 8.0**, **Bootstrap 5**, **Chart.js**, and **Leaflet OpenStreetMap**.

PropTrust eliminates the four chronic pitfalls of Indian real estate portals: phantom/fake listings, duplicate broker spam, stale availability, and hidden transaction costs.

---

## 1. Key System Architecture & Technologies

### Backend
- **Framework**: Spring Boot 3.3.5
- **Language**: Java 17 / 21
- **Security**: Spring Security 6 with stateless JWT Bearer Token authentication & BCrypt hashing
- **ORM & Data**: Spring Data JPA & Hibernate 6 with MySQL Connector/J
- **Validation**: Jakarta Bean Validation
- **Scheduled Tasks**: Spring Task Scheduler (`@EnableScheduling`) for automatic 30-day listing expiry
- **File Storage**: Local filesystem storage with unique UUID filename resolution (`uploads/properties`, `uploads/documents`)

### Database
- **Engine**: MySQL 8.0 (`proptrust_db`)
- **Entities**: Users, Properties, Property Images, Amenities, Property Verifications, Duplicate Flags, Enquiries, Visits, Favourites, Notifications, State Cost Configs.

### Frontend
- **Structure & Style**: HTML5, CSS3, Bootstrap 5.3, Bootstrap Icons
- **Data Visualizations**: Chart.js (Category distribution, Verification breakdowns, User roles, Cost breakdown donut)
- **Geographic Mapping**: Leaflet.js with OpenStreetMap (Interactive property coordinates and pins)
- **Integration**: Vanilla JavaScript (Fetch API with central `PropTrustAPI` client)

---

## 2. Core Functional Modules

### A. Role-Based Authentication & Authorization
Supports 4 distinct user roles with protected routes and role-specific portal dashboards:
1. **BUYER**: Search listings, compare properties, calculate stamp duty/EMI, schedule visits, send enquiries, save wishlist, receive recommendations.
2. **TENANT**: Filter rental apartments and PG/Co-Living rooms with amenities like meals, housekeeping, and Wi-Fi.
3. **OWNER**: Full property CRUD, multiple image upload, legal document upload, availability management, Reactivate expired listings, respond to enquiries and visit requests.
4. **ADMIN**: Executive oversight, Chart.js metrics, document verification adjudication (VERIFIED, UNDER_REVIEW, REJECTED), duplicate alert resolution, user management, property moderation.

### B. Weighted Duplicate Property Detection Algorithm
PropTrust uses a weighted multi-factor similarity score (0.0% to 100.0%) to prevent multiple agents or spam accounts from cluttering search results:
$$\text{Score} = w_{\text{addr}} \cdot S_{\text{addr}} + w_{\text{city}} \cdot S_{\text{city}} + w_{\text{bhk}} \cdot S_{\text{bhk}} + w_{\text{area}} \cdot S_{\text{area}} + w_{\text{price}} \cdot S_{\text{price}} + w_{\text{owner}} \cdot S_{\text{owner}}$$
- **Location / Society Token Match (35%)**: Tokenized Jaccard similarity and Levenshtein comparison.
- **City Match (10%)**: Exact city check.
- **BHK & Bathrooms Match (15%)**: Exact layout configuration.
- **Carpet Area Match (20%)**: Proximity tolerance within $\pm 15\%$.
- **Price Match (10%)**: Proximity tolerance within $\pm 15\%$.
- **Owner Contact Proximity (10%)**: Matching owner contact phone or identity.
- **Adjudication**: If score $\ge 70\%$, the listing is flagged for Admin review without automatic rejection, preventing false positives.

### C. Automatic 30-Day Listing Expiry (Spring Scheduler)
- `@Scheduled` task queries properties older than 30 days (`expires_at < NOW()`).
- Automatically transitions availability status to `EXPIRED`.
- Expired listings are filtered out of public search results.
- Automated notification is dispatched to the listing owner.
- Owner Dashboard provides a 1-click **Confirm Availability & Reactivate** button that resets `expires_at = NOW() + 30 days` and restores status to `AVAILABLE`.

### D. Property Document Verification Workflow
- Owners submit:
  - Registered Sale Deed / Index II
  - Identity Proof (Aadhaar / PAN / Passport)
  - Latest Utility or Property Tax Receipt
  - State RERA Registration ID (where applicable)
- Admin reviews documents via the Document Verification Queue.
- On approval, the listing earns the green **Platform-Verified Badge** with an interactive disclosure modal:
  > *Platform-Reviewed Verification: Verified against submitted identity & ownership documentation. Not a substitute for formal legal title search.*

### E. Total Property Cost & Home Loan EMI Calculator
- Configurable state-specific tax rules stored in database (`state_cost_configs`):
  - **Maharashtra**: 6.0% Male, 5.0% Female, 5.5% Joint, 1.0% Registration (capped at ₹30,000)
  - **Karnataka**: 5.0% Male, 3.0% Female, 4.0% Joint, 2.0% Registration
  - **Delhi**: 6.0% Male, 4.0% Female, 5.0% Joint, 1.0% Registration
  - **Tamil Nadu**: 7.0% Stamp Duty, 4.0% Registration
  - **Telangana, Gujarat, UP, Rajasthan, Haryana, West Bengal**
- Financial breakdowns:
  - Total additional expenses (Stamp duty, registration fee, brokerage, maintenance advance, legal fees, furnishing)
  - Total estimated acquisition cost
  - Down payment required
  - Monthly EMI calculation:
    $$EMI = P \cdot r \cdot \frac{(1+r)^n}{(1+r)^n - 1}$$
  - Chart.js interactive donut chart breakdown

### F. Side-by-Side Property Comparison Matrix
- Allows comparing 2 to 4 properties simultaneously.
- Floating comparison drawer with real-time thumbnails across pages.
- Detailed matrix comparing price, price/sqft, BHK, bathrooms, carpet area, furnishing, parking, construction year, verification badge, and an exhaustive tick/cross amenities breakdown.

### G. Transparent Scored Smart Recommendations
- Rule-based transparent score (0 to 100):
  - Budget fit: up to 30 points
  - Preferred city / location: 25 points
  - Category match (Sale vs Rent vs PG): 15 points
  - BHK configuration: 15 points
  - Amenities overlap: up to 15 points
- Ranks properties and surfaces transparent match summaries (e.g., *"95% Match: Within desired budget, In preferred city (Pune), 3 BHK category"*).

---

## 3. Project Directory Structure

```
proptrust/
├── backend/
│   ├── pom.xml
│   └── src/
│       ├── main/
│       │   ├── java/com/proptrust/
│       │   │   ├── ProptrustApplication.java
│       │   │   ├── config/              # SecurityConfig, WebMvcConfig, DataInitializer
│       │   │   ├── controller/          # REST Controllers
│       │   │   ├── dto/                 # Request & Response DTOs
│       │   │   ├── entity/              # JPA Entities & Enums
│       │   │   ├── exception/           # Global Exception Handling
│       │   │   ├── repository/          # Spring Data JPA Repositories
│       │   │   ├── scheduler/           # ListingExpiryScheduler
│       │   │   ├── security/            # JWT Token Provider, Filter, UserDetailsService
│       │   │   └── service/             # Service Interfaces & Implementations
│       │   └── resources/
│       │       └── application.yml
├── frontend/
│   ├── css/
│   │   └── style.css                    # Unified Design System
│   ├── js/
│   │   ├── api.js                       # Central Fetch API Client
│   │   ├── auth.js                      # Route Protection & Session State
│   │   └── compare.js                   # Floating Comparison Drawer
│   ├── index.html                       # Homepage
│   ├── properties.html                  # Advanced Search, Filters & Leaflet Map
│   ├── property-details.html            # Listing Specs, Gallery, Verification Modal, Visits
│   ├── compare.html                     # Side-by-Side Comparison Matrix
│   ├── calculator.html                  # Total Purchase Cost & Home Loan EMI
│   ├── login.html                       # Sign In with 1-Click Demo Profiles
│   ├── register.html                    # User Registration (Buyer, Tenant, Owner)
│   ├── about.html                       # About PropTrust & 4 Trust Pillars
│   ├── contact.html                     # Contact Form & FAQs
│   ├── dashboard-owner.html             # Owner Portal (CRUD, Reactivate, Enquiries, Visits)
│   ├── dashboard-user.html              # Buyer/Tenant Portal (Wishlist, Visits, Recommendations)
│   └── dashboard-admin.html             # Admin Center (Verifications, Duplicates, Chart.js)
├── uploads/
│   ├── properties/                      # Stored Property Photographs
│   └── documents/                       # Stored Verification Legal Deeds
└── README.md
```

---

## 4. Pre-Configured Demo Accounts for Evaluation

All demo accounts use the standard password: `Password@123`

| Role | Email Address | Password | Primary Capabilities |
| :--- | :--- | :--- | :--- |
| **ADMIN** | `admin@proptrust.com` | `Password@123` | Moderate verifications, adjudicate duplicate alerts, Chart.js analytics |
| **OWNER 1** | `owner1@proptrust.com` | `Password@123` | Manage listings in Pune/Bangalore, reactivate listings, upload deeds |
| **OWNER 2** | `owner2@proptrust.com` | `Password@123` | Manage Mumbai sea-facing suites and Pune PG rooms, reply to inquiries |
| **BUYER** | `buyer@proptrust.com` | `Password@123` | Saved favourites, schedule property visits, view recommendations |
| **TENANT** | `tenant@proptrust.com` | `Password@123` | Explore PG and rental accommodations, submit inquiries |

*(Note: The `login.html` page includes convenient 1-Click Demo buttons to instantly populate any of these test credentials).*

---

## 5. How to Run the Application

### 1. Database Setup
Ensure MySQL Server 8.0 is running on `localhost:3306`.
```sql
CREATE DATABASE IF NOT EXISTS proptrust_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 2. Backend Startup
From the `proptrust/backend` directory:
```bash
mvn spring-boot:run
```
*Or run the packaged JAR:*
```bash
java -jar target/proptrust-backend-1.0.0.jar
```
*The Spring Boot server will initialize JPA entities, seed 18 master amenities, 10 state tax configurations, demo users, and realistic portfolio listings with images.*

### 3. Frontend Execution
The frontend consists of modern static HTML/CSS/JS files communicating with the backend via the Fetch API.
Open `proptrust/frontend/index.html` in any modern web browser or serve it via any static file server:
```bash
cd proptrust/frontend
# Using Python
python -m http.server 3000
# Or directly open in browser
start index.html
```
Access the application at `http://localhost:3000` (or directly via `file:///.../index.html`).
