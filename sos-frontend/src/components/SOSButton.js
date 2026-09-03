import React from "react";
import "./SOSButton.css";

function SOSButton({ onClick, disabled, loading }) {
  return (
    <button className="sos-button" onClick={onClick} disabled={disabled || loading}>
      {loading ? "Dispatching Emergency..." : "SEND EMERGENCY SOS"}
    </button>
  );
}

export default SOSButton;

