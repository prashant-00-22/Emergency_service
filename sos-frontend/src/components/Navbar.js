import React from "react";
import "./Navbar.css";

function Navbar({ title, subtitle }) {
  return (
    <header className="top-nav">
      <div>
        <h1>{title}</h1>
        <p>{subtitle}</p>
      </div>
      <div className="top-nav-badge">Emergency Response System</div>
    </header>
  );
}

export default Navbar;

