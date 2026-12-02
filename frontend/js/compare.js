/**
 * PropTrust - Property Comparison Manager (Floating Tray & State)
 */

const PropTrustCompare = {
    STORAGE_KEY: 'proptrust_compare_list',

    getCompareList() {
        try {
            const data = sessionStorage.getItem(this.STORAGE_KEY);
            return data ? JSON.parse(data) : [];
        } catch (e) {
            return [];
        }
    },

    saveCompareList(list) {
        sessionStorage.setItem(this.STORAGE_KEY, JSON.stringify(list));
        this.renderFloatingTray();
        this.updateButtons();
    },

    toggleProperty(property) {
        let list = this.getCompareList();
        const existingIdx = list.findIndex(p => p.id === property.id);

        if (existingIdx >= 0) {
            list.splice(existingIdx, 1);
            PropTrustAPI.showToast(`Removed "${property.title}" from comparison`, 'info');
        } else {
            if (list.length >= 4) {
                PropTrustAPI.showToast('You can compare a maximum of 4 properties at once', 'warning');
                return;
            }
            list.push({
                id: property.id,
                title: property.title,
                price: property.price,
                imageUrl: property.primaryImageUrl || 'https://images.unsplash.com/photo-1600596542815-ffad4c1539a9?auto=format&fit=crop&w=400&q=80',
                bhk: property.bhk,
                city: property.city,
                category: property.category
            });
            PropTrustAPI.showToast(`Added "${property.title}" to comparison`, 'success');
        }

        this.saveCompareList(list);
    },

    removeProperty(id) {
        let list = this.getCompareList().filter(p => p.id !== id);
        this.saveCompareList(list);
    },

    clearAll() {
        this.saveCompareList([]);
    },

    renderFloatingTray() {
        let tray = document.getElementById('compareFloatingTray');
        const list = this.getCompareList();

        if (list.length === 0) {
            if (tray) tray.classList.remove('show');
            return;
        }

        if (!tray) {
            tray = document.createElement('div');
            tray.id = 'compareFloatingTray';
            tray.className = 'compare-drawer shadow-lg';
            document.body.appendChild(tray);
        }

        const idsParam = list.map(p => p.id).join(',');

        tray.innerHTML = `
            <div class="container">
                <div class="d-flex align-items-center justify-content-between flex-wrap gap-2">
                    <div class="d-flex align-items-center gap-3">
                        <div class="fw-bold text-dark d-none d-md-block">
                            <i class="bi bi-arrow-left-right text-primary me-1"></i> Compare Properties (${list.length}/4)
                        </div>
                        <div class="d-flex align-items-center gap-2">
                            ${list.map(p => `
                                <div class="position-relative">
                                    <div class="compare-thumb-box" title="${p.title}">
                                        <img src="${p.imageUrl}" alt="${p.title}">
                                    </div>
                                    <button onclick="PropTrustCompare.removeProperty(${p.id})" class="btn btn-dark btn-sm rounded-circle position-absolute top-0 start-100 translate-middle p-0 d-flex align-items-center justify-content-center" style="width: 18px; height: 18px; font-size: 10px;">
                                        &times;
                                    </button>
                                </div>
                            `).join('')}
                        </div>
                    </div>
                    <div class="d-flex align-items-center gap-2">
                        <button class="btn btn-sm btn-link text-muted" onclick="PropTrustCompare.clearAll()">Clear All</button>
                        <a href="compare.html?ids=${idsParam}" class="btn btn-sm btn-pt-primary px-3 ${list.length < 2 ? 'disabled' : ''}">
                            Compare Now (${list.length}) <i class="bi bi-arrow-right ms-1"></i>
                        </a>
                    </div>
                </div>
            </div>
        `;

        tray.classList.add('show');
    },

    updateButtons() {
        const list = this.getCompareList();
        const set = new Set(list.map(p => p.id));
        document.querySelectorAll('[data-compare-id]').forEach(btn => {
            const id = Number(btn.getAttribute('data-compare-id'));
            if (set.has(id)) {
                btn.classList.add('active');
                btn.innerHTML = '<i class="bi bi-check2-circle me-1"></i>Added';
            } else {
                btn.classList.remove('active');
                btn.innerHTML = '<i class="bi bi-arrow-left-right me-1"></i>Compare';
            }
        });
    }
};

document.addEventListener('DOMContentLoaded', () => {
    PropTrustCompare.renderFloatingTray();
    PropTrustCompare.updateButtons();
});

window.PropTrustCompare = PropTrustCompare;
