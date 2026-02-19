# AI Backend for PMIS Android Studio

## Setup

1. Install Node.js (https://nodejs.org/)
2. In this folder, run:
   ```sh
   npm init -y
   npm install express axios cors dotenv
   ```
3. Set your OpenAI API key in `.env` (already provided):
   ```
   OPENAI_API_KEY=sk-proj-...yourkey...
   ```
4. Start the server:
   ```sh
   node server.js
   ```
   The backend will run on http://localhost:5000

## Usage
- Your Android app should POST to `http://10.0.2.2:5000/chat` (if running on emulator)
- Body: `{ "prompt": "your question here" }`
- Response: `{ "reply": "AI response here" }`

## Security
- Never commit `.env` to GitHub.
- The API key is only on the server, never in the app or repo.

