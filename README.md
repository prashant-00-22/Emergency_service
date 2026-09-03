# 🚑 CareCircle — AI-Powered Emergency Response & Smart Healthcare Coordination Platform

CareCircle is an AI-powered healthcare emergency response platform designed to connect **patients, ambulances, and hospitals** through real-time communication, GPS tracking, intelligent resource allocation, and machine learning.

The platform aims to reduce emergency response time by intelligently selecting suitable ambulances and hospitals based on **emergency severity, distance, traffic, ambulance capabilities, hospital capacity, and ICU availability**.

---

## 🌟 Project Vision

> **Connecting Patients, Ambulances & Hospitals for Faster Emergency Response**

Traditional emergency systems often depend on finding the nearest ambulance or hospital. CareCircle goes beyond simple distance-based selection by combining:

- 🧠 Artificial Intelligence
- 📍 GPS & Location Tracking
- 🚑 Ambulance Management
- 🏥 Hospital Capacity Management
- ⚡ Real-Time Communication
- 📊 Predictive Analytics

---

# 🎯 Problem Statement

During medical emergencies, delays can occur because of:

- Traffic congestion
- Limited ambulance availability
- Lack of real-time ambulance tracking
- Unavailability of ICU or emergency beds
- Poor coordination between ambulance services and hospitals
- Selecting hospitals only based on geographical distance

CareCircle addresses these problems by creating a centralized intelligent emergency coordination platform.

---

# 💡 Proposed Solution

CareCircle creates an intelligent workflow:

