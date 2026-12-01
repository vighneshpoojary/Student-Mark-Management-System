
// Base URL of all Student Mark REST API endpoints.
const API_URL = "/api/v1/marks";

// Bootstrap modal.
const markModal = new bootstrap.Modal(
    document.getElementById("markModal")
);

const tableBody = document.getElementById("marksTableBody");
const messageBox = document.getElementById("message");

// Display success or error messages.
function showMessage(message, type = "success") {
    messageBox.textContent = message;
    messageBox.className = `alert alert-${type}`;

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });
}

// Hide message.
function hideMessage() {
    messageBox.className = "alert d-none";
    messageBox.textContent = "";
}

// API request function.
async function apiRequest(url, options = {}) {
    const response = await fetch(url, {
        headers: {
            "Content-Type": "application/json"
        },
        ...options
    });

    if (!response.ok) {
        let errorMessage = "Something went wrong.";

        try {
            const errorData = await response.json();

            errorMessage =
                errorData.message ||
                errorData.error ||
                errorMessage;
        } catch (error) {
            // Use default message if response is not JSON.
        }

        throw new Error(errorMessage);
    }

    // DELETE may return HTTP 204 without a response body.
    if (response.status === 204) {
        return null;
    }

    return response.json();
}

// Reset report filters.
function resetReportFilters() {
    document.getElementById("minMarks").value = "";
    document.getElementById("reportSubject").value = "";
    document.getElementById("topLimit").value = "";
}

// Load all records.
async function loadAllMarks() {
    document.getElementById("tableTitle").textContent =
        "All Student Records";

    resetReportFilters();

    try {
        const marks = await apiRequest(API_URL);
        displayMarks(marks);
    } catch (error) {
        showMessage(error.message, "danger");
    }
}

// Display records in the table.
function displayMarks(marks) {

    tableBody.innerHTML = "";

    // Make sure marks is an array.
    if (!Array.isArray(marks)) {
        marks = [];
    }

    document.getElementById("recordCount").textContent =
        `${marks.length} record${marks.length === 1 ? "" : "s"}`;

    if (marks.length === 0) {
        tableBody.innerHTML = `
            <tr>
                <td colspan="8"
                    class="text-center text-secondary py-4">
                    No records found.
                </td>
            </tr>
        `;
        return;
    }

    // IMPORTANT:
    // index + 1 creates continuous S.No. numbering.
    // It does not change the actual database Mark ID.

    marks.forEach((mark, index) => {

        const row = document.createElement("tr");

        // Continuous serial number.
        const serialNumber = index + 1;

        // S.No. column.
        const serialCell = document.createElement("td");
        serialCell.textContent = serialNumber;
        row.appendChild(serialCell);

        // Actual database Mark ID.
        const values = [
            mark.markID,
            mark.studentID,
            mark.studentName,
            mark.subject,
            mark.marks,
            mark.examDate
        ];

        values.forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value ?? "";
            row.appendChild(cell);
        });

        // Action column.
        const actionCell = document.createElement("td");

        // Edit button.
        const editButton = document.createElement("button");

        editButton.className =
            "btn btn-sm btn-outline-primary action-button me-1";

        editButton.textContent = "Edit";

        editButton.addEventListener("click", () => {
            openEditForm(mark);
        });

        // Delete button.
        const deleteButton = document.createElement("button");

        deleteButton.className =
            "btn btn-sm btn-outline-danger";

        deleteButton.textContent = "Delete";

        deleteButton.addEventListener("click", () => {
            deleteMark(mark.markID);
        });

        actionCell.append(editButton, deleteButton);

        row.appendChild(actionCell);

        tableBody.appendChild(row);
    });
}

// Show all records button.
document.getElementById("showAllButton").addEventListener(
    "click",
    () => {
        hideMessage();
        loadAllMarks();
    }
);

// Open Add form.
document.getElementById("addButton").addEventListener(
    "click",
    () => {

        hideMessage();

        document.getElementById("markForm").reset();
        document.getElementById("markID").value = "";

        document.getElementById("modalTitle").textContent =
            "Add Student Mark";

        document.getElementById("saveButton").textContent =
            "Save Record";

        markModal.show();
    }
);

// Open Edit form.
function openEditForm(mark) {

    hideMessage();

    document.getElementById("markID").value = mark.markID;
    document.getElementById("studentID").value = mark.studentID;
    document.getElementById("studentName").value = mark.studentName;
    document.getElementById("subject").value = mark.subject;
    document.getElementById("marks").value = mark.marks;
    document.getElementById("examDate").value = mark.examDate;

    document.getElementById("modalTitle").textContent =
        "Edit Student Mark";

    document.getElementById("saveButton").textContent =
        "Update Record";

    markModal.show();
}

