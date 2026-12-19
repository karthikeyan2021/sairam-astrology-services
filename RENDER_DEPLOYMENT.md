# Deploy the Sairam AI backend on Render

## Before you begin
- Create a GitHub account if you do not already have one.
- Upload this project repository to GitHub. Do not upload any `.env` file or API key.
- Your OpenAI API key should only be entered in Render's Environment settings.

## Deploy
1. Sign in to https://render.com/.
2. Choose **New +** → **Blueprint**.
3. Connect the GitHub repository containing this project.
4. Select the repository branch and approve the Blueprint.
5. When Render asks for `OPENAI_API_KEY`, paste your secret key into the Render environment variable field. Do not put it in source code, GitHub, screenshots, or this chat.
6. Create/deploy the service and wait until it reports **Live**.
7. Open the service URL followed by `/health`. A successful response is `{"ok":true}`.

## Test the AI endpoint
Use a REST client such as Postman to send a POST request to:
`https://YOUR-RENDER-SERVICE.onrender.com/api/astrology/chat`

JSON body:
```json
{
  "language": "English",
  "question": "Explain what a Tamil Vedic astrology birth chart contains."
}
```

## Important limitations
- The backend endpoint is a starter and is not yet connected to the Android app.
- It does not calculate Rasi, Nakshatra, Lagna or Dasa Bhukti. Those require a separate verified Vedic astrology calculation engine.
- Before public launch, add user authentication, request quotas/rate limiting, abuse protection, monitoring, privacy controls and payment entitlement checks.
- Never expose the OpenAI API key in the APK. The app must call your backend URL.
