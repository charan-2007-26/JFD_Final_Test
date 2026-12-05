const BASE_URL = "http://localhost:9090/internet";

const planForm = document.getElementById("plan-form");
const tableBody = document.getElementById("plans-table-body");
const statusMsg = document.getElementById("status-msg");

document.addEventListener("DOMContentLoaded", fetchAllPlans);

// 1. GET ALL PLANS: @GetMapping("/displayAllPlans")
async function fetchAllPlans() {
    statusMsg.textContent = "";
    try {
        const response = await fetch(`${BASE_URL}/displayAllPlans`);
        if (!response.ok) throw new Error("Failed to fetch plans");
        const plans = await response.json();
        renderTable(plans);
    } catch (error) {
        statusMsg.textContent = "Error loading plans. Make sure Spring Boot is running on port 9090.";
        console.error(error);
    }
}

// 2. GET PLAN BY ID: @GetMapping("/displayPlan/{planId}")
async function searchPlanById() {
    const id = document.getElementById("searchId").value;
    if (!id) {
        alert("Please enter a Plan ID");
        return;
    }

    statusMsg.textContent = "";
    try {
        const response = await fetch(`${BASE_URL}/displayPlan/${id}`);
        if (!response.ok) throw new Error("Plan not found");
        const plan = await response.json();
        
        if (plan) {
            renderTable([plan]);
        } else {
            tableBody.innerHTML = "";
            statusMsg.textContent = `No plan found with ID ${id}.`;
        }
    } catch (error) {
        tableBody.innerHTML = "";
        statusMsg.textContent = `Plan with ID ${id} not found.`;
        console.error(error);
    }
}

// 3. ADD OR UPDATE PLAN
planForm.addEventListener("submit", async (e) => {
    e.preventDefault();

    const id = document.getElementById("planID").value;
    const isChecked = document.getElementById("isActive").checked;

    // Matches your Postman JSON keys
    const planData = {
        planName: document.getElementById("planName").value,
        speedMbps: parseInt(document.getElementById("speedMbps").value),
        monthlyPrice: parseFloat(document.getElementById("monthlyPrice").value),
        dataLimitGB: parseInt(document.getElementById("dataLimitGB").value),
        validityDays: parseInt(document.getElementById("validityDays").value),
        connectionType: document.getElementById("connectionType").value,
        isActive: isChecked,
        active: isChecked // Included so Jackson maps it whether your getter/setter uses isActive or active
    };

    try {
        let response;
        if (id) {
            planData.planID = parseInt(id);
            response = await fetch(`${BASE_URL}/updatePlan/${id}`, {
                method: "PUT",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(planData)
            });
        } else {
            response = await fetch(`${BASE_URL}/internetplans`, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(planData)
            });
        }

        if (!response.ok) throw new Error("Failed to save plan");

        resetForm();
        fetchAllPlans();
    } catch (error) {
        alert("Error saving plan. Check console for details.");
        console.error(error);
    }
});

// 4. DELETE PLAN: @DeleteMapping("/deletePlan/{planID}")
async function deletePlan(id) {
    if (!confirm(`Are you sure you want to delete Plan ID ${id}?`)) return;

    try {
        const response = await fetch(`${BASE_URL}/deletePlan/${id}`, {
            method: "DELETE"
        });
        if (!response.ok) throw new Error("Failed to delete plan");
        fetchAllPlans();
    } catch (error) {
        alert("Error deleting plan.");
        console.error(error);
    }
}

// Populate form for editing
function editPlan(plan) {
    document.getElementById("planID").value = plan.planID;
    document.getElementById("planName").value = plan.planName;
    document.getElementById("speedMbps").value = plan.speedMbps;
    document.getElementById("monthlyPrice").value = plan.monthlyPrice;
    document.getElementById("dataLimitGB").value = plan.dataLimitGB;
    document.getElementById("validityDays").value = plan.validityDays;
    document.getElementById("connectionType").value = plan.connectionType;
    
    // Postman response returned "active": true
    document.getElementById("isActive").checked = plan.active ?? plan.isActive ?? true;

    document.getElementById("form-title").textContent = `Update Plan (ID: ${plan.planID})`;
    document.getElementById("submit-btn").textContent = "Update Plan";
    document.getElementById("cancel-btn").classList.remove("hidden");
    window.scrollTo({ top: 0, behavior: "smooth" });
}

// Reset form back to "Add" mode
function resetForm() {
    planForm.reset();
    document.getElementById("planID").value = "";
    document.getElementById("isActive").checked = true;
    document.getElementById("form-title").textContent = "Add New Internet Plan";
    document.getElementById("submit-btn").textContent = "Add Plan";
    document.getElementById("cancel-btn").classList.add("hidden");
}

// Render table rows
function renderTable(plans) {
    tableBody.innerHTML = "";
    if (!plans || plans.length === 0) {
        statusMsg.textContent = "No internet plans available.";
        return;
    }

    plans.forEach(plan => {
        const isPlanActive = plan.active ?? plan.isActive;
        const statusBadge = isPlanActive 
            ? `<span class="badge active">Active</span>` 
            : `<span class="badge inactive">Inactive</span>`;

        const row = document.createElement("tr");
        row.innerHTML = `
            <td>${plan.planID}</td>
            <td><strong>${plan.planName}</strong></td>
            <td>${plan.speedMbps} Mbps</td>
            <td>₹${plan.monthlyPrice.toFixed(2)}</td>
            <td>${plan.dataLimitGB} GB</td>
            <td>${plan.validityDays} Days</td>
            <td>${plan.connectionType}</td>
            <td>${statusBadge}</td>
            <td>
                <button class="btn edit-btn" onclick='editPlan(${JSON.stringify(plan)})'>Edit</button>
                <button class="btn delete-btn" onclick="deletePlan(${plan.planID})">Delete</button>
            </td>
        `;
        tableBody.appendChild(row);
    });
}
