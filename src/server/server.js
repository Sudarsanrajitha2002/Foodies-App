const express = require('express');
const cors = require('cors');
const mongoose = require('mongoose');

const app = express();
app.use(cors());
app.use(express.json());

// Water quality endpoint
app.get('/api/water-quality', (req, res) => {
  res.json({
    ph: 7.2,
    tds: 120,
    turbidity: 0.5,
    timestamp: new Date()
  });
});

app.listen(5000, () => console.log('Server running on port 5000'));
