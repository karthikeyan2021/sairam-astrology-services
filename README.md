# Sairam AI backend starter

1. Install Node.js 20+.
2. Run `npm install`.
3. Set `OPENAI_API_KEY` as a server environment secret (do not commit `.env`).
4. Optionally set `OPENAI_MODEL` (default: `gpt-6-luna`).
5. Run `npm start`.
6. Test `GET /health`.
7. Send `POST /api/astrology/chat` with JSON:
   `{ "language":"Tamil", "question":"எனது ராசிபலன் பற்றி சொல்லுங்கள்" }`

Deploy behind HTTPS with authentication, rate limits, request logging that excludes personal birth details, and abuse protection. This sample uses the OpenAI Responses API for AI conversation only; it does not calculate a Vedic birth chart. Add a verified astrology calculation service before claiming personalised Rasi/Nakshatra/Lagna/Dasa results.
