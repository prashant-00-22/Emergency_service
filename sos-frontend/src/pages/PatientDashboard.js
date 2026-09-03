import React, { useState } from "react";
import Navbar from "../components/Navbar";
import Sidebar from "../components/Sidebar";
import SOSButton from "../components/SOSButton";
import { createSosRequest } from "../services/api";
import "./Dashboard.css";

function PatientDashboard() {
  const [location, setLocation] = useState(null);
  const [response, setResponse] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  const getLocation = () => {
    setError("");
    if (!navigator.geolocation) {
      setError("Geolocation is not supported in this browser.");
      return;
    }
    navigator.geolocation.getCurrentPosition(
      (position) => {
        setLocation({
          latitude: Number(position.coords.latitude.toFixed(6)),
          longitude: Number(position.coords.longitude.toFixed(6)),
        });
      },
      () => setError("Unable to access your location. Please allow GPS permission.")
    );
  };

  const handleSendSos = async () => {
    if (!location) {
      setError("Get your location before sending SOS.");
      return;
    }

    setLoading(true);
    setError("");
    setResponse(null);
    try {
      const data = await createSosRequest(location);
      setResponse(data);
    } catch (err) {
      setError(err.message || "SOS request failed");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="dashboard-shell">
      <Sidebar role="PATIENT" />
      <div className="dashboard-main">
        <Navbar title="Patient Dashboard" subtitle="Request emergency care in one click." />
        <section className="dashboard-content">
          <div className="card" id="sos">
            <h2>Current GPS Location</h2>
            <p className="muted">
              {location
                ? `Lat ${location.latitude}, Lon ${location.longitude}`
                : "Location unavailable"}
            </p>
            <button className="primary-btn" onClick={getLocation}>
              Refresh Location
            </button>
          </div>

          <div className="card">
            <h2>Emergency Action</h2>
            <p className="muted">Tap SOS to dispatch an ambulance and assign a hospital.</p>
            <SOSButton onClick={handleSendSos} loading={loading} disabled={!location} />
          </div>

          {response && (
            <div className="card success">
              <h2>Dispatch Confirmed</h2>
              <p>Ambulance ID: {response.ambulanceId ?? "N/A"}</p>
              <p>Hospital ID: {response.hospitalId ?? "N/A"}</p>
              <p>Status: {response.status ?? "PENDING"}</p>
            </div>
          )}

          {error && <div className="error-banner">{error}</div>}
        </section>
      </div>
    </div>
  );
}

export default PatientDashboard;