// Add or update record.
document.getElementById("markForm").addEventListener(
    "submit",
    async event => {

        event.preventDefault();

        const markID =
            document.getElementById("markID").value;

        // Student ID is a String, not a Number.
        const studentID =
            document.getElementById("studentID").value.trim();

        const studentName =
            document.getElementById("studentName").value.trim();

        const subject =
            document.getElementById("subject").value;

        const marks =
            Number(document.getElementById("marks").value);

        const examDate =
            document.getElementById("examDate").value;

        // Student ID validation.
        if (!studentID || studentID.length > 30) {
            showMessage(
                "Enter a valid Student ID (maximum 30 characters).",
                "warning"
            );
            return;
        }

        // Student name validation.
        if (!studentName) {
            showMessage(
                "Enter the student name.",
                "warning"
            );
            return;
        }

        // Subject validation.
        if (!subject) {
            showMessage(
                "Select a subject.",
                "warning"
            );
            return;
        }

        // Marks validation.
        if (
            document.getElementById("marks").value === "" ||
            !Number.isInteger(marks) ||
            marks < 0 ||
            marks > 100
        ) {
            showMessage(
                "Marks must be a whole number between 0 and 100.",
                "warning"
            );
            return;
        }

        // Exam date validation.
        if (!examDate) {
            showMessage(
                "Select the exam date.",
                "warning"
            );
            return;
        }

        // Data sent to Spring Boot.
        const markData = {
            studentID: studentID,
            studentName: studentName,
            subject: subject,
            marks: marks,
            examDate: examDate
        };

        // MarkID determines whether this is Add or Edit.
        const url = markID
            ? `${API_URL}/${markID}`
            : API_URL;

        const method = markID
            ? "PUT"
            : "POST";

        try {

            await apiRequest(url, {
                method: method,
                body: JSON.stringify(markData)
            });

            markModal.hide();

            showMessage(
                markID
                    ? "Record updated successfully."
                    : "Record added successfully."
            );

            // Reload records and recalculate S.No.
            await loadAllMarks();

        } catch (error) {
            showMessage(error.message, "danger");
        }
    }
);

// Delete record using actual database MarkID.
async function deleteMark(markID) {

    if (!confirm("Are you sure you want to delete this record?")) {
        return;
    }

    try {

        const response = await fetch(`${API_URL}/${markID}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Failed to delete student record.");
        }

        showMessage(
            "Student record deleted successfully.",
            "success"
        );

        // Reload records and recalculate S.No.
        await loadAllMarks();

    } catch (error) {
        console.error("Delete error:", error);
        showMessage(error.message, "danger");
    }
}

// Report 1: Minimum marks.
document.getElementById("thresholdButton").addEventListener(
    "click",
    async () => {

        const minMarks =
            document.getElementById("minMarks").value;

        if (minMarks === "") {
            showMessage(
                "Enter minimum marks.",
                "warning"
            );
            return;
        }

        const minimum = Number(minMarks);

        if (
            !Number.isInteger(minimum) ||
            minimum < 0 ||
            minimum > 100
        ) {
            showMessage(
                "Minimum marks must be a whole number between 0 and 100.",
                "warning"
            );
            return;
        }

        try {

            const marks = await apiRequest(
                `${API_URL}/reports/threshold?minMarks=${encodeURIComponent(minimum)}`
            );

            document.getElementById("tableTitle").textContent =
                `Marks >= ${minimum}`;

            displayMarks(marks);

        } catch (error) {
            showMessage(error.message, "danger");
        }
    }
);

// Report 2: Search by subject.
document.getElementById("subjectButton").addEventListener(
    "click",
    async () => {

        const subject =
            document.getElementById("reportSubject").value;

        if (!subject) {
            showMessage(
                "Select a subject.",
                "warning"
            );
            return;
        }

        try {

            const marks = await apiRequest(
                `${API_URL}/reports/subject?subject=${encodeURIComponent(subject)}`
            );

            document.getElementById("tableTitle").textContent =
                `Subject: ${subject}`;

            displayMarks(marks);

        } catch (error) {
            showMessage(error.message, "danger");
        }
    }
);

// Report 3: Top scorers.
document.getElementById("topButton").addEventListener(
    "click",
    async () => {

        const limit =
            document.getElementById("topLimit").value;

        if (limit === "") {
            showMessage(
                "Enter the number of top scorers.",
                "warning"
            );
            return;
        }

        const topLimit = Number(limit);

        if (
            !Number.isInteger(topLimit) ||
            topLimit < 1 ||
            topLimit > 100
        ) {
            showMessage(
                "Top scorers limit must be a whole number between 1 and 100.",
                "warning"
            );
            return;
        }

        try {

            const marks = await apiRequest(
                `${API_URL}/reports/top?limit=${encodeURIComponent(topLimit)}`
            );

            document.getElementById("tableTitle").textContent =
                `Top ${topLimit} Scorers`;

            displayMarks(marks);

        } catch (error) {
            showMessage(error.message, "danger");
        }
    }
);

// Load records when the page opens.
document.addEventListener("DOMContentLoaded", () => {
    loadAllMarks();
});
