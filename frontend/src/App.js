import React, { useState, useEffect } from 'react';
import './App.css';

function App() {
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [isLoggedIn, setIsLoggedIn] = useState(false);
  const [token, setToken] = useState('');
  const [sosResponse, setSosResponse] = useState(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    try {
      const savedToken = localStorage.getItem('jwtToken');
      if (savedToken) {
        setToken(savedToken);
        setIsLoggedIn(true);
      }
    } catch (err) {
      console.error('localStorage error:', err);
    }
  }, []);

  const handleLogin = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError('');

    try {
      const response = await fetch('http://localhost:8081/api/auth/login', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
        },
        body: JSON.stringify({ email, password }),
      });

      const data = await response.json();

      if (response.ok) {
        localStorage.setItem('jwtToken', data.token);
        setToken(data.token);
        setIsLoggedIn(true);
        setError('');
      } else {
        setError(data.message || 'Login failed');
      }
    } catch (err) {
      setError('Network error. Please check backend server.');
    } finally {
      setLoading(false);
    }
  };

  const handleSos = async () => {
    if (!token) {
      setError('Please login first');
      return;
    }

    setLoading(true);
    setError('');
    setSosResponse(null);

    try {
      const response = await fetch('http://localhost:8081/api/sos/request', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json',
          'Authorization': `Bearer ${token}`,
        },
        body: JSON.stringify({
          latitude: 28.98,
          longitude: 77.70
        }),
      });

      if (response.ok) {
        const data = await response.json();
        setSosResponse(data);
      } else {
        const errorData = await response.json();
        setError(errorData.error || 'SOS request failed');
      }
    } catch (err) {
      setError('Network error. Please check backend server.');
    } finally {
      setLoading(false);
    }
  };

  const handleLogout = () => {
    localStorage.removeItem('jwtToken');
    setToken('');
    setIsLoggedIn(false);
    setSosResponse(null);
    setError('');
  };

  return (
    <div className="App">
      <header className="App-header">
        <h1>🚨 Emergency SOS System</h1>
        
        {!isLoggedIn ? (
          <form onSubmit={handleLogin} className="login-form">
            <div>
              <label>Email:</label>
              <input
                type="email"
                value={email}
                onChange={(e) => setEmail(e.target.value)}
                required
              />
            </div>
            <div>
              <label>Password:</label>
              <input
                type="password"
                value={password}
                onChange={(e) => setPassword(e.target.value)}
                required
              />
            </div>
            <button type="submit" disabled={loading}>
              {loading ? 'Logging in...' : 'Login'}
            </button>
            {error && <p className="error">{error}</p>}
          </form>
        ) : (
          <div className="dashboard">
            <p>✅ Logged in successfully</p>
            <button onClick={handleLogout} className="logout-btn">Logout</button>
            
            <div className="sos-section">
              <h2>Send SOS Request</h2>
              <p>Location: <strong>Lat: 28.98, Lon: 77.70</strong></p>
              <button onClick={handleSos} disabled={loading} className="sos-btn">
                {loading ? 'Sending SOS...' : '🚨 SEND SOS'}
              </button>
            </div>

            {sosResponse && (
              <div className="response">
                <h3>✅ SOS Request Successful</h3>
                <p><strong>Ambulance ID:</strong> {sosResponse.ambulanceId}</p>
                <p><strong>Hospital ID:</strong> {sosResponse.hospitalId}</p>
                <p><strong>Status:</strong> {sosResponse.status}</p>
                <p><strong>ID:</strong> {sosResponse.id}</p>
              </div>
            )}

            {error && <p className="error">{error}</p>}
          </div>
        )}
      </header>
    </div>
  );
}

export default App;
