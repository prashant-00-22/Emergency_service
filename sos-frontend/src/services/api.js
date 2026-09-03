import axios from "axios";

const api = axios.create({
  baseURL: "http://localhost:8081",
  timeout: 15000,
});

function getAuth() {
  try {
    const raw = localStorage.getItem("auth");
    return raw ? JSON.parse(raw) : null;
  } catch (_err) {
    return null;
  }
}

api.interceptors.request.use((config) => {
  const auth = getAuth();
  if (auth?.token) {
    config.headers.Authorization = `Bearer ${auth.token}`;
  }
  return config;
});

function normalizeError(error, fallback) {
  if (error?.response?.data?.message) return error.response.data.message;
  if (error?.response?.data?.error) return error.response.data.error;
  if (typeof error?.response?.data === "string") return error.response.data;
  return fallback;
}

export async function login(payload) {
  try {
    const response = await api.post("/api/auth/login", payload);
    return response.data;
  } catch (error) {
    throw new Error(normalizeError(error, "Login failed"));
  }
}

export async function createSosRequest(payload) {
  try {
    const response = await api.post("/api/sos/request", payload);
    return response.data;
  } catch (error) {
    throw new Error(normalizeError(error, "Unable to send SOS request"));
  }
}

export async function fetchAmbulanceRequests() {
  try {
    const response = await api.get("/api/ambulance/requests");
    const body = response.data;
    if (Array.isArray(body)) return body;
    if (Array.isArray(body?.requests)) return body.requests;
    return [];
  } catch (error) {
    throw new Error(normalizeError(error, "Unable to fetch ambulance requests"));
  }
}

export async function acceptSosRequest(id) {
  try {
    const response = await api.post(`/api/ambulance/accept/${id}`);
    return response.data;
  } catch (error) {
    throw new Error(normalizeError(error, "Unable to accept request"));
  }
}

export async function updateHospitalBeds(payload) {
  try {
    const response = await api.post("/api/hospital/updateBeds", payload);
    return response.data;
  } catch (error) {
    throw new Error(normalizeError(error, "Unable to update bed availability"));
  }
}

