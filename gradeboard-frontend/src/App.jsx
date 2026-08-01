import { useEffect, useState } from 'react';
import { api } from './api';
import KpiGrid from './components/KpiGrid';
import RecordsTable from './components/RecordsTable';
import SubjectsPanel from './components/SubjectsPanel';
import StudentsPanel from './components/StudentsPanel';

export default function App() {
  const [data, setData] = useState(null);
  const [error, setError] = useState(null);

  const loadAll = async () => {
    try {
      const [overview, records, subjects, students] = await Promise.all([
        api.getOverview(), api.getRecords(), api.getSubjects(), api.getStudents()
      ]);
      setData({ overview, records, subjects, students });
    } catch (e) {
      setError(e.message);
    }
  };

  useEffect(() => { loadAll(); }, []);

  if (error) return <div className="empty-state">Can't reach the API. Is Spring Boot running on :8080? ({error})</div>;
  if (!data) return <div>Loading…</div>;

  return (
    <div className="app">
      <KpiGrid overview={data.overview} />
      <RecordsTable records={data.records} onChange={loadAll} />
      <SubjectsPanel subjects={data.subjects} />
      <StudentsPanel students={data.students} />
    </div>
  );
}