// Auth Manager
let currentUser = null;

export function getCurrentUser() {
  if (currentUser) return currentUser;
  try {
    const token = localStorage.getItem('token');
    const role = localStorage.getItem('role');
    const email = localStorage.getItem('email');
    if (token && role) {
      currentUser = { token, role, email };
      return currentUser;
    }
  } catch (e) {
    console.error('Auth parse error:', e);
  }
  return null;
}

export function loginUser(data) {
  localStorage.setItem('token', data.token);
  localStorage.setItem('role', data.role);
  localStorage.setItem('email', data.email || '');
  currentUser = { token: data.token, role: data.role, email: data.email || '' };
}

export function logout() {
  localStorage.removeItem('token');
  localStorage.removeItem('role');
  localStorage.removeItem('email');
  currentUser = null;
  window.location.href = 'pages/login.html';
}

export function isLoggedIn() {
  return !!getCurrentUser();
}

export function isAdmin() {
  return getCurrentUser()?.role === 'ADMIN';
}

export function getRolePath(role) {
  const paths = {
    'PATIENT': 'dashboard.html',
    'HOSPITAL': 'dashboard.html#hospital',
    'AMBULANCE': 'dashboard.html#ambulance',
    'ADMIN': '../admin/index.html'
  };
  return paths[role] || 'pages/login.html';
}

// Global init function
window.initApp = async function() {
  const spinner = document.querySelector('.loading-spinner');
  if (spinner) spinner.style.display = 'none';
  
  const user = getCurrentUser();
  if (!user) {
    window.location.href = './pages/login.html';
    return;
  }
  
  // Load navbar
  if (document.querySelector('#navbar')) {
    await loadComponent('./components/navbar.html', '#navbar');
  }
  
  // Load dashboard if present
  if (typeof loadDashboard === 'function') {
    loadDashboard(user.role);
  }
};

// Backward compat
window.initAuth = window.initApp;


