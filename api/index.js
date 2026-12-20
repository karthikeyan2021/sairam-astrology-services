export default function handler(req, res) {
  if (req.method === "GET") {
    return res.status(200).send(`
      <h1>Welcome to Sairam Astrology Services</h1>
      <p>Your website is working!</p>
    `);
  }

  if (req.method === "POST" && req.url === "/api/astrology/chat") {
    return res.status(200).json({
      answer: "Welcome to Sairam Astrology Services!"
    });
  }

  return res.status(404).json({
    error: "Not found"
  });
}
