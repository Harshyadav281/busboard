function ResultTable({ result }) {
  if (result.length === 0) return null;

  return (
    <div className="card">
      <h3>Boarding Sequence</h3>
      <table>
        <thead>
          <tr>
            <th>Sequence</th>
            <th>Booking ID</th>
          </tr>
        </thead>
        <tbody>
          {result.map(row => (
            <tr key={row.bookingId}>
              <td>{row.sequence}</td>
              <td>{row.bookingId}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default ResultTable;
