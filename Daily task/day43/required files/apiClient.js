const BASE_URL = 'http://localhost:8080/api';
const statusEl = document.getElementById('status');
const outputEl = document.getElementById('output');

let activeController = null;

const fetchJson = async (url, signal) => {
  const response = await fetch(url, { signal });
  if (!response.ok) {
    throw new Error(`HTTP ${response.status} from ${url}`);
  }
  return response.json();
};

document.getElementById('load-btn').addEventListener('click', async () => {
  statusEl.textContent = 'Loading 3 endpoints in parallel...';
  outputEl.textContent = '';
  try {
    const [students, structures, invoices] = await Promise.all([
      fetchJson(`${BASE_URL}/students`),
      fetchJson(`${BASE_URL}/fees/structures`),
      fetchJson(`${BASE_URL}/invoices`)
    ]);
    statusEl.textContent = 'Loaded successfully';
    outputEl.textContent = JSON.stringify(
      {
        studentsCount: students.length,
        structuresCount: structures.length,
        invoicesCount: invoices.length
      },
      null,
      2
    );
  } catch (err) {
    statusEl.textContent = `Error: ${err.message}`;
  }
});

document.getElementById('slow-btn').addEventListener('click', async () => {
  activeController = new AbortController();
  statusEl.textContent = 'Fetching slow endpoint...';
  try {
    const data = await fetchJson(
      `${BASE_URL}/students`,
      activeController.signal
    );
    statusEl.textContent = 'Completed';
    outputEl.textContent = JSON.stringify(data, null, 2);
  } catch (err) {
    statusEl.textContent =
      err.name === 'AbortError'
        ? 'Request cancelled by user'
        : `Error: ${err.message}`;
  }
});

document.getElementById('cancel-btn').addEventListener('click', () => {
  if (activeController) {
    activeController.abort();
    activeController = null;
  }
});
