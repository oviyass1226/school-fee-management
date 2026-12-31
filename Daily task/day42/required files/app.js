import { addTodo, deleteTodo, editTodo, filterTodos, toggleTodo } from './todoStore.js';

let todos = [];
let currentFilter = 'all';

const form = document.getElementById('todo-form');
const input = document.getElementById('todo-input');
const errorEl = document.getElementById('form-error');
const listEl = document.getElementById('todo-list');
const filtersEl = document.querySelector('.filters');

const render = () => {
    const visible = filterTodos(todos, currentFilter);
    listEl.innerHTML = visible
        .map(({ id, title, completed }) => `
            <li class="todo-item ${completed ? 'completed' : ''}" data-id="${id}">
                <label>
                    <input type="checkbox" data-action="toggle" ${completed ? 'checked' : ''}>
                    <span class="todo-text">${title}</span>
                </label>
                <div class="todo-actions">
                    <button type="button" data-action="edit">Edit</button>
                    <button type="button" data-action="delete">Delete</button>
                </div>
            </li>
        `)
        .join('');
};

form.addEventListener('submit', (event) => {
    event.preventDefault();
    const value = input.value.trim();
    if (value.length < 2) {
        errorEl.textContent = 'Please enter at least 2 characters.';
        return;
    }
    errorEl.textContent = '';
    todos = addTodo(todos, value);
    input.value = '';
    render();
});

// Event delegation on the list
listEl.addEventListener('click', ({ target }) => {
    const action = target.dataset?.action;
    if (!action) return;

    const itemEl = target.closest('[data-id]');
    if (!itemEl) return;
    const id = Number(itemEl.dataset.id);

    if (action === 'toggle') {
        todos = toggleTodo(todos, id);
    } else if (action === 'delete') {
        todos = deleteTodo(todos, id);
    } else if (action === 'edit') {
        const current = todos.find((t) => t.id === id);
        const updated = window.prompt('Edit task:', current?.title ?? '');
        if (updated && updated.trim().length >= 2) {
            todos = editTodo(todos, id, updated);
        }
    }
    render();
});

// Event delegation on filter buttons
filtersEl.addEventListener('click', ({ target }) => {
    const filter = target.dataset?.filter;
    if (!filter) return;
    currentFilter = filter;
    [...filtersEl.querySelectorAll('button')].forEach((btn) =>
        btn.classList.toggle('active', btn.dataset.filter === filter)
    );
    render();
});

render();
