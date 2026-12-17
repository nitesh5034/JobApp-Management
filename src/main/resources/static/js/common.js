// All pages call the Spring Boot REST API on the same host.
const API_BASE = "/api";
async function apiRequest(path, options = {}) {
  const response = await fetch(`${API_BASE}${path}`, {
    headers: {"Content-Type":"application/json", ...(options.headers || {})},
    ...options
  });
  const raw = await response.text();
  let data = null;
  try { data = raw ? JSON.parse(raw) : null; } catch { data = raw; }
  if (!response.ok) {
    const message = data && (data.message || data.error) ? (data.message || data.error) : `Request failed (${response.status})`;
    throw new Error(message);
  }
  return data;
}
function showMessage(element, message, isError=false) {
  if (!element) return;
  element.textContent = message;
  element.classList.toggle("error", isError);
}