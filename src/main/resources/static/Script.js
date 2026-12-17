
const API = "/api";

// ===============================
// LOAD ACTIVE JOBS
// ===============================
async function loadJobs() {

    const locationValue =
        document.getElementById("locationFilter").value;

    const categoryValue =
        document.getElementById("categoryFilter").value;

    const params = new URLSearchParams();

    if (locationValue.trim()) {
        params.append("location", locationValue.trim());
    }

    if (categoryValue.trim()) {
        params.append("category", categoryValue.trim());
    }

    const jobList = document.getElementById("jobList");
    const jobSelect = document.getElementById("jobId");

    try {
        jobList.innerHTML = "<p>Loading jobs...</p>";

        const response = await fetch(`${API}/jobs?${params}`);

        if (!response.ok) {
            throw new Error("Unable to load jobs: " + response.status);
        }

        const data = await response.json();

        // Supports List or Page response
        const jobs = Array.isArray(data) ? data : (data.content || []);

        jobList.innerHTML = "";
        jobSelect.innerHTML =
            '<option value="">Select a job</option>';

        if (jobs.length === 0) {
            jobList.innerHTML = "<p>No active jobs found.</p>";
            return;
        }

        jobs.forEach(job => {

            jobList.innerHTML += `
                <div class="job-card">
                    <h3>${escapeHTML(job.title)}</h3>
                    <p>Company: ${escapeHTML(job.company)}</p>
                    <p>Location: ${escapeHTML(job.location)}</p>
                    <p>Category: ${escapeHTML(job.category)}</p>

                    <button onclick="selectJob(${job.id})">
                        Apply Now
                    </button>
                </div>
            `;

            jobSelect.innerHTML += `
                <option value="${job.id}">
                    ${escapeHTML(job.title)} -
                    ${escapeHTML(job.company)}
                </option>
            `;
        });

    } catch (error) {
        jobList.innerHTML =
            `<p style="color:red">${escapeHTML(error.message)}</p>`;
        console.error(error);
    }
}


// ===============================
// SELECT JOB
// ===============================
function selectJob(id) {

    document.getElementById("jobId").value = id;

    document.getElementById("applicationForm")
        .scrollIntoView({ behavior: "smooth" });
}


// ===============================
// SUBMIT APPLICATION
// ===============================
document.getElementById("applicationForm")
    .addEventListener("submit", async function(event) {

        event.preventDefault();

        const requestData = {
            applicantName:
                document.getElementById("applicantName").value.trim(),

            applicantEmail:
                document.getElementById("applicantEmail").value.trim(),

            jobId:
                Number(document.getElementById("jobId").value)
        };

        if (!requestData.jobId) {
            showMessage("Please select a job.", false);
            return;
        }

        try {

            const response = await fetch(`${API}/applications`, {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                credentials: "same-origin",
                body: JSON.stringify(requestData)
            });

            const result = await response.json();

            if (!response.ok) {
                throw new Error(
                    result.message || "Application submission failed"
                );
            }

            showMessage("Application submitted successfully!", true);

            document.getElementById("applicationForm").reset();

            await loadApplications();

        } catch (error) {
            showMessage(error.message, false);
        }
    });


// ===============================
// APPLICANT: LOAD MY APPLICATIONS
// ===============================
async function loadApplications() {

    const status =
        document.getElementById("statusFilter").value;

    const params = new URLSearchParams({
        page: 0,
        size: 100
    });

    if (status) {
        params.append("status", status);
    }

    const list = document.getElementById("applicationList");

    try {

        const response = await fetch(
            `${API}/applications/my?${params}`,
            {
                method: "GET",
                credentials: "same-origin"
            }
        );

        if (!response.ok) {
            throw new Error(
                response.status === 401
                    ? "Please login first."
                    : response.status === 403
                        ? "Applicant access required."
                        : "Unable to load your applications."
            );
        }

        const result = await response.json();

        list.innerHTML = "";

        const applications = Array.isArray(result)
            ? result
            : (result.content || []);

        if (applications.length === 0) {
            list.innerHTML =
                "<p>You have not applied for any jobs yet.</p>";
            return;
        }

        applications.forEach(app => {

            list.innerHTML += `
                <div class="job-card">
                    <h3>${escapeHTML(app.jobTitle)}</h3>

                    <p>Applicant:
                        ${escapeHTML(app.applicantName)}
                    </p>

                    <p>Email:
                        ${escapeHTML(app.applicantEmail)}
                    </p>

                    <p>Application Status:
                        <span class="status ${escapeHTML(app.status)}">
                            ${escapeHTML(app.status)}
                        </span>
                    </p>

                    <p>Applied At:
                        ${escapeHTML(app.appliedAt || "")}
                    </p>
                </div>
            `;
        });

    } catch (error) {
        list.innerHTML = "";
        showMessage(error.message, false);
        console.error(error);
    }
}


// ===============================
// MESSAGE
// ===============================
function showMessage(message, success) {

    const element = document.getElementById("message");

    element.textContent = message;
    element.style.color = success ? "green" : "red";
}


// ===============================
// HTML ESCAPE
// ===============================
function escapeHTML(value) {

    return String(value ?? "").replace(/[&<>"']/g, char => ({
        "&": "&amp;",
        "<": "&lt;",
        ">": "&gt;",
        '"': "&quot;",
        "'": "&#39;"
    })[char]);
}


// ===============================
// INITIAL LOAD
// ===============================
loadJobs();
loadApplications();
