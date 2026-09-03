// API Client
const BASE_URL = 'http://localhost:8080/api';

const api = {
  async request(url, options = {}) {
    const token = localStorage.getItem('token');
    const headers = {
      'Content-Type': 'application/json',
      ...options.headers,
    };
    if (token) {
      headers['Authorization'] = `Bearer ${token}`;
    }

    const response = await fetch(`${BASE_URL}${url}`, {
      ...options,
      headers,
    });

    if (!response.ok) {
      throw new Error(await response.text());
    }

    return response.json();
  },

  login(email, password) {
    return this.request('/auth/login', {
      method: 'POST',
      body: JSON.stringify({ email, password }),
    });
  },

  registerPatient(data) {
    return this.request('/auth/register/patient', {
      method: 'POST',
      body: JSON.stringify(data),
    });
  },

  registerHospital(data) {
    return this.request('/auth/register/hospital', {
      method: 'POST',
      body: JSON.stringify(data),
    });
  },

  registerAmbulance(data) {
    return this.request('/auth/register/ambulance', {
      method: 'POST',
      body: JSON.stringify(data),
    });
  },

  createSos(location) {
    return this.request('/sos/request', {
      method: 'POST',
      body: JSON.stringify({ location }),
    });
  },

  async getDashboardData() {
    try {
      return await this.request('/dashboard');
    } catch (err) {
      console.warn('Backend unavailable, using mock data:', err);
      return {
        hospitals: 12,
        ambulances: 8,
        blood: 5,
        avgResponse: '4.2 min',
        recent: [
          {type: 'sos', title: 'SOS from Sector 5', time: '2 min ago'},
          {type: 'ambulance', title: 'Ambulance dispatched', time: '5 min ago'},
          {type: 'hospital', title: 'Patient admitted', time: '10 min ago'}
        ]
      };
    }
  },

  getHospitals() {
    return this.request('/hospitals');
  },

  getAmbulances() {
    return this.request('/ambulances');
  },

  getBloodRequests() {
    return this.request('/blood/requests');
  },

  // Admin
  getAdminHospitals() {
    return this.request('/admin/hospitals');
  },
  // add more...
};

export default api;

