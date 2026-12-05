const API_URL = "http://localhost:9090/api/blood-units";

// Load all blood units when page opens
window.onload = function () {
    loadAllBloodUnits();
};

// Handle Add & Update form submit
document.getElementById("bloodForm").addEventListener("submit", async function (e) {
    e.preventDefault();

    const id = document.getElementById("bloodUnitId").value;

    const bloodData = {
        bloodGroup: document.getElementById("bloodGroup").value,
        componentType: document.getElementById("componentType").value,
        unitQuantity: parseInt(document.getElementById("unitQuantity").value),
        donorName: document.getElementById("donorName").value,
        collectionDate: document.getElementById("collectionDate").value,
        expiryDate: document.getElementById("expiryDate").value,
        storageLocation: document.getElementById("storageLocation").value
    };

    try {
        let response;
        if (id) {
            // PUT - Update existing blood unit
            response = await fetch(`${API_URL}/${id}`, {
                method: "PUT",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(bloodData)
            });
        } else {
            // POST - Add new blood unit
            response = await fetch(API_URL, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(bloodData)
            });
        }

        if (!response.ok) {
            const errorData = await response.json();
            alert("Error: " + (errorData.message || "Duplicate record or invalid input"));
            return;
        }

        alert(id ? "Blood unit updated successfully!" : "Blood unit added successfully!");
        resetForm();
        loadAllBloodUnits();
    } catch (error) {
        alert("Unable to connect to backend server on port 9090.");
        console.error(error);
    }
});

// GET - Fetch all blood units
async function loadAllBloodUnits() {
    try {
        const response = await fetch(API_URL);
        const data = await response.json();
        renderTable(data);
    } catch (error) {
        console.error("Error loading blood units:", error);
    }
}

// GET by ID - Search single blood unit
async function searchById() {
    const id = document.getElementById("searchId").value;
    if (!id) {
        alert("Please enter a Blood Unit ID");
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${id}`);
        if (!response.ok) {
            alert("Blood unit not found with ID: " + id);
            return;
        }
        const unit = await response.json();
        renderTable([unit]);
    } catch (error) {
        alert("Error fetching blood unit");
    }
}

// Populate table rows
function renderTable(units) {
    const tbody = document.getElementById("bloodTableBody");
    tbody.innerHTML = "";

    if (!units || units.length === 0) {
        tbody.innerHTML = `<tr><td colspan="9" style="text-align:center;">No records found</td></tr>`;
        return;
    }

    units.forEach(unit => {
        const row = document.createElement("tr");
        row.innerHTML = `
            <td>${unit.bloodUnitId}</td>
            <td>${unit.bloodGroup}</td>
            <td>${unit.componentType}</td>
            <td>${unit.unitQuantity}</td>
            <td>${unit.donorName}</td>
            <td>${unit.collectionDate}</td>
            <td>${unit.expiryDate}</td>
            <td>${unit.storageLocation}</td>
            <td>
                <button class="edit-btn" onclick="editBloodUnit(${unit.bloodUnitId})">Edit</button>
                <button class="delete-btn" onclick="deleteBloodUnit(${unit.bloodUnitId})">Delete</button>
            </td>
        `;
        tbody.appendChild(row);
    });
}

// Load selected record into form for editing
async function editBloodUnit(id) {
    try {
        const response = await fetch(`${API_URL}/${id}`);
        const unit = await response.json();

        document.getElementById("bloodUnitId").value = unit.bloodUnitId;
        document.getElementById("bloodGroup").value = unit.bloodGroup;
        document.getElementById("componentType").value = unit.componentType;
        document.getElementById("unitQuantity").value = unit.unitQuantity;
        document.getElementById("donorName").value = unit.donorName;
        document.getElementById("collectionDate").value = unit.collectionDate;
        document.getElementById("expiryDate").value = unit.expiryDate;
        document.getElementById("storageLocation").value = unit.storageLocation;

        document.getElementById("form-title").innerText = "Update Blood Unit (ID: " + id + ")";
        document.getElementById("submitBtn").innerText = "Update Blood Unit";
        document.getElementById("cancelBtn").style.display = "inline-block";
    } catch (error) {
        alert("Error loading record for update");
    }
}

// DELETE - Remove blood unit by ID
async function deleteBloodUnit(id) {
    if (!confirm("Are you sure you want to delete Blood Unit ID " + id + "?")) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            alert("Failed to delete Blood Unit ID: " + id);
            return;
        }

        alert("Blood unit deleted successfully!");
        loadAllBloodUnits();
    } catch (error) {
        alert("Error deleting blood unit");
    }
}

// Reset form back to Add mode
function resetForm() {
    document.getElementById("bloodForm").reset();
    document.getElementById("bloodUnitId").value = "";
    document.getElementById("form-title").innerText = "Add Blood Unit";
    document.getElementById("submitBtn").innerText = "Add Blood Unit";
    document.getElementById("cancelBtn").style.display = "none";
}