export default function KpiGrid({ overview }) {
  return (
    <div className="kpi-grid">
      <div className="kpi-card"><span>Students</span><strong>{overview.totalStudents}</strong></div>
      <div className="kpi-card"><span>Subjects</span><strong>{overview.totalSubjects}</strong></div>
      <div className="kpi-card"><span>Entries</span><strong>{overview.totalEntries}</strong></div>
      <div className="kpi-card"><span>Class Average</span><strong>{overview.classAverage.toFixed(2)}</strong></div>
      <div className="kpi-card"><span>Absent</span><strong>{overview.absentCount}</strong></div>
    </div>
  );
}