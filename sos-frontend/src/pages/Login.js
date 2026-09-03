import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { login } from "../services/api";
import "./Login.css";

function roleToPath(role) {
  if (role === "PATIENT") return "/patient";
  if (role === "AMBULANCE") return "/ambulance";
  if (role === "HOSPITAL") return "/hospital";
  return "/login";
}

function Login() {
  const navigate = useNavigate();
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  const handleSubmit = async (event) => {
    event.preventDefault();
    setError("");
    setLoading(true);

    try {
      const data = await login({ email, password });
      const auth = {
        token: data.token,
        role: String(data.role || "").toUpperCase(),
        email: data.email || email,
      };
      localStorage.setItem("auth", JSON.stringify(auth));
      navigate(roleToPath(auth.role), { replace: true });
    } catch (err) {
      setError(err.message || "Unable to sign in");
    } finally {
      setLoading(false);
    }
  };

  return (
    <main className="login-page">
      <section className="login-panel">
        <h1>Emergency SOS Platform</h1>
        <p>Sign in to access your response dashboard.</p>
        <form onSubmit={handleSubmit} className="login-form">
          <label htmlFor="email">Email</label>
          <input
            id="email"
            type="email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
            autoComplete="username"
          />

          <label htmlFor="password">Password</label>
          <input
            id="password"
            type="password"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            required
            autoComplete="current-password"
          />

          <button type="submit" disabled={loading}>
            {loading ? "Signing in..." : "Login"}
          </button>
          {error && <div className="login-error">{error}</div>}
        </form>
      </section>
    </main>
  );
}

export default Login;

