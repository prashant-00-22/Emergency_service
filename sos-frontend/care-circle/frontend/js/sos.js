// SOS Logic
let userLocation = null;

async function initSOS() {
  document.getElementById('sosBtn').addEventListener('click', sendSOS);
  getLocation();
}

async function getLocation() {
  return new Promise((resolve, reject) => {
    if (navigator.geolocation) {
      navigator.geolocation.getCurrentPosition(
        pos => {
          userLocation = { lat: pos.coords.latitude, lng: pos.coords.longitude };
          document.getElementById('location').textContent = `${userLocation.lat.toFixed(4)}, ${userLocation.lng.toFixed(4)}`;
          resolve(userLocation);
        },
        err => {
          document.getElementById('location').textContent = 'Location access denied';
          reject(err);
        }
      );
    } else {
      reject('Geolocation not supported');
    }
  });
}

async function sendSOS() {
  const btn = document.getElementById('sosBtn');
  const status = document.getElementById('status');
  const statusText = document.getElementById('statusText');
  
  btn.disabled = true;
  status.classList.remove('d-none');
  
  try {
    if (!userLocation) userLocation = await getLocation();
    
    statusText.textContent = 'Sending SOS to nearest ambulance...';
    const sosData = await api.createSos(userLocation);
    
    statusText.innerHTML = `<i class="fas fa-check-circle text-success me-2"></i>SOS sent successfully! Ambulance ETA: ${sosData.eta || '5-10 min'}<br>Tracking ID: <strong>${sosData.id}</strong>`;
    
    setTimeout(() => {
      window.location.href = `tracking.html?id=${sosData.id}`;
    }, 3000);
    
  } catch (err) {
    statusText.textContent = `Error: ${err.message}`;
    btn.disabled = false;
  }
}

window.sendSOS = sendSOS;
document.addEventListener('DOMContentLoaded', initSOS);

