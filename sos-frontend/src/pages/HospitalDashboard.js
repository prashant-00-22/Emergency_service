import React, { useState } from "react";
import Navbar from "../components/Navbar";
import Sidebar from "../components/Sidebar";
import { updateHospitalBeds } from "../services/api";
import "./Dashboard.css";

function HospitalDashboard() {
  const [beds, setBeds] = useState("");
  const [incomingPatients, setIncomingPatients] = useState([]);
  const [successMessage, setSuccessMessage] = useState("");
  const [error, setError] = useState("");
  const [saving, setSaving] = useState(false);

  const handleSubmit = async (event) => {
    event.preventDefault();
    setSuccessMessage("");
    setError("");
    setSaving(true);

    try {
      const payload = { availableBeds: Number(beds) };
      const response = await updateHospitalBeds(payload);
      setSuccessMessage("Bed capacity updated successfully.");
      if (Array.isArray(response?.incomingPatients)) {
        setIncomingPatients(response.incomingPatients);
      }
    } catch (err) {
      setError(err.message || "Failed to update bed capacity.");
    } finally {
      setSaving(false);
    }
  };

  return (
    <div className="dashboard-shell">
      <Sidebar role="HOSPITAL" />
      <div className="dashboard-main">
        <Navbar title="Hospital Dashboard" subtitle="Manage bed capacity and incoming emergency intake." />
        <section className="dashboard-content">
          <div className="card">
            <h2>Update Bed Availability</h2>
            <form className="inline-form" onSubmit={handleSubmit}>
              <input
                type="number"
                min="0"
                value={beds}
                onChange={(e) => setBeds(e.target.value)}
                placeholder="Enter available beds"
                required
              />
              <button type="submit" className="primary-btn" disabled={saving}>
                {saving ? "Saving..." : "Update Beds"}
              </button>
            </form>
            {successMessage && <div className="success-banner">{successMessage}</div>}
            {error && <div className="error-banner">{error}</div>}
          </div>

          <div className="card" id="requests">
            <h2>Incoming Patients</h2>
            {incomingPatients.length === 0 ? (
              <p className="muted">No incoming patient feed from API yet.</p>
            ) : (
              <ul className="simple-list">
                {incomingPatients.map((patient, index) => (
                  <li key={`${patient.id || "p"}-${index}`}>
                    Patient #{patient.id ?? "N/A"} - Status: {patient.status ?? "INCOMING"}
                  </li>
                ))}
              </ul>
            )}
          </div>
        </section>
      </div>
    </div>
  );
}

export default HospitalDashboard;

