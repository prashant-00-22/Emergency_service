(function () {
  async function login(email, password) {
    const data = await CC_API.request('/api/auth/login', {
      method: 'POST',
      body: JSON.stringify({ email, password }),
    });
    CC_API.setSession(data.token, {
      email: data.email,
      name: data.name,
      role: data.role,
    });
    return data;
  }

  function logout() {
    CC_API.clearSession();
    window.location.href = '/login.html';
  }

  function redirectByRole(role) {
    const r = (role || '').toUpperCase();
    if (r === 'PATIENT') window.location.href = '/patient-dashboard.html';
    else if (r === 'HOSPITAL') window.location.href = '/hospital-dashboard.html';
    else if (r === 'AMBULANCE') window.location.href = '/ambulance-dashboard.html';
    else window.location.href = '/login.html';
  }

  window.CC_AUTH = { login, logout, redirectByRole };
})();
