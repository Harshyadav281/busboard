import { useState } from "react";
import BookingForm from "./components/BookingForm";
import ResultTable from "./components/ResultTable";

function App() {
  const [result, setResult] = useState([]);

  return (
    <div className="container">
      <h1>🚌 BusBoard</h1>
      <p>Single Entry Bus Boarding Optimization System</p>

      <BookingForm setResult={setResult} />
      <ResultTable result={result} />
    </div>
  );
}

export default App;
