
import express from "express";

const app = express();
app.use(express.json({ limit: "32kb" }));

app.get("/", (req, res) => {
  res.send(`
    <h1>Welcome to Sairam Astrology Services</h1>
    <p>Your astrology service backend is running.</p>
  `);
});

app.post("/api/astrology/chat", (req, res) => {
  const { language = "Tamil", question } = req.body ?? {};

  if (typeof question !== "string" || question.trim().length < 2) {
    return res.status(400).json({ error: "Please enter your question." });
  }

  const answer = language === "English"
    ? "Welcome to Sairam Astrology Services. Please consult an astrologer for a detailed traditional astrology reading."
    : "சாய்ராம் ஜோதிட சேவைக்கு வரவேற்கிறோம். விரிவான ஜோதிட பலன்களுக்கு ஜோதிடரை அணுகவும்.";

  res.json({ answer });
});

app.get("/health", (req, res) => {
  res.json({ ok: true });
});

const port = Number(process.env.PORT || 3000);
app.listen(port, () => console.log("Sairam backend running"));