```text
Patient
   ↓
Emergency SOS
   ↓
GPS Location Detection
   ↓
AI Emergency Severity Prediction
   ↓
Smart Ambulance Selection
   ↓
Live GPS Tracking
   ↓
AI-Based Hospital Recommendation
   ↓
Hospital Alert & Preparation
   ↓
Patient Transportation
   ↓
Emergency Completed
🚀 Key Features
👤 Patient Features
🚨 Emergency SOS
📍 Automatic GPS location detection
🚑 Ambulance booking
🗺️ Live ambulance tracking
🏥 Nearby hospital discovery
🧠 AI-based hospital recommendation
🩸 Blood donor and blood center search
👨‍⚕️ Doctor appointment scheduling
📋 Emergency history
📱 Emergency notifications
🏥 Hospital Features
Hospital registration
Hospital profile management
Real-time bed availability
ICU availability management
Emergency service configuration
Ambulance request management
Accept/reject emergency requests
Emergency dashboard
Hospital capacity monitoring
Emergency statistics
🚑 Ambulance Driver Features
Ambulance registration
Driver registration
Vehicle information
Equipment and capability management
Emergency request management
Accept/reject requests
Real-time GPS location sharing
Route navigation
Patient information
Emergency status updates
🧠 AI/ML Features

CareCircle integrates a dedicated AI/ML service using Python, FastAPI and TensorFlow.

1. Emergency Severity Prediction

The system analyzes patient information such as:

Age
Symptoms
Heart Rate
Blood Pressure
Medical History

The TensorFlow model predicts:

LOW
MEDIUM
HIGH
CRITICAL

This helps prioritize emergency requests.

2. Ambulance ETA Prediction

The system can predict ambulance arrival time using:

Distance
Traffic
Time
Day
Historical Response Time

Output:

Estimated Arrival Time
3. AI-Based Hospital Recommendation

The system evaluates:

Patient Severity
Hospital Distance
ICU Availability
Bed Availability
Emergency Facilities
Traffic

and recommends the most suitable hospital.

4. Predictive Emergency Demand

Future versions can use historical emergency data to predict:

Emergency demand
High-risk areas
Peak emergency hours
Ambulance demand
Hospital resource requirements
📍 GPS & Real-Time Tracking

CareCircle uses GPS and mapping services to provide real-time ambulance tracking.

Ambulance GPS
      ↓
Spring Boot Backend
      ↓
WebSocket
      ↓
Patient Dashboard
Hospital Dashboard
Admin Dashboard

The system can display:

Ambulance location
Patient location
Hospital location
Route
Distance
ETA
Ambulance status
⚡ Real-Time Communication

WebSocket technology is used for real-time updates.

Example:

Ambulance Driver
       ↓
GPS Location Update
       ↓
Spring Boot
       ↓
WebSocket
       ↓
Patient + Hospital + Admin

This allows users to see ambulance movement without repeatedly refreshing the page.

🏗️ System Architecture
                         CARECIRCLE
                              │
                              ▼
              ┌───────────────────────────┐
              │      React Frontend       │
              │  React + TypeScript + MUI │
              └─────────────┬─────────────┘
                            │
                     REST API / WebSocket
                            │
                            ▼
              ┌───────────────────────────┐
              │     Spring Boot Backend  │
              │                           │
              │ Authentication            │
              │ Patient Management        │
              │ Hospital Management       │
              │ Ambulance Management      │
              │ Emergency Management      │
              │ GPS / Tracking            │
              │ Notifications             │
              │ Analytics                 │
              └──────────┬─────────┬──────┘
                         │         │
                         ▼         ▼
                   ┌─────────┐ ┌─────────┐
                   │  MySQL  │ │  Redis  │
                   │Database │ │  Cache  │
                   └─────────┘ └─────────┘
                         │
                         ▼
                ┌──────────────────┐
                │   AI Service     │
                │ Python + FastAPI │
                │    TensorFlow    │
                └────────┬─────────┘
                         │
                         ▼
              ┌────────────────────────┐
              │      AI Models         │
              │                        │
              │ Severity Prediction    │
              │ ETA Prediction         │
              │ Hospital Recommendation│
              │ Demand Prediction      │
              └────────────────────────┘

External Services:
Google Maps / GPS
SMS / Email Services
AWS Cloud
🔄 Emergency Workflow
1. Patient presses SOS
          ↓
2. GPS coordinates are captured
          ↓
3. Emergency request is created
          ↓
4. AI predicts emergency severity
          ↓
5. Available ambulances are searched
          ↓
6. Suitable ambulance is selected
          ↓
7. Driver receives emergency request
          ↓
8. Driver accepts the request
          ↓
9. Live GPS tracking starts
          ↓
10. Hospital capacity is evaluated
          ↓
11. Suitable hospital is recommended
          ↓
12. Hospital receives emergency notification
          ↓
13. Ambulance reaches patient
          ↓
14. Patient is transported
          ↓
15. Hospital receives patient
          ↓
16. Emergency is marked COMPLETED
🧩 Backend Architecture

CareCircle uses a Modular Monolith architecture with Spring Boot.

backend/
│
├── src/main/java/com/carecircle/
│
├── auth/
│   ├── api/
│   ├── application/
│   ├── domain/
│   └── infrastructure/
│
├── patient/
│   ├── api/
│   ├── application/
│   ├── domain/
│   └── infrastructure/
│
├── hospital/
│   ├── api/
│   ├── application/
│   ├── domain/
│   └── infrastructure/
│
├── ambulance/
│   ├── api/
│   ├── application/
│   ├── domain/
│   └── infrastructure/
│
├── emergency/
│   ├── api/
│   ├── application/
│   ├── domain/
│   └── infrastructure/
│
├── tracking/
├── notification/
├── analytics/
│
├── domain/
│   ├── entity/
│   ├── dto/
│   ├── enums/
│   └── base/
│
├── config/
└── common/
🗄️ Database Architecture

The main entities include:

User
Role
Patient
Hospital
Ambulance
Emergency
EmergencyHistory
Appointment
BloodDonor
Notification
LocationHistory
Main Relationships
User
 │
 ├── Patient
 ├── Hospital
 └── Ambulance

Patient
 │
 ├── Emergency
 │      ├── Ambulance
 │      └── Hospital
 │
 ├── Appointment
 └── EmergencyHistory

Ambulance
 │
 └── LocationHistory

Hospital
 │
 └── Capacity
🛠️ Technology Stack
Frontend
React
TypeScript
Material UI
React Router
Axios
Backend
Java 21
Spring Boot 3
Spring Web
Spring Data JPA
Hibernate
Spring Security
JWT
WebSocket
Database
MySQL
AI/ML
Python
TensorFlow
FastAPI
NumPy
Pandas
Scikit-learn
Location & Tracking
GPS
Google Maps API
Routing API
WebSocket
Infrastructure
Docker
Docker Compose
AWS
GitHub Actions
🔐 Authentication & Security

CareCircle uses role-based authentication.

User Roles
ADMIN
PATIENT
HOSPITAL
AMBULANCE
Security
JWT Authentication
Spring Security
Password Hashing
Role-Based Authorization
API Validation
Secure REST APIs
📂 Project Structure
carecircle/
│
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── pages/
│   │   ├── services/
│   │   ├── context/
│   │   ├── hooks/
│   │   ├── routes/
│   │   └── types/
│   └── package.json
│
├── backend/
│   ├── src/
│   ├── pom.xml
│   ├── Dockerfile
│   └── README.md
│
├── ai-service/
│   ├── models/
│   ├── training/
│   ├── api/
│   ├── data/
│   ├── requirements.txt
│   └── main.py
│
├── docs/
│   ├── architecture/
│   ├── api/
│   ├── database/
│   └── diagrams/
│
├── docker-compose.yml
└── README.md
⚙️ Getting Started
Prerequisites

Install:

Java 21
Maven
Node.js 18+
npm
MySQL 8+
Python 3.10+
Git
Docker (optional)
📥 Clone Repository
git clone <repository-url>

cd carecircle
▶️ Run Backend
cd backend

mvn clean install

mvn spring-boot:run

Backend will run on:

http://localhost:8080
▶️ Run Frontend
cd frontend

npm install

npm start

Frontend will run on:

http://localhost:3000
🤖 Run AI Service
cd ai-service

python -m venv venv

# Windows
venv\Scripts\activate

# Linux/Mac
source venv/bin/activate

pip install -r requirements.txt

uvicorn main:app --reload

AI service:

http://localhost:8000
🐳 Docker

Run the complete environment using:

docker-compose up --build

Stop containers:

docker-compose down
🔌 Example API Endpoints
Authentication
POST /api/auth/register
POST /api/auth/login
Patient
GET  /api/patients/{id}
PUT  /api/patients/{id}
GET  /api/patients/{id}/emergencies
Hospital
POST /api/hospitals
GET  /api/hospitals
PUT  /api/hospitals/{id}/capacity
Ambulance
POST /api/ambulances
GET  /api/ambulances/available
PUT  /api/ambulances/{id}/status
Emergency
POST /api/emergencies/sos
GET  /api/emergencies/{id}
PUT  /api/emergencies/{id}/status
Tracking
WebSocket: /ws/tracking
AI
POST /api/ai/severity
POST /api/ai/eta
POST /api/ai/hospital-recommendation
🧪 AI Service Architecture
Spring Boot
     │
     │ REST API
     ▼
FastAPI
     │
     ▼
TensorFlow Model
     │
     ▼
Prediction
     │
     ▼
Spring Boot
     │
     ▼
Frontend
📊 Future Scope
📱 Native Android/iOS application
🧠 Advanced deep-learning models
🏥 Hospital IoT integration
❤️ Wearable health monitoring
🗣️ Voice-based SOS
🌐 Multi-city emergency network
☁️ Cloud-native scaling
📈 Advanced predictive analytics
🔐 Advanced healthcare data security
🚁 Drone-based emergency support
🩸 AI-based blood demand prediction
🎯 Expected Impact
Patients
Faster emergency response
Better hospital selection
Real-time ambulance visibility
Improved emergency coordination
Ambulance Services
Intelligent dispatching
Optimized routes
Better fleet utilization
Reduced response time
Hospitals
Advance emergency alerts
Better capacity management
Improved resource planning
Better emergency preparedness
💡 Innovation

Traditional emergency system:

Nearest Ambulance
        ↓
Nearest Hospital

CareCircle:

Emergency Severity
       +
Ambulance Equipment
       +
Distance
       +
Traffic
       +
Hospital Capacity
       +
ICU Availability
       +
Emergency Facilities
       ↓
AI-Assisted Best Decision
🏆 Project Highlights
AI-powered emergency severity prediction
Intelligent ambulance allocation
AI-assisted hospital recommendation
GPS-based ambulance tracking
Real-time WebSocket communication
Hospital capacity management
Role-based authentication
Modular Spring Boot architecture
Separate TensorFlow AI service
Cloud-ready architecture
👨‍💻 Development Roadmap
Phase 1  → Project Setup
Phase 2  → Database & Entities
Phase 3  → Authentication & JWT
Phase 4  → Patient Module
Phase 5  → Hospital Module
Phase 6  → Ambulance Module
Phase 7  → Emergency SOS
Phase 8  → GPS Integration
Phase 9  → WebSocket Tracking
Phase 10 → AI/ML Service
Phase 11 → TensorFlow Models
Phase 12 → AI Hospital Recommendation
Phase 13 → Notifications
Phase 14 → Analytics
Phase 15 → Docker
Phase 16 → AWS Deployment
🤝 Contributing

Contributions are welcome.

Fork the repository
Create a feature branch
git checkout -b feature/new-feature
Commit your changes
git commit -m "Add new feature"
Push the branch
git push origin feature/new-feature
Create a Pull Request
📄 License

This project is developed for educational, research, and innovation purposes.

⚠️ Disclaimer

CareCircle is a technology prototype for emergency coordination and healthcare resource management.

AI predictions and recommendations should not be treated as medical diagnoses or a replacement for qualified medical professionals or official emergency services.

⭐ Support

If you find this project useful, consider giving the repository a ⭐ star.

🚑 CareCircle

AI + GPS + Real-Time Communication + Smart Healthcare Coordination

Faster Response. Smarter Decisions. Better Coordination.
