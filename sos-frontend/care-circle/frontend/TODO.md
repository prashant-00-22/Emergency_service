# Web Page Fix Plan - Emergency Care Circle Frontend

## Steps (Approved Plan Breakdown):

### 1. Fix Core Loading & Init [x]
- Add initApp() function to auth.js ✅
- Mock API data for dashboard ✅
- Init script timeout fix ✅

### 2. Fix Paths & Components [TODO]

### 2. Fix Paths & Components [TODO]
- Update relative paths to absolute './'
- Create missing components/sidebar.html
- Fix navbar links (disable/add placeholders for missing pages)
- Create assets/images/avatar.jpg placeholder

### 3. Stub Missing Files [TODO]
- Create css/dashboard.css (basic styles)
- Create js/sos.js (basic SOS mock)
- Create pages/login.html (if incomplete)
- Stub pages/hospitals.html, blood.html, doctor.html

### 4. Mock Backend Data [TODO]
- Add API mocks in js/api.js for dashboard/sos
- Test without backend

### 5. Backend Setup [TODO]
- cd Emergencyservices && mvn spring-boot:run
- Add missing /api/dashboard endpoint if needed

### 6. Test Full Flow [TODO]
- Serve frontend (Live Server or npx serve .)
- Test login -> dashboard -> SOS
- Check console/network errors

### 7. Complete Remaining TODO [TODO]
- Full registers, map tracking, admin panel

**Progress: Starting step 1...**

Updated: $(date)
