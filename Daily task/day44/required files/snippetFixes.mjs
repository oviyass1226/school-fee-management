import assert from 'node:assert/strict';

// 1. Fixed closure loop (replaced `var` with `let`)
export const collectIndices = async () => {
  const tasks = [];
  for (let i = 0; i < 3; i += 1) {
    tasks.push(Promise.resolve().then(() => i));
  }
  return Promise.all(tasks);
};

// 2. Fixed async forEach (replaced with Promise.all + map)
export const fetchAllItems = async (ids, fetcher) =>
  Promise.all(ids.map((id) => fetcher(id)));

// 3. Fixed missing response.ok check
export const safeFetchJson = async (url, fetchImpl) => {
  const res = await fetchImpl(url);
  if (!res.ok) {
    throw new Error(`HTTP ${res.status}`);
  }
  return res.json();
};

// 4. Fixed missing return in Promise chain
export const doubleAsync = (n) =>
  Promise.resolve(n).then((val) => val * 2);

// 5. Fixed isolated closure state per factory instance
export const createRateLimiter = (limit) => {
  let count = 0;
  return () => {
    if (count >= limit) return false;
    count += 1;
    return true;
  };
};

// Verification
const indices = await collectIndices();
assert.deepEqual(indices, [0, 1, 2]);

const items = await fetchAllItems([1, 2], async (id) => id * 10);
assert.deepEqual(items, [10, 20]);

await assert.rejects(
  () => safeFetchJson('/api/fail', async () => ({ ok: false, status: 500 })),
  /HTTP 500/
);

assert.equal(await doubleAsync(7), 14);

const limiterA = createRateLimiter(2);
const limiterB = createRateLimiter(1);
assert.equal(limiterA(), true);
assert.equal(limiterA(), true);
assert.equal(limiterA(), false);
assert.equal(limiterB(), true);
assert.equal(limiterB(), false);

console.log('All day-44 async/closure bug fixes verified.');
