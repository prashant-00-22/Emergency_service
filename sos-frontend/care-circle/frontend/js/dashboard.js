// Dashboard Logic
async function loadDashboard(role) {
  try {
    const data = await api.getDashboardData();
    updateStats(data);
    loadRecentActivity(data.recent || []);
  } catch (err) {
    console.error('Dashboard load error:', err);
    showAlert('Failed to load dashboard data', 'danger');
  }
}

function updateStats(data) {
  document.getElementById('nearbyHospitals').textContent = data.hospitals || 0;
  document.getElementById('availableAmbulances').textContent = data.ambulances || 0;
  document.getElementById('bloodRequests').textContent = data.blood || 0;
  document.getElementById('avgResponse').textContent = data.avgResponse || 'N/A';
}

async function loadRecentActivity(items) {
  const container = document.getElementById('recentActivity');
  container.innerHTML = items.map(item => `
    <div class="d-flex align-items-center py-3 border-bottom">
      <i class="fas fa-${getIcon(item.type)} text-primary me-3 fs-4"></i>
      <div>
        <h6 class="mb-1">${item.title}</h6>
        <small class="text-muted">${item.time}</small>
      </div>
    </div>
  `).join('');
}

function getIcon(type) {
  const icons = { sos: 'exclamation-triangle', ambulance: 'truck-medical', hospital: 'hospital', blood: 'tint' };
  return icons[type] || 'circle';
}

function showAlert(message, type = 'info') {
  // Create toast
  const toast = document.createElement('div');
  toast.className = `alert alert-${type} alert-dismissible fade show position-fixed`;
  toast.style.cssText = 'top: 20px; right: 20px; z-index: 9999; min-width: 300px;';
  toast.innerHTML = `\n    ${message}\n    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>\n  `;
  document.body.appendChild(toast);
  setTimeout(() => toast.remove(), 5000);
}

// Navbar load
async function loadComponent(url, selector) {
  try {
    const response = await fetch(url);
    const html = await response.text();
    document.querySelector(selector).innerHTML = html;
  } catch (err) {
    console.error('Component load error:', err);
  }
}

window.loadComponent = loadComponent;


window.loadDashboard = loadDashboard;
window.logout = logout;

document.addEventListener('DOMContentLoaded', () => {
  const user = getCurrentUser();
  if (user) {
  window.loadComponent('./components/navbar.html', '#navbar');
    loadDashboard(user.role);
  } else {
    window.location.href = 'login.html';
  }
});

