const express = require("express");
const path = require("path");
const db = require("./db");

const app = express();
const PORT = 3000;

app.use(express.static(path.join(__dirname, "..")));

app.get("/api/bus-data", async (req, res) => {
  try {
    const [layouts] = await db.query("SELECT * FROM bus_layouts ORDER BY layout_id");
    const [seats] = await db.query(
      "SELECT * FROM seats ORDER BY layout_id, `row_number`, column_number"
    );

    res.json({ layouts, seats });
  } catch (err) {
    console.error("Database error:", err);
    res.status(500).json({ error: "Failed to fetch bus data" });
  }
});

app.listen(PORT, () => {
  console.log(`Server running at http://localhost:${PORT}`);
});