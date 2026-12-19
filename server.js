import express from "express";
import OpenAI from "openai";

const app = express();
app.use(express.json({ limit: "32kb" }));

const apiKey = process.env.OPENAI_API_KEY;
if (!apiKey) {
  console.error("Missing OPENAI_API_KEY environment variable.");
  process.exit(1);
}
const openai = new OpenAI({ apiKey });

app.post("/api/astrology/chat", async (req, res) => {
  try {
    const { language = "Tamil", question, birthDetails = {} } = req.body ?? {};
    if (typeof question !== "string" || question.trim().length < 2 || question.length > 2000) {
      return res.status(400).json({ error: "Please enter a question (maximum 2,000 characters)." });
    }

    const safeDetails = {
      dateOfBirth: String(birthDetails.dateOfBirth ?? "").slice(0, 20),
      timeOfBirth: String(birthDetails.timeOfBirth ?? "").slice(0, 20),
      placeOfBirth: String(birthDetails.placeOfBirth ?? "").slice(0, 100)
    };

    const instructions = `You are the bilingual assistant for Sairam Astrology Services.
Respond in ${language === "English" ? "English" : "Tamil"}.
Discuss Tamil Vedic astrology respectfully as traditional, belief-based guidance.
Never claim certainty or guarantee outcomes. Do not invent chart placements, Rasi,
Nakshatra, Lagna, planetary positions or Dasa periods. If verified chart data is not
provided, say that a proper chart calculation is needed. Do not give medical, legal,
or financial instructions based on astrology. Keep the answer kind and clear.`;

    const response = await openai.responses.create({
      model: process.env.OPENAI_MODEL || "gpt-6-luna",
      instructions,
      input: `Birth details supplied (not yet verified as a calculated chart): ${JSON.stringify(safeDetails)}\nQuestion: ${question}`
    });

    res.json({ answer: response.output_text || "Please try again." });
  } catch (err) {
    console.error("AI request failed:", err?.message ?? "Unknown error");
    res.status(502).json({ error: "The astrology assistant is temporarily unavailable." });
  }
});

app.get("/health", (_req, res) => res.json({ ok: true }));
const port = Number(process.env.PORT || 3000);
app.listen(port, () => console.log(`Sairam backend listening on ${port}`));
