// Base URL of all Student Mark REST API endpoints.
const API_URL = "/api/v1/marks";

// Bootstrap modal object used for adding and editing.
const markModal = new bootstrap.Modal(document.getElementById("markModal"));

const tableBody = document.getElementById("marksTableBody");
const messageBox = document.getElementById("message");

// Display a success or error message at the top of the page.
function showMessage(message, type = "success") {
    messageBox.textContent = message;
    messageBox.className = `alert alert-${type}`;
    window.scrollTo({ top: 0, behavior: "smooth" });
}

// Call the API and convert the response into JSON.
// If the API reports an error, show its message to the user.
async function apiRequest(url, options = {}) {
    const response = await fetch(url, {
        headers: { "Content-Type": "application/json" },
        ...options
    });

    if (!response.ok) {
        let errorMessage = "Something went wrong.";
        try {
            const errorData = await response.json();
            errorMessage = errorData.error || errorMessage;
        } catch (error) {
            // Keep the default message if the response has no JSON body.
        }
        throw new Error(errorMessage);
    }

    // DELETE returns HTTP 204, which has no response body.
    if (response.status === 204) {
        return null;
    }

    return response.json();
}

// Load all student records when the page opens.
async function loadAllMarks() {
    document.getElementById("tableTitle").textContent = "All Student Records";

    try {
        const marks = await apiRequest(API_URL);
        displayMarks(marks);
    } catch (error) {
        showMessage(error.message, "danger");
    }
}

// Display API records in the HTML table.
function displayMarks(marks) {
    tableBody.innerHTML = "";
    document.getElementById("recordCount").textContent =
        `${marks.length} record${marks.length === 1 ? "" : "s"}`;

    if (marks.length === 0) {
        tableBody.innerHTML =
            '<tr><td colspan="6" class="text-center text-secondary py-4">No records found.</td></tr>';
        return;
    }

    marks.forEach(mark => {
        const row = document.createElement("tr");

        // textContent is used for user-provided values to avoid inserting HTML.
        const values = [
            mark.studentID,
            mark.studentName,
            mark.subject,
            mark.marks,
            mark.examDate
        ];

        values.forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value;
            row.appendChild(cell);
        });

        const actionCell = document.createElement("td");

        const editButton = document.createElement("button");
        editButton.className = "btn btn-sm btn-outline-primary action-button";
        editButton.textContent = "Edit";
        editButton.addEventListener("click", () => openEditForm(mark));

        const deleteButton = document.createElement("button");
        deleteButton.className = "btn btn-sm btn-outline-danger";
        deleteButton.textContent = "Delete";
        deleteButton.addEventListener("click", () => deleteMark(mark.studentID));

        actionCell.append(editButton, deleteButton);
        row.appendChild(actionCell);
        tableBody.appendChild(row);
    });
}

// Open a blank form for a new record.
document.getElementById("addButton").addEventListener("click", () => {
    document.getElementById("markForm").reset();
    document.getElementById("studentID").value = "";
    document.getElementById("modalTitle").textContent = "Add Student Mark";
    markModal.show();
});

// Fill the form with the selected record for editing.
function openEditForm(mark) {
    document.getElementById("studentID").value = mark.studentID;
    document.getElementById("studentName").value = mark.studentName;
    document.getElementById("subject").value = mark.subject;
    document.getElementById("marks").value = mark.marks;
    document.getElementById("examDate").value = mark.examDate;
    document.getElementById("modalTitle").textContent = "Edit Student Mark";
    markModal.show();
}

// Submit the form. If an ID exists, send PUT; otherwise, send POST.
document.getElementById("markForm").addEventListener("submit", async event => {
    event.preventDefault();

    const studentID = document.getElementById("studentID").value;

    const markData = {
        studentName: document.getElementById("studentName").value.trim(),
        subject: document.getElementById("subject").value.trim(),
        marks: Number(document.getElementById("marks").value),
        examDate: document.getElementById("examDate").value
    };

    const url = studentID ? `${API_URL}/${studentID}` : API_URL;
    const method = studentID ? "PUT" : "POST";

    try {
        await apiRequest(url, {
            method: method,
            body: JSON.stringify(markData)
        });

        markModal.hide();
        showMessage(studentID ? "Record updated successfully." : "Record added successfully.");
        await loadAllMarks();
    } catch (error) {
        showMessage(error.message, "danger");
    }
});

// Delete a record after the user confirms.
async function deleteMark(studentID) {
    if (!confirm(`Delete student record ${studentID}?`)) {
        return;
    }

    try {
        await apiRequest(`${API_URL}/${studentID}`, { method: "DELETE" });
        showMessage("Record deleted successfully.");
        await loadAllMarks();
    } catch (error) {
        showMessage(error.message, "danger");
    }
}

// Report 1: marks greater than or equal to the entered minimum.
document.getElementById("thresholdButton").addEventListener("click", async () => {
    const minMarks = document.getElementById("minMarks").value;

    if (minMarks === "") {
        showMessage("Enter minimum marks.", "warning");
        return;
    }

    try {
        const marks = await apiRequest(`${API_URL}/reports/threshold?minMarks=${encodeURIComponent(minMarks)}`);
        document.getElementById("tableTitle").textContent = `Marks >= ${minMarks}`;
        displayMarks(marks);
    } catch (error) {
        showMessage(error.message, "danger");
    }
});

// Report 2: subject search (case-insensitive).
document.getElementById("subjectButton").addEventListener("click", async () => {
    const subject = document.getElementById("reportSubject").value.trim();

    if (!subject) {
        showMessage("Enter a subject name.", "warning");
        return;
    }

    try {
        const marks = await apiRequest(`${API_URL}/reports/subject?subject=${encodeURIComponent(subject)}`);
        document.getElementById("tableTitle").textContent = `Subject: ${subject}`;
        displayMarks(marks);
    } catch (error) {
        showMessage(error.message, "danger");
    }
});

// Report 3: top N scorers.
document.getElementById("topButton").addEventListener("click", async () => {
    const limit = document.getElementById("topLimit").value;

    if (!limit) {
        showMessage("Enter the number of top scorers.", "warning");
        return;
    }

    try {
        const marks = await apiRequest(`${API_URL}/reports/top?limit=${encodeURIComponent(limit)}`);
        document.getElementById("tableTitle").textContent = `Top ${limit} Scorers`;
        displayMarks(marks);
    } catch (error) {
        showMessage(error.message, "danger");
    }
});

// Return to the full list after any report.
document.getElementById("showAllButton").addEventListener("click", loadAllMarks);

// Start the page by loading all records.
loadAllMarks();
