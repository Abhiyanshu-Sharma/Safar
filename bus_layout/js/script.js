let busLayouts = {};
let seatsData = [];

const container = document.getElementById("bus-container");
const bookedSeats = ["2", "U2", "L3", "ML1", "MU2"];
const layoutSelect = document.getElementById("layout-select");
const selectedInfo = document.getElementById("selected-info");

// Maps dropdown values to layout_id(s) from MySQL
const busPresets = {
  "2x2-seater": [1],
  "3x2-seater": [3],
  "2x1-sleeper": [4, 2],
  "1x1-maharaja": [5, 6]
};

function buildDeck(layout) {
  const deckBox = document.createElement("div");
  deckBox.className = "deck-box";

  const title = document.createElement("div");
  title.className = "deck-title";
  title.textContent = `${layout.deck} Deck`;
  deckBox.appendChild(title);

  const deckBody = document.createElement("div");
  deckBody.className = "deck-body";

  // Show driver only on the Lower deck (on the left front side)
  if (layout.deck.toLowerCase() === "lower") {
    const driverRow = document.createElement("div");
    driverRow.className = "driver-row";

    const driverSeat = document.createElement("div");
    driverSeat.className = "driver-seat";
    driverSeat.textContent = "Driver";

    driverRow.appendChild(driverSeat);
    deckBody.appendChild(driverRow);
  }

  // Filter seats belonging to this layout_id
  const layoutSeats = seatsData.filter(s => s.layout_id === layout.layout_id);

  for (let r = 1; r <= layout.total_rows; r++) {
    const row = document.createElement("div");
    row.className = "bus-row";

    // MySQL returns BOOLEAN as 1 or 0
    const isLastExtraRow = Boolean(layout.last_extra_seat) && r === layout.total_rows;

    if (isLastExtraRow) {
      const totalCols = layout.left_columns + 1 + layout.right_columns;
      for (let c = 1; c <= totalCols; c++) {
        const seatObj = layoutSeats.find(s => s.row_number === r && s.column_number === c);
        row.appendChild(makeSeat(seatObj, r, c));
      }
    } else {
      for (let c = 1; c <= layout.left_columns; c++) {
        const seatObj = layoutSeats.find(s => s.row_number === r && s.column_number === c);
        row.appendChild(makeSeat(seatObj, r, c));
      }

      const aisle = document.createElement("div");
      aisle.className = "aisle";
      row.appendChild(aisle);

      for (let c = 1; c <= layout.right_columns; c++) {
        const colNum = layout.left_columns + c;
        const seatObj = layoutSeats.find(s => s.row_number === r && s.column_number === colNum);
        row.appendChild(makeSeat(seatObj, r, colNum));
      }
    }

    deckBody.appendChild(row);
  }

  deckBox.appendChild(deckBody);
  return deckBox;
}

function renderBus(presetKey) {
  container.innerHTML = "";
  const layoutIds = busPresets[presetKey] || [1];

  layoutIds.forEach(id => {
    if (busLayouts[id]) {
      container.appendChild(buildDeck(busLayouts[id]));
    }
  });

  updateSelectedInfo();
}

function makeSeat(seatObj, r, c) {
  const seat = document.createElement("div");
  seat.className = "seat";

  const label = seatObj ? seatObj.birth_number : `R${r}C${c}`;
  seat.textContent = label;

  if (seatObj && seatObj.seat_type === "SLEEPER") {
    seat.classList.add("sleeper");
  }

  if (bookedSeats.includes(label)) {
    seat.classList.add("booked");
  } else {
    seat.addEventListener("click", () => {
      seat.classList.toggle("selected");
      updateSelectedInfo();
    });
  }

  return seat;
}

function updateSelectedInfo() {
  const chosen = [...document.querySelectorAll(".seat.selected")].map(s => s.textContent);
  selectedInfo.textContent = chosen.length
    ? `Selected seats (${chosen.length}): ${chosen.join(", ")}`
    : "Selected seats: None";
}

async function initBusApp() {
  try {
    const response = await fetch("/api/bus-data");
    const data = await response.json();

    // Index layouts by layout_id for fast lookup
    busLayouts = {};
    data.layouts.forEach(layout => {
      busLayouts[layout.layout_id] = layout;
    });

    seatsData = data.seats;
    renderBus(layoutSelect.value);
  } catch (err) {
    console.error("Failed to load bus data:", err);
    container.textContent = "Error loading bus layouts from server.";
  }
}

layoutSelect.addEventListener("change", () => {
  renderBus(layoutSelect.value);
});

initBusApp();