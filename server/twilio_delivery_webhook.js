const express = require('express');

const app = express();
app.use(express.json());

app.post('/delivery-notification', async (req, res) => {
  const { to, customer, cow, liters } = req.body;

  if (!to || !customer || !cow) {
    return res.status(400).json({ error: 'Missing delivery details' });
  }

  const accountSid = process.env.TWILIO_ACCOUNT_SID;
  const authToken = process.env.TWILIO_AUTH_TOKEN;
  const from = process.env.TWILIO_WHATSAPP_FROM;

  if (!accountSid || !authToken || !from) {
    return res.status(503).json({ error: 'Twilio WhatsApp is not configured' });
  }

  const twilio = require('twilio')(accountSid, authToken);
  try {
    const message = await twilio.messages.create({
      from,
      to: `whatsapp:${to}`,
      body: `Namaste ${customer}! Your ${liters} litre ${cow} milk has been delivered by Laddu Gopal Gosala.`,
    });
    return res.json({ sent: true, sid: message.sid });
  } catch (error) {
    return res.status(502).json({ error: 'WhatsApp delivery failed' });
  }
});

const port = process.env.PORT || 3000;
app.listen(port, () => console.log(`Twilio webhook listening on port ${port}`));
