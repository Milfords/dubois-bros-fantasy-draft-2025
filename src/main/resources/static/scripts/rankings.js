document.addEventListener("DOMContentLoaded", () => {
    const teamSelect = document.getElementById("teamSelect");
    const rosterList = document.getElementById("rosterList");
    const removeButton = document.getElementById("removeSelected");
    const tableBody = document.getElementById("rankingsBody");

    // Track if a team is selected (to enable/disable Draft buttons)
    let teamChosen = false;

    // --------------------
    // Helper: render rankings table
    // --------------------
    function renderTable(players) {
        tableBody.innerHTML = "";
        players.forEach((player, index) => {
            const row = document.createElement("tr");
            row.className = index < 10 ? "top-player" : "";

            // Remove checkbox
            const checkboxCell = document.createElement("td");
            const checkbox = document.createElement("input");
            checkbox.type = "checkbox";
            checkbox.className = "removeCheckbox";
            checkbox.value = player.playerName;
            checkboxCell.appendChild(checkbox);
            row.appendChild(checkboxCell);

            // Rank
            const rankCell = document.createElement("td");
            rankCell.textContent = player.overallRank;
            row.appendChild(rankCell);

            // Name
            const nameCell = document.createElement("td");
            nameCell.textContent = player.playerName;
            row.appendChild(nameCell);

            // Position rank
            const posCell = document.createElement("td");
            posCell.textContent = player.positionRank;
            row.appendChild(posCell);

            // Draft button
            const draftCell = document.createElement("td");
            const draftBtn = document.createElement("button");
            draftBtn.textContent = "Draft";
            draftBtn.className = "draftBtn";
            draftBtn.setAttribute("data-player", player.playerName);
            draftBtn.setAttribute("data-posrank", player.positionRank);
            if (!teamChosen) draftBtn.disabled = true; // ✅ disabled until team selected
            draftCell.appendChild(draftBtn);
            row.appendChild(draftCell);

            tableBody.appendChild(row);
        });

        attachDraftHandlers();
    }

    // --------------------
    // Helper: (re)attach draft handlers
    // --------------------
    function attachDraftHandlers() {
        document.querySelectorAll(".draftBtn").forEach(btn => {
            btn.onclick = function () {
                if (this.disabled) return;
                const playerName = this.getAttribute("data-player");
                const positionRank = this.getAttribute("data-posrank");

                // Add to first empty roster slot
                const emptySlot = rosterList.querySelector("li[data-empty='true']");
                if (emptySlot) {
                    emptySlot.textContent = `${playerName} (${positionRank})`;
                    emptySlot.removeAttribute("data-empty");
                }

                // Remove player row from table
                this.closest("tr").remove();
            };
        });
    }

    // --------------------
    // Enable/Disable draft buttons based on team selection
    // --------------------
    function updateDraftButtonsDisabled() {
        document.querySelectorAll(".draftBtn").forEach(btn => {
            btn.disabled = !teamChosen;
        });
    }

    // --------------------
    // Team selection -> load roster, enable draft
    // --------------------
    teamSelect.addEventListener("change", () => {
        const teamName = teamSelect.value;
        teamChosen = !!teamName;
        updateDraftButtonsDisabled();

        // Reset roster area
        rosterList.innerHTML = "";
        if (!teamChosen) {
            // Recreate 15 empty slots if no team chosen
            for (let i = 0; i < 15; i++) {
                const li = document.createElement("li");
                li.textContent = "--Empty--";
                li.dataset.empty = "true";
                rosterList.appendChild(li);
            }
            return;
        }

        // Load existing keepers for that team
        fetch('/getRoster', {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: `teamName=${encodeURIComponent(teamName)}`
        })
        .then(resp => resp.json())
        .then(data => {
            for (let i = 0; i < 15; i++) {
                const li = document.createElement("li");
                if (data[i]) {
                    li.textContent = `${data[i].playerName} (${data[i].positionRank})`;
                } else {
                    li.textContent = "--Empty--";
                    li.dataset.empty = "true";
                }
                rosterList.appendChild(li);
            }
        });
    });

    // --------------------
    // Remove selected players (backend mutates pool)
    // --------------------
    removeButton.addEventListener("click", () => {
        const checkboxes = document.querySelectorAll(".removeCheckbox:checked");
        const playerNames = Array.from(checkboxes).map(cb => cb.value);
        if (playerNames.length === 0) return;

        fetch('/removePlayers', {
            method: 'POST',
            headers: { 'Content-Type': 'application/x-www-form-urlencoded' },
            body: playerNames.map(name => `playerNames=${encodeURIComponent(name)}`).join("&")
        })
        .then(resp => resp.json())
        .then(data => renderTable(data));
    });

    // --------------------
    // Initial load of rankings (✅ now backed by /getRankings)
    // --------------------
    fetch('/getRankings')
        .then(resp => resp.json())
        .then(data => renderTable(data));
});