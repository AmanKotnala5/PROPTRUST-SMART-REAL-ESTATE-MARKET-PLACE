/**
 * PropTrust - Core API and Client Service Layer
 */

const API_BASE_URL = 'http://localhost:8080';

const PropTrustAPI = {
    // ------------------------------------------------------------------------
    // Token and Session Management
    // ------------------------------------------------------------------------
    getToken() {
        return localStorage.getItem('proptrust_token');
    },

    setToken(token) {
        localStorage.setItem('proptrust_token', token);
    },

    getUser() {
        const userStr = localStorage.getItem('proptrust_user');
        try {
            return userStr ? JSON.parse(userStr) : null;
        } catch (e) {
            return null;
        }
    },

    setUser(user) {
        localStorage.setItem('proptrust_user', JSON.stringify(user));
    },

    clearSession() {
        localStorage.removeItem('proptrust_token');
        localStorage.removeItem('proptrust_user');
    },

    isAuthenticated() {
        return !!this.getToken();
    },

    getUserRole() {
        const u = this.getUser();
        return u ? u.role : null;
    },

    // ------------------------------------------------------------------------
    // HTTP Fetch Wrapper with Authorization
    // ------------------------------------------------------------------------
    async request(endpoint, options = {}) {
        const url = endpoint.startsWith('http') ? endpoint : `${API_BASE_URL}${endpoint}`;
        const headers = options.headers || {};

        const token = this.getToken();
        if (token) {
            headers['Authorization'] = `Bearer ${token}`;
        }

        if (!(options.body instanceof FormData) && !headers['Content-Type']) {
            headers['Content-Type'] = 'application/json';
        }

        const config = {
            ...options,
            headers
        };

        try {
            const response = await fetch(url, config);

            if (response.status === 401) {
                // Token expired or invalid
                this.clearSession();
                if (!window.location.pathname.includes('login.html') && !window.location.pathname.includes('register.html')) {
                    this.showToast('Your session has expired. Please log in again.', 'warning');
                }
                throw new Error('Unauthorized');
            }

            if (response.status === 204) {
                return null;
            }

            const data = await response.json().catch(() => null);

            if (!response.ok) {
                const message = (data && data.message) || (data && data.error) || 'An error occurred with the request';
                throw new Error(message);
            }

            return data;
        } catch (error) {
            console.error('API Error:', error);
            throw error;
        }
    },

    // ------------------------------------------------------------------------
    // Auth Endpoints
    // ------------------------------------------------------------------------
    async login(email, password) {
        const res = await this.request('/api/auth/login', {
            method: 'POST',
            body: JSON.stringify({ email, password })
        });
        this.setToken(res.token);
        this.setUser({
            id: res.id,
            fullName: res.fullName,
            email: res.email,
            phone: res.phone,
            role: res.role
        });
        return res;
    },

    async register(data) {
        const res = await this.request('/api/auth/register', {
            method: 'POST',
            body: JSON.stringify(data)
        });
        this.setToken(res.token);
        this.setUser({
            id: res.id,
            fullName: res.fullName,
            email: res.email,
            phone: res.phone,
            role: res.role
        });
        return res;
    },

    async getProfile() {
        return this.request('/api/auth/me');
    },

    // ------------------------------------------------------------------------
    // Properties Endpoints
    // ------------------------------------------------------------------------
    async getFeaturedProperties() {
        return this.request('/api/properties/featured');
    },

    async getRecentProperties() {
        return this.request('/api/properties/recent');
    },

    async getPropertyById(id) {
        return this.request(`/api/properties/${id}`);
    },

    async searchProperties(params = {}) {
        const queryParams = new URLSearchParams();
        Object.entries(params).forEach(([key, val]) => {
            if (val !== undefined && val !== null && val !== '') {
                queryParams.append(key, val);
            }
        });
        return this.request(`/api/properties?${queryParams.toString()}`);
    },

    async searchPropertiesAdvanced(filterBody) {
        return this.request('/api/properties/search', {
            method: 'POST',
            body: JSON.stringify(filterBody)
        });
    },

    async getAllAmenities() {
        return this.request('/api/amenities');
    },

    async getAllStateConfigs() {
        return this.request('/api/calculator/states');
    },

    // ------------------------------------------------------------------------
    // Owner Endpoints
    // ------------------------------------------------------------------------
    async getOwnerProperties() {
        return this.request('/api/owner/properties');
    },

    async createProperty(formData) {
        return this.request('/api/owner/properties', {
            method: 'POST',
            body: formData
        });
    },

    async updateProperty(id, data) {
        return this.request(`/api/owner/properties/${id}`, {
            method: 'PUT',
            body: JSON.stringify(data)
        });
    },

    async deleteProperty(id) {
        return this.request(`/api/owner/properties/${id}`, {
            method: 'DELETE'
        });
    },

    async uploadPropertyImages(id, files) {
        const formData = new FormData();
        Array.from(files).forEach(f => formData.append('images', f));
        return this.request(`/api/owner/properties/${id}/images`, {
            method: 'POST',
            body: formData
        });
    },

    async reactivateListing(id) {
        return this.request(`/api/owner/properties/${id}/reactivate`, {
            method: 'POST'
        });
    },

    async updateAvailability(id, status) {
        return this.request(`/api/owner/properties/${id}/availability?status=${status}`, {
            method: 'PATCH'
        });
    },

    async uploadVerificationDocs(propertyId, reraNumber, ownershipDoc, identityProof, taxReceipt) {
        const formData = new FormData();
        if (reraNumber) formData.append('reraNumber', reraNumber);
        if (ownershipDoc) formData.append('ownershipDoc', ownershipDoc);
        if (identityProof) formData.append('identityProof', identityProof);
        if (taxReceipt) formData.append('taxReceipt', taxReceipt);

        return this.request(`/api/verification/property/${propertyId}/upload`, {
            method: 'POST',
            body: formData
        });
    },

    // ------------------------------------------------------------------------
    // Cost Calculator Endpoints
    // ------------------------------------------------------------------------
    async calculateCost(calcData) {
        return this.request('/api/calculator/calculate', {
            method: 'POST',
            body: JSON.stringify(calcData)
        });
    },

    async calculatePropertyCost(propertyId, stateName, buyerType, loanPercentage, interestRate, tenureYears) {
        const params = new URLSearchParams({
            stateName: stateName || '',
            buyerType: buyerType || 'MALE',
            loanPercentage: loanPercentage || 80,
            interestRate: interestRate || 8.5,
            tenureYears: tenureYears || 20
        });
        return this.request(`/api/calculator/property/${propertyId}?${params.toString()}`);
    },

    // ------------------------------------------------------------------------
    // Comparison Endpoints
    // ------------------------------------------------------------------------
    async compareProperties(propertyIds) {
        return this.request('/api/comparisons', {
            method: 'POST',
            body: JSON.stringify({ propertyIds })
        });
    },

    // ------------------------------------------------------------------------
    // Recommendations Endpoints
    // ------------------------------------------------------------------------
    async getRecommendations(recData) {
        return this.request('/api/recommendations', {
            method: 'POST',
            body: JSON.stringify(recData)
        });
    },

    async getPersonalizedRecommendations() {
        return this.request('/api/recommendations/personalized');
    },

    // ------------------------------------------------------------------------
    // Enquiries & Visits Endpoints
    // ------------------------------------------------------------------------
    async sendEnquiry(enquiryData) {
        return this.request('/api/enquiries', {
            method: 'POST',
            body: JSON.stringify(enquiryData)
        });
    },

    async getUserEnquiries() {
        return this.request('/api/enquiries/my');
    },

    async getOwnerEnquiries() {
        return this.request('/api/enquiries/owner');
    },

    async respondToEnquiry(enquiryId, reply, status) {
        return this.request(`/api/enquiries/${enquiryId}/respond`, {
            method: 'PUT',
            body: JSON.stringify({ reply, status })
        });
    },

    async scheduleVisit(visitData) {
        return this.request('/api/visits', {
            method: 'POST',
            body: JSON.stringify(visitData)
        });
    },

    async getUserVisits() {
        return this.request('/api/visits/my');
    },

    async getOwnerVisits() {
        return this.request('/api/visits/owner');
    },

    async updateVisitStatus(visitId, status, ownerNotes) {
        return this.request(`/api/visits/${visitId}/status`, {
            method: 'PUT',
            body: JSON.stringify({ status, ownerNotes })
        });
    },

    // ------------------------------------------------------------------------
    // Favourites / Wishlist Endpoints
    // ------------------------------------------------------------------------
    async addFavourite(propertyId) {
        return this.request(`/api/favourites/${propertyId}`, { method: 'POST' });
    },

    async removeFavourite(propertyId) {
        return this.request(`/api/favourites/${propertyId}`, { method: 'DELETE' });
    },

    async getUserFavourites() {
        return this.request('/api/favourites');
    },

    async isFavourite(propertyId) {
        return this.request(`/api/favourites/${propertyId}/check`);
    },

    // ------------------------------------------------------------------------
    // Notifications Endpoints
    // ------------------------------------------------------------------------
    async getNotifications() {
        return this.request('/api/notifications');
    },

    async markNotificationRead(id) {
        return this.request(`/api/notifications/${id}/read`, { method: 'PATCH' });
    },

    async markAllNotificationsRead() {
        return this.request('/api/notifications/read-all', { method: 'POST' });
    },

    async getUnreadNotificationCount() {
        return this.request('/api/notifications/unread-count');
    },

    // ------------------------------------------------------------------------
    // Admin Dashboard Endpoints
    // ------------------------------------------------------------------------
    async getAdminDashboardStats() {
        return this.request('/api/admin/dashboard');
    },

    async getAdminUsers() {
        return this.request('/api/admin/users');
    },

    async toggleUserStatus(userId, active) {
        return this.request(`/api/admin/users/${userId}/toggle-status?active=${active}`, { method: 'PATCH' });
    },

    async getAdminProperties() {
        return this.request('/api/admin/properties');
    },

    async getAdminVerifications(status) {
        const url = status ? `/api/verification/admin/all?status=${status}` : '/api/verification/admin/all';
        return this.request(url);
    },

    async reviewVerification(id, status, adminNotes) {
        return this.request(`/api/verification/admin/${id}/review`, {
            method: 'PUT',
            body: JSON.stringify({ status, adminNotes })
        });
    },

    async getDuplicateAlerts() {
        return this.request('/api/admin/duplicates');
    },

    async resolveDuplicateAlert(id, status) {
        return this.request(`/api/admin/duplicates/${id}/resolve`, {
            method: 'PUT',
            body: JSON.stringify({ status })
        });
    },

    // ------------------------------------------------------------------------
    // Formatting & Utility Helpers
    // ------------------------------------------------------------------------
    formatPrice(amount, category) {
        if (!amount && amount !== 0) return '₹0';
        const num = Number(amount);
        if (category === 'RENT' || category === 'PG') {
            return `₹${num.toLocaleString('en-IN')}/mo`;
        }
        if (num >= 10000000) {
            return `₹${(num / 10000000).toFixed(2)} Cr`;
        }
        if (num >= 100000) {
            return `₹${(num / 100000).toFixed(2)} Lac`;
        }
        return `₹${num.toLocaleString('en-IN')}`;
    },

    formatCurrency(amount) {
        if (!amount && amount !== 0) return '₹0';
        return `₹${Number(amount).toLocaleString('en-IN', { maximumFractionDigits: 0 })}`;
    },

    formatDate(dateStr) {
        if (!dateStr) return '';
        const d = new Date(dateStr);
        return d.toLocaleDateString('en-IN', { day: 'numeric', month: 'short', year: 'numeric' });
    },

    showToast(message, type = 'info') {
        let container = document.getElementById('toastContainer');
        if (!container) {
            container = document.createElement('div');
            container.id = 'toastContainer';
            container.className = 'toast-container-pt';
            document.body.appendChild(container);
        }

        const iconMap = {
            success: 'bi-check-circle-fill text-success',
            danger: 'bi-exclamation-triangle-fill text-danger',
            warning: 'bi-exclamation-circle-fill text-warning',
            info: 'bi-info-circle-fill text-primary'
        };

        const toast = document.createElement('div');
        toast.className = 'toast align-items-center show shadow-lg border-0 mb-2';
        toast.setAttribute('role', 'alert');
        toast.style.minWidth = '320px';
        toast.style.backgroundColor = '#ffffff';

        toast.innerHTML = `
            <div class="d-flex p-3">
                <i class="bi ${iconMap[type] || iconMap.info} fs-5 me-2"></i>
                <div class="toast-body p-0 flex-grow-1" style="font-size: 0.92rem; font-weight: 500;">
                    ${message}
                </div>
                <button type="button" class="btn-close ms-2 m-auto" data-bs-dismiss="toast" aria-label="Close"></button>
            </div>
        `;

        container.appendChild(toast);
        const bsToast = new bootstrap.Toast(toast, { delay: 4000 });
        bsToast.show();

        toast.addEventListener('hidden.bs.toast', () => {
            toast.remove();
        });
    }
};

window.PropTrustAPI = PropTrustAPI;
