/**
 * PropTrust - Auth State & Route Protection Service
 */

const PropTrustAuth = {
    init() {
        this.renderNavbarAuth();
        this.protectDashboardRoutes();
        this.loadUnreadNotificationCount();
    },

    renderNavbarAuth() {
        const authContainer = document.getElementById('navbarAuthSection');
        if (!authContainer) return;

        if (PropTrustAPI.isAuthenticated()) {
            const user = PropTrustAPI.getUser();
            const role = user ? user.role : 'USER';
            let dashboardUrl = 'dashboard-user.html';
            let dashboardLabel = 'My Dashboard';

            if (role === 'ADMIN') {
                dashboardUrl = 'dashboard-admin.html';
                dashboardLabel = 'Admin Console';
            } else if (role === 'OWNER') {
                dashboardUrl = 'dashboard-owner.html';
                dashboardLabel = 'Owner Portal';
            }

            authContainer.innerHTML = `
                <div class="d-flex align-items-center gap-2">
                    <!-- Notifications Dropdown -->
                    <div class="dropdown">
                        <button class="btn btn-light rounded-circle position-relative p-2" type="button" id="notifDropdownBtn" data-bs-toggle="dropdown" aria-expanded="false" title="Notifications">
                            <i class="bi bi-bell fs-5 text-secondary"></i>
                            <span id="notifBadge" class="position-absolute top-0 start-100 translate-middle badge rounded-pill bg-danger d-none" style="font-size: 0.65rem;">
                                0
                            </span>
                        </button>
                        <div class="dropdown-menu dropdown-menu-end shadow-lg p-0" aria-labelledby="notifDropdownBtn" style="width: 320px; max-height: 400px; overflow-y: auto;">
                            <div class="d-flex justify-content-between align-items-center p-3 border-bottom bg-light">
                                <h6 class="m-0 fw-bold">Notifications</h6>
                                <button class="btn btn-sm text-primary p-0" onclick="PropTrustAuth.markAllRead()">Mark all read</button>
                            </div>
                            <div id="notifListContainer" class="p-2">
                                <div class="text-center py-3 text-muted small">Loading notifications...</div>
                            </div>
                        </div>
                    </div>

                    <!-- User Account Dropdown -->
                    <div class="dropdown">
                        <button class="btn btn-outline-secondary d-flex align-items-center gap-2 rounded-pill px-3 py-1" type="button" id="userMenuBtn" data-bs-toggle="dropdown" aria-expanded="false">
                            <i class="bi bi-person-circle fs-5 text-primary"></i>
                            <span class="fw-semibold small text-truncate" style="max-width: 110px;">${user ? user.fullName.split(' ')[0] : 'Account'}</span>
                            <span class="badge bg-primary text-white" style="font-size: 0.65rem;">${role}</span>
                        </button>
                        <ul class="dropdown-menu dropdown-menu-end shadow border-0" aria-labelledby="userMenuBtn">
                            <li class="px-3 py-2 border-bottom">
                                <div class="fw-bold small text-dark">${user ? user.fullName : ''}</div>
                                <div class="text-muted" style="font-size: 0.78rem;">${user ? user.email : ''}</div>
                            </li>
                            <li><a class="dropdown-item py-2" href="${dashboardUrl}"><i class="bi bi-speedometer2 me-2 text-primary"></i>${dashboardLabel}</a></li>
                            ${role === 'BUYER' || role === 'TENANT' ? `<li><a class="dropdown-item py-2" href="dashboard-user.html#wishlist"><i class="bi bi-heart me-2 text-danger"></i>Saved Properties</a></li>` : ''}
                            ${role === 'OWNER' ? `<li><a class="dropdown-item py-2" href="dashboard-owner.html#add-property"><i class="bi bi-plus-circle me-2 text-success"></i>Add New Listing</a></li>` : ''}
                            <li><hr class="dropdown-divider"></li>
                            <li><a class="dropdown-item py-2 text-danger" href="javascript:void(0)" onclick="PropTrustAuth.logout()"><i class="bi bi-box-arrow-right me-2"></i>Sign Out</a></li>
                        </ul>
                    </div>
                </div>
            `;

            // Load notifications on dropdown open
            const notifBtn = document.getElementById('notifDropdownBtn');
            if (notifBtn) {
                notifBtn.addEventListener('show.bs.dropdown', () => this.loadNotificationsList());
            }
        } else {
            authContainer.innerHTML = `
                <div class="d-flex align-items-center gap-2">
                    <a href="login.html" class="btn btn-pt-outline py-2 px-3">Sign In</a>
                    <a href="register.html" class="btn btn-pt-primary py-2 px-3">List Property / Register</a>
                </div>
            `;
        }
    },

    protectDashboardRoutes() {
        const path = window.location.pathname;
        const role = PropTrustAPI.getUserRole();

        if (path.includes('dashboard-admin.html')) {
            if (!PropTrustAPI.isAuthenticated() || role !== 'ADMIN') {
                window.location.href = 'login.html?redirect=dashboard-admin.html&msg=Admin+access+required';
            }
        } else if (path.includes('dashboard-owner.html')) {
            if (!PropTrustAPI.isAuthenticated() || (role !== 'OWNER' && role !== 'ADMIN')) {
                window.location.href = 'login.html?redirect=dashboard-owner.html&msg=Owner+account+required';
            }
        } else if (path.includes('dashboard-user.html')) {
            if (!PropTrustAPI.isAuthenticated()) {
                window.location.href = 'login.html?redirect=dashboard-user.html&msg=Login+required';
            }
        }
    },

    async loadUnreadNotificationCount() {
        if (!PropTrustAPI.isAuthenticated()) return;
        try {
            const data = await PropTrustAPI.getUnreadNotificationCount();
            const badge = document.getElementById('notifBadge');
            if (badge) {
                if (data && data.unreadCount > 0) {
                    badge.textContent = data.unreadCount > 9 ? '9+' : data.unreadCount;
                    badge.classList.remove('d-none');
                } else {
                    badge.classList.add('d-none');
                }
            }
        } catch (e) {
            // Silently ignore if not authorized
        }
    },

    async loadNotificationsList() {
        const container = document.getElementById('notifListContainer');
        if (!container) return;
        try {
            const notifs = await PropTrustAPI.getNotifications();
            if (!notifs || notifs.length === 0) {
                container.innerHTML = `<div class="text-center py-4 text-muted small"><i class="bi bi-bell-slash fs-4 d-block mb-1"></i>No notifications yet</div>`;
                return;
            }

            container.innerHTML = notifs.map(n => `
                <div class="p-2 mb-1 rounded border-bottom ${n.read ? 'bg-white' : 'bg-light'}">
                    <div class="d-flex justify-content-between align-items-center mb-1">
                        <span class="badge ${n.type === 'VERIFICATION' ? 'bg-success' : (n.type === 'EXPIRY' ? 'bg-warning text-dark' : 'bg-primary')}" style="font-size: 0.65rem;">
                            ${n.type}
                        </span>
                        <span class="text-muted" style="font-size: 0.72rem;">${PropTrustAPI.formatDate(n.createdAt)}</span>
                    </div>
                    <div class="fw-semibold small text-dark">${n.title}</div>
                    <div class="text-muted text-break" style="font-size: 0.78rem;">${n.message}</div>
                </div>
            `).join('');
        } catch (e) {
            container.innerHTML = `<div class="text-center py-3 text-danger small">Failed to load notifications</div>`;
        }
    },

    async markAllRead() {
        try {
            await PropTrustAPI.markAllNotificationsRead();
            const badge = document.getElementById('notifBadge');
            if (badge) badge.classList.add('d-none');
            this.loadNotificationsList();
            PropTrustAPI.showToast('All notifications marked as read', 'success');
        } catch (e) {
            PropTrustAPI.showToast('Failed to update notifications', 'danger');
        }
    },

    logout() {
        PropTrustAPI.clearSession();
        PropTrustAPI.showToast('You have been signed out', 'info');
        setTimeout(() => {
            window.location.href = 'index.html';
        }, 500);
    }
};

document.addEventListener('DOMContentLoaded', () => {
    PropTrustAuth.init();
});

window.PropTrustAuth = PropTrustAuth;
