// "Rs. 3,599" -> 3599
function parsePrice(text) {
  const match = text.match(/Rs\.\s*([\d,]+)/);
  return match ? Number(match[1].replace(/,/g, '')) : NaN;
}

module.exports = { parsePrice };
