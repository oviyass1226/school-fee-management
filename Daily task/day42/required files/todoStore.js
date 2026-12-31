export const addTodo = (todos, title, id = Date.now()) => [
    ...todos,
    { id, title: title.trim(), completed: false }
];

export const toggleTodo = (todos, id) =>
    todos.map((todo) =>
        todo.id === id ? { ...todo, completed: !todo.completed } : todo
    );

export const editTodo = (todos, id, newTitle) =>
    todos.map((todo) =>
        todo.id === id ? { ...todo, title: newTitle.trim() } : todo
    );

export const deleteTodo = (todos, id) =>
    todos.filter((todo) => todo.id !== id);

export const filterTodos = (todos, filter = 'all') => {
    if (filter === 'active') return todos.filter(({ completed }) => !completed);
    if (filter === 'completed') return todos.filter(({ completed }) => completed);
    return todos;
};
