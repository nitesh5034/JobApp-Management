let currentPage = 0;
const pageSize = 8;
const body = document.getElementById("applicationsBody");
const message = document.getElementById("adminMessage");
async function loadApplications() {
  body.innerHTML = '<tr><td colspan="6">Loading...</td></tr>';
  const status = document.getElementById("statusFilter").value;
  const params = new URLSearchParams({page:currentPage,size:pageSize});
  if (status) params.set("status",status);
  try {
    const result = await apiRequest(`/applications?${params}`);
    const rows = Array.isArray(result) ? result : (result.content || []);
    body.innerHTML = "";
    if (!rows.length) body.innerHTML = '<tr><td colspan="6">No applications found.</td></tr>';
    rows.forEach(app => {
      const tr = document.createElement("tr");
      const statusText = app.status || "PENDING";
      tr.innerHTML = `<td>${escapeHtml(app.applicantName)}</td><td>${escapeHtml(app.applicantEmail)}</td><td>${escapeHtml(app.jobTitle || app.job?.title || app.jobId || "")}</td><td><span class="status ${statusText}">${statusText}</span></td><td>${escapeHtml(app.appliedAt || "")}</td><td></td>`;
      const actions = document.createElement("div"); actions.className = "actions";
      if (statusText === "PENDING") {
        [["APPROVED","Approve"],["REJECTED","Reject"]].forEach(([value,label]) => {
          const btn = document.createElement("button"); btn.textContent=label;
          if (value==="REJECTED") btn.className="btn-light";
          btn.addEventListener("click",()=>updateStatus(app.id,value)); actions.appendChild(btn);
        });
      } else actions.textContent = "Final";
      tr.lastElementChild.appendChild(actions); body.appendChild(tr);
    });
    document.getElementById("pageInfo").textContent = `Page ${currentPage+1}${result.totalPages ? ` of ${result.totalPages}` : ""}`;
    document.getElementById("prevPage").disabled = currentPage===0;
    document.getElementById("nextPage").disabled = result.last === true || (result.totalPages && currentPage+1>=result.totalPages);
  } catch(e) { body.innerHTML='<tr><td colspan="6">Could not load applications.</td></tr>'; showMessage(message,e.message,true); }
}
async function updateStatus(id,status) {
  try {
    await apiRequest(`/applications/${id}/status`,{method:"PUT",body:JSON.stringify({status})});
    showMessage(message,`Application ${status.toLowerCase()} successfully.`);
    loadApplications();
  } catch(e) { showMessage(message,e.message,true); }
}
function escapeHtml(value) { return String(value ?? "").replace(/[&<>"']/g, c => ({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[c])); }
document.getElementById("statusFilter").addEventListener("change",()=>{currentPage=0;loadApplications();});
document.getElementById("refreshBtn").addEventListener("click",loadApplications);
document.getElementById("prevPage").addEventListener("click",()=>{if(currentPage>0){currentPage--;loadApplications();}});
document.getElementById("nextPage").addEventListener("click",()=>{currentPage++;loadApplications();});
loadApplications();