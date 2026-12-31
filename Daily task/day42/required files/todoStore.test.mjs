import assert from 'node:assert/strict';
import { addTodo, deleteTodo, editTodo, filterTodos, toggleTodo } from './todoStore.js';

let state = [];
state = addTodo(state, '  Learn ES Modules  ', 1);
state = addTodo(state, 'Practice DOM Delegation', 2);

assert.equal(state.length, 2);
assert.equal(state[0].title, 'Learn ES Modules');

state = toggleTodo(state, 1);
assert.equal(state[0].completed, true);
assert.equal(filterTodos(state, 'completed').length, 1);
assert.equal(filterTodos(state, 'active').length, 1);

state = editTodo(state, 2, 'Master DOM Delegation');
assert.equal(state[1].title, 'Master DOM Delegation');

state = deleteTodo(state, 1);
assert.equal(state.length, 1);

console.log('All day-42 todoStore assertions passed.');
