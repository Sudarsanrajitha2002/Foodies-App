const mongoose = require('mongoose');

const waterQualitySchema = new mongoose.Schema({
  ph: { type: Number, required: true },
  tds: { type: Number, required: true },
  turbidity: { type: Number, required: true },
  timestamp: { type: Date, default: Date.now }
});

module.exports = mongoose.model('WaterQuality', waterQualitySchema);
