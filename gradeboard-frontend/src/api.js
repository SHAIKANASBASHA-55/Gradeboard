const BASE = '/api';

async function get(path) {
  const res = await fetch(BASE + path);
  if (!res.ok) throw new Error(`GET ${path} failed`);
  return res.json();
}
async function send(method, path, body) {
  const res = await fetch(BASE + path, {
    method,
    headers: { 'Content-Type': 'application/json' },
    body: body ? JSON.stringify(body) : undefined
  });
  if (!res.ok) throw new Error(`${method} ${path} failed`);
  return res.json();
}

export const api = {
  getOverview: () => get('/overview'),
  getRecords: () => get('/records'),
  getSubjects: () => get('/subjects'),
  getStudents: () => get('/students'),
  addRecord: (data) => send('POST', '/records', data),
  updateRecord: (id, data) => send('PUT', `/records/${id}`, data),
  deleteRecord: (id) => send('DELETE', `/records/${id}`),
};