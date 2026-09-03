import React from "react";
import { NavLink, useNavigate } from "react-router-dom";
import "./Sidebar.css";

function Sidebar({ role }) {
  const navigate = useNavigate();

  const rootRoute =
    role === "PATIENT" ? "/patient" : role === "AMBULANCE" ? "/ambulance" : "/hospital";

  const items = [
    { label: "Dashboard", to: rootRoute },
    { label: "SOS", to: role === "PATIENT" ? "/patient#sos" : rootRoute },
    { label: "Requests", to: role === "AMBULANCE" ? "/ambulance#requests" : role === "HOSPITAL" ? "/hospital#requests" : "/patient#history" },
  ];

  const handleLogout = () => {
    localStorage.removeItem("auth");
    navigate("/login", { replace: true });
  };

  return (
    <aside className="sidebar">
      <div className="sidebar-brand">SOS Control</div>
      <nav className="sidebar-links">
        {items.map((item) => (
          <NavLink key={item.label} to={item.to} className={({ isActive }) => `sidebar-link ${isActive ? "active" : ""}`}>
            {item.label}
          </NavLink>
        ))}
      </nav>
      <button className="sidebar-logout" onClick={handleLogout}>
        Logout
      </button>
    </aside>
  );
}

export default Sidebar;

