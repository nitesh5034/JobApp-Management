const jobSelect = document.getElementById("jobId");
const applyMessage = document.getElementById("applyMessage");
async function loadActiveJobs() {
  try {
    const jobs = await apiRequest("/jobs");
    jobSelect.innerHTML = '<option value="">Select an active job</option>';
    jobs.forEach(job => {
      const option = document.createElement("option");
      option.value = job.id; option.textContent = `${job.title} - ${job.company}`;
      jobSelect.appendChild(option);
    });
    const selected = sessionStorage.getItem("selectedJobId");
    if (selected) jobSelect.value = selected;
  } catch(e) { jobSelect.innerHTML = '<option value="">Could not load jobs</option>'; showMessage(applyMessage,e.message,true); }
}
document.getElementById("applyForm").addEventListener("submit", async e => {
  e.preventDefault(); showMessage(applyMessage,"Submitting...");
  const payload = {
    applicantName: document.getElementById("applicantName").value.trim(),
    applicantEmail: document.getElementById("applicantEmail").value.trim(),
    jobId: Number(jobSelect.value)
  };
  if (!payload.jobId) { showMessage(applyMessage,"Please select a job.",true); return; }
  try {
    const result = await apiRequest("/applications",{method:"POST",body:JSON.stringify(payload)});
    showMessage(applyMessage,`Application submitted. Status: ${result.status || "PENDING"}`);
    e.target.reset(); sessionStorage.removeItem("selectedJobId");
  } catch(err) { showMessage(applyMessage,err.message,true); }
});
loadActiveJobs();