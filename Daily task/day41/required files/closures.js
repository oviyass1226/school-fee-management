const assert = require('node:assert/strict');

function createCounter(initialValue = 0) {
    let count = initialValue;
    return {
        increment() {
            count += 1;
            return count;
        },
        decrement() {
            count -= 1;
            return count;
        },
        value() {
            return count;
        }
    };
}

function once(fn) {
    let called = false;
    let result;
    return function (...args) {
        if (!called) {
            called = true;
            result = fn.apply(this, args);
        }
        return result;
    };
}

// Self-checks
const counter = createCounter(10);
assert.equal(counter.value(), 10);
assert.equal(counter.increment(), 11);
assert.equal(counter.increment(), 12);
assert.equal(counter.decrement(), 11);

let calls = 0;
const initOnce = once((x) => {
    calls += 1;
    return x * 2;
});
assert.equal(initOnce(5), 10);
assert.equal(initOnce(99), 10);
assert.equal(calls, 1);

console.log('All day-41 closure assertions passed.');
