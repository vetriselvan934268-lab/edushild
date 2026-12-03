const searchInput = document.getElementById("student-search");
const riskFilter = document.getElementById("risk-filter");
const studentRows = Array.from(document.querySelectorAll("tbody tr[data-search]"));
const emptyState = document.getElementById("empty-state");

function filterStudents() {
    const query = searchInput.value.trim().toLowerCase();
    const risk = riskFilter.value;
    let visibleCount = 0;

    for (const row of studentRows) {
        const matchesSearch = row.dataset.search.includes(query);
        const matchesRisk = risk === "all" || row.dataset.risk === risk;
        const visible = matchesSearch && matchesRisk;
        row.hidden = !visible;
        if (visible) visibleCount += 1;
    }

    emptyState.hidden = visibleCount > 0;
}

searchInput.addEventListener("input", filterStudents);
riskFilter.addEventListener("change", filterStudents);

const studentDialog = document.getElementById("student-dialog");
if (studentDialog.open) {
    studentDialog.focus();
}

studentDialog.addEventListener("click", (event) => {
    if (event.target === studentDialog) {
        studentDialog.close();
    }
});
