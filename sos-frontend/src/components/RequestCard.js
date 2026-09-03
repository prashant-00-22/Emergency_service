import React from "react";
import "./RequestCard.css";

function RequestCard({ request, actionLabel, onAction, disabled }) {
  return (
    <article className="request-card">
      <div className="request-card-grid">
        <div>
          <span className="label">Request ID</span>
          <strong>#{request.id ?? "N/A"}</strong>
        </div>
        <div>
          <span className="label">Status</span>
          <strong>{request.status ?? "PENDING"}</strong>
        </div>
        <div>
          <span className="label">Latitude</span>
          <strong>{request.latitude ?? "-"}</strong>
        </div>
        <div>
          <span className="label">Longitude</span>
          <strong>{request.longitude ?? "-"}</strong>
        </div>
      </div>
      {actionLabel && (
        <button onClick={onAction} disabled={disabled} className="request-action">
          {actionLabel}
        </button>
      )}
    </article>
  );
}

export default RequestCard;

