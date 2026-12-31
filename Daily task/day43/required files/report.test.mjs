import assert from 'node:assert/strict';
import { transformAndSummarise } from './report.js';

const { summary, grandTotal } = transformAndSummarise([
  { className: 'Grade 5', amount: 1000 },
  { className: 'Grade 5', amount: 2000 },
  { className: 'Grade 6', amount: 5000 }
]);

assert.equal(summary.length, 2);
assert.equal(summary[0].className, 'Grade 6');
assert.equal(summary[0].totalFee, 5000);
assert.equal(summary[1].count, 2);
assert.equal(grandTotal, 8000);

console.log('All day-43 report assertions passed.');
