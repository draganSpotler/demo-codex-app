import { FormEvent, useEffect, useMemo, useState } from 'react';
import api from './api';
import { Appointment, AuthResponse, Patient } from './types';

const roles = ['ADMIN', 'DOCTOR', 'NURSE', 'RECEPTIONIST'];

export default function App() {
  const [auth, setAuth] = useState<AuthResponse | null>(null);
  const [patients, setPatients] = useState<Patient[]>([]);
  const [appointments, setAppointments] = useState<Appointment[]>([]);
  const [search, setSearch] = useState('');
  const [page, setPage] = useState(0);
  const [error, setError] = useState('');

  const [username, setUsername] = useState('admin');
  const [password, setPassword] = useState('admin123');

  const [patientForm, setPatientForm] = useState({ firstName: '', lastName: '', mrn: '' });

  async function login(e: FormEvent) {
    e.preventDefault();
    try {
      const { data } = await api.post<AuthResponse>('/auth/login', { username, password });
      localStorage.setItem('token', data.token);
      setAuth(data);
      setError('');
    } catch {
      setError('Login failed');
    }
  }

  async function loadData() {
    const [{ data: pageData }, { data: appts }] = await Promise.all([
      api.get('/patients', { params: { search, page, size: 8 } }),
      api.get('/clinical/appointments')
    ]);
    setPatients(pageData.content);
    setAppointments(appts);
  }

  useEffect(() => { if (auth) loadData(); }, [auth, search, page]);

  async function createPatient(e: FormEvent) {
    e.preventDefault();
    if (!patientForm.firstName || !patientForm.lastName || !patientForm.mrn) {
      setError('Patient form requires first name, last name, MRN');
      return;
    }
    await api.post('/patients', patientForm);
    setPatientForm({ firstName: '', lastName: '', mrn: '' });
    await loadData();
  }

  const upcoming = useMemo(() => appointments.slice(0, 5), [appointments]);

  if (!auth) {
    return <main className="container"><h1>Clinic MVP Login</h1><form onSubmit={login}>
      <input value={username} onChange={(e) => setUsername(e.target.value)} placeholder="username" />
      <input value={password} onChange={(e) => setPassword(e.target.value)} type="password" placeholder="password" />
      <button>Login</button>{error && <p>{error}</p>}
      <small>Allowed roles: {roles.join(', ')}</small>
    </form></main>;
  }

  return <main className="container">
    <header><h1>Clinical Dashboard</h1><button onClick={() => { localStorage.removeItem('token'); setAuth(null); }}>Logout</button></header>
    <p>Welcome {auth.displayName} ({auth.role})</p>

    <section>
      <h2>Dashboard</h2>
      <div className="card-grid">
        <article className="card"><strong>Patients (page)</strong><div>{patients.length}</div></article>
        <article className="card"><strong>Upcoming appts</strong><div>{upcoming.length}</div></article>
      </div>
    </section>

    <section>
      <h2>Patient Search</h2>
      <input value={search} onChange={(e) => setSearch(e.target.value)} placeholder="Search by name or MRN" />
      <button onClick={() => setPage(Math.max(0, page - 1))}>Prev</button>
      <button onClick={() => setPage(page + 1)}>Next</button>
    </section>

    <section>
      <h2>Create Patient</h2>
      <form onSubmit={createPatient} className="row">
        <input value={patientForm.firstName} onChange={(e) => setPatientForm({ ...patientForm, firstName: e.target.value })} placeholder="First" />
        <input value={patientForm.lastName} onChange={(e) => setPatientForm({ ...patientForm, lastName: e.target.value })} placeholder="Last" />
        <input value={patientForm.mrn} onChange={(e) => setPatientForm({ ...patientForm, mrn: e.target.value })} placeholder="MRN" />
        <button>Add</button>
      </form>
    </section>

    <section>
      <h2>Patients</h2>
      <table><thead><tr><th>ID</th><th>Name</th><th>MRN</th></tr></thead><tbody>
      {patients.map((p) => <tr key={p.id}><td>{p.id}</td><td>{p.firstName} {p.lastName}</td><td>{p.mrn}</td></tr>)}
      </tbody></table>
    </section>
  </main>;
}
