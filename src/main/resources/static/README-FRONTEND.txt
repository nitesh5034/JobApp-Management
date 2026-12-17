JOB PORTAL FRONTEND

Copy these files into:
src/main/resources/static/

Keep the folder structure:
static/
  index.html
  apply.html
  admin.html
  login.html
  css/style.css
  js/common.js
  js/jobs.js
  js/apply.js
  js/admin.js

Open:
http://localhost:8080/

API assumptions:
GET  /api/jobs -> JSON array of jobs
POST /api/applications -> expects applicantName, applicantEmail, jobId
GET  /api/applications?page=0&size=8&status=PENDING -> Spring Page JSON or array
PUT  /api/applications/{id}/status -> expects {"status":"APPROVED"} or {"status":"REJECTED"}

IMPORTANT SECURITY NOTE:
login.html is only a frontend navigation page. It does NOT provide real authentication.
Do not claim role-based access is implemented until Spring Security is configured on the backend and endpoints are protected. The backend must enforce ADMIN-only status updates.
