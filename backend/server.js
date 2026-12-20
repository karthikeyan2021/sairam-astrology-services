import express from "express";

const app = express();
app.use(express.json({ limit: "32kb" }));

app.post("/api/astrology/chat", (req, res) => {
  const {
    language = "Tamil",
    question,
    birthDetails = {}
  } = req.body ?? {};

  if (typeof question !== "string" || question.trim().length < 2) {
    return res.status(400).json({
      error: "Please enter your question."
    });
  }

  const isEnglish = language === "English";

  const answer = isEnglish
    ? "Welcome to Sairam Astrology Services. Astrology is a traditional belief system. For an accurate Rasi, Nakshatra, Lagna and planetary chart, verified birth details and proper calculations are required. Please consult an astrologer for a detailed reading. How can I help you?"
    : "சாய்ராம் ஜோதிட சேவைக்கு வரவேற்கிறோம். ஜோதிடம் ஒரு பாரம்பரிய நம்பிக்கை சார்ந்த முறையாகும். துல்லியமான ராசி, நட்சத்திரம், லக்னம் மற்றும் கிரக நிலைகளை அறிய பிறந்த விவரங்களின் அடிப்படையில் முறையான கணக்கீடு தேவை. விரிவான பலன்களுக்கு ஜோதிடரை அணுகவும். உங்களுக்கு எவ்வாறு உதவலாம்?";

  res.json({ answer });
});

app.get("/health", (req, res) => {
  res.json({ ok: true });
});

const port = Number(process.env.PORT || 3000);

app.listen(port, () => {
  console.log(`Sairam backend listening on ${port}`);
});
