import React, { useEffect, useState } from "react";
import Navbar from "../components/Navbar";
import Sidebar from "../components/Sidebar";
import RequestCard from "../components/RequestCard";
import { acceptSosRequest, fetchAmbulanceRequests } from "../services/api";
import "./Dashboard.css";

function AmbulanceDashboard() {
  const [requests, setRequests] = useState([]);
  const [loading, setLoading] = useState(true);
  const [actionLoadingId, setActionLoadingId] = useState(null);
  const [error, setError] = useState("");

  const loadRequests = async () => {
    setLoading(true);
    setError("");
    try {
      const data = await fetchAmbulanceRequests();
      setRequests(data);
    } catch (err) {
      setError(err.message || "Unable to load requests");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadRequests();
  }, []);

  const handleAccept = async (id) => {
    setActionLoadingId(id);
    setError("");
    try {
      await acceptSosRequest(id);
      await loadRequests();
    } catch (err) {
      setError(err.message || "Failed to accept SOS");
    } finally {
      setActionLoadingId(null);
    }
  };

  return (
    <div className="dashboard-shell">
      <Sidebar role="AMBULANCE" />
      <div className="dashboard-main">
        <Navbar title="Ambulance Dashboard" subtitle="Review and accept incoming SOS dispatches." />
        <section className="dashboard-content" id="requests">
          <div className="card">
            <h2>Incoming SOS Requests</h2>
            <button className="primary-btn" onClick={loadRequests} disabled={loading}>
              {loading ? "Refreshing..." : "Refresh Requests"}
            </button>
          </div>

          {error && <div className="error-banner">{error}</div>}

          {!loading && requests.length === 0 && (
            <div className="card">
              <p className="muted">No pending requests right now.</p>
            </div>
          )}

          {requests.map((request) => (
            <RequestCard
              key={request.id}
              request={request}
              actionLabel={actionLoadingId === request.id ? "Accepting..." : "Accept Request"}
              onAction={() => handleAccept(request.id)}
              disabled={actionLoadingId === request.id}
            />
          ))}
        </section>
      </div>
    </div>
  );
}

export default AmbulanceDashboard;

