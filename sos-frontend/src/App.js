import React from "react";
import { Navigate, Route, Routes } from "react-router-dom";
import Login from "./pages/Login";
import PatientDashboard from "./pages/PatientDashboard";
import AmbulanceDashboard from "./pages/AmbulanceDashboard";
import HospitalDashboard from "./pages/HospitalDashboard";
import "./App.css";

function getStoredAuth() {
  try {
    const raw = localStorage.getItem("auth");
    return raw ? JSON.parse(raw) : null;
  } catch (_err) {
    return null;
  }
}

function ProtectedRoute({ children, role }) {
  const auth = getStoredAuth();
  const normalizedRole = String(auth?.role || "").toUpperCase();
  if (!auth?.token || !auth?.role) {
    return <Navigate to="/login" replace />;
  }
  if (role && normalizedRole !== role) {
    return <Navigate to={roleToPath(normalizedRole)} replace />;
  }
  return children;
}

function roleToPath(role) {
  if (role === "PATIENT") return "/patient";
  if (role === "AMBULANCE") return "/ambulance";
  if (role === "HOSPITAL") return "/hospital";
  return "/login";
}

function App() {
  const auth = getStoredAuth();
  const defaultPath = auth?.role ? roleToPath(String(auth.role).toUpperCase()) : "/login";

  return (
    <Routes>
      <Route path="/" element={<Navigate to={defaultPath} replace />} />
      <Route path="/login" element={<Login />} />
      <Route
        path="/patient"
        element={
          <ProtectedRoute role="PATIENT">
            <PatientDashboard />
          </ProtectedRoute>
        }
      />
      <Route
        path="/ambulance"
        element={
          <ProtectedRoute role="AMBULANCE">
            <AmbulanceDashboard />
          </ProtectedRoute>
        }
      />
      <Route
        path="/hospital"
        element={
          <ProtectedRoute role="HOSPITAL">
            <HospitalDashboard />
          </ProtectedRoute>
        }
      />
      <Route path="*" element={<Navigate to={defaultPath} replace />} />
    </Routes>
  );
}

export default App;