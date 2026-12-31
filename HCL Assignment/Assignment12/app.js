const gradeForm = document.getElementById('grade-form');
const nameInput = document.getElementById('studentName');
const markInput = document.getElementById('studentMark');
const resultText = document.getElementById('result-text');
const studentList = document.getElementById('student-list');
const loadBtn = document.getElementById('load-btn');
const fetchStatus = document.getElementById('fetch-status');
const fetchOutput = document.getElementById('fetch-output');

let nextId = 1;

gradeForm.addEventListener('submit', (event) => {
    event.preventDefault();
    const name = nameInput.value.trim();
    const mark = Number(markInput.value);
    const status = mark >= 50 ? 'Pass' : 'Fail';

    resultText.textContent = `${name} scored ${mark} — ${status}`;

    const li = document.createElement('li');
    li.dataset.id = String(nextId++);
    li.innerHTML = `${name} (${mark}) <button type="button" data-action="remove">Remove</button>`;
    studentList.appendChild(li);

    gradeForm.reset();
});

// Event delegation for dynamically added list items
studentList.addEventListener('click', (event) => {
    if (event.target.dataset.action === 'remove') {
        const item = event.target.closest('li');
        if (item) {
            item.remove();
        }
    }
});

// Async/await fetch with loading, success, and failure states
loadBtn.addEventListener('click', async () => {
    fetchStatus.textContent = 'Loading...';
    fetchOutput.textContent = '';

    try {
        const response = await fetch('https://jsonplaceholder.typicode.com/users?_limit=3');
        if (!response.ok) {
            throw new Error(`HTTP error ${response.status}`);
        }
        const users = await response.json();
        fetchStatus.textContent = 'Success';
        fetchOutput.textContent = JSON.stringify(
            users.map((u) => ({ id: u.id, name: u.name, email: u.email })),
            null,
            2
        );
    } catch (error) {
        fetchStatus.textContent = `Failure: ${error.message}`;
    }
});
