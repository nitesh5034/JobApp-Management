const jobsList = document.getElementById("jobsList");
const jobsMessage = document.getElementById("jobsMessage");
async function loadJobs() {
  jobsList.innerHTML = '<p class="muted">Loading jobs...</p>';
  const params = new URLSearchParams();
  const locationValue = document.getElementById("locationFilter").value.trim();
  const category = document.getElementById("categoryFilter").value.trim();
  if (locationValue) params.set("location", locationValue);
  if (category) params.set("category", category);
  try {
    const jobs = await apiRequest(`/jobs${params.toString() ? `?${params}` : ""}`);
    jobsList.innerHTML = "";
    if (!Array.isArray(jobs) || jobs.length === 0) {
      jobsList.innerHTML = '<p class="muted">No active jobs found.</p>'; return;
    }
    jobs.forEach(job => {
      const card = document.createElement("article");
      card.className = "job-card";
      card.innerHTML = `<h3>${escapeHtml(job.title)}</h3><p><b>Company:</b> ${escapeHtml(job.company)}</p><p><b>Location:</b> ${escapeHtml(job.location)}</p><p><b>Category:</b> ${escapeHtml(job.category)}</p><button type="button">Apply now</button>`;
      card.querySelector("button").addEventListener("click", () => {
        sessionStorage.setItem("selectedJobId", job.id);
        location.href = "apply.html";
      });
      jobsList.appendChild(card);
    });
  } catch (e) { jobsList.innerHTML = ""; showMessage(jobsMessage, e.message, true); }
}
function escapeHtml(value) { return String(value ?? "").replace(/[&<>"']/g, c => ({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[c])); }
document.getElementById("jobSearch").addEventListener("submit", e => { e.preventDefault(); loadJobs(); });
document.getElementById("clearFilters").addEventListener("click", () => { document.getElementById("locationFilter").value=""; document.getElementById("categoryFilter").value=""; loadJobs(); });
loadJobs();