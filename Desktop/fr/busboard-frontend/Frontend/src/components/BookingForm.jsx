import { useState } from "react";

const API_URL = "http://localhost:8080/api/boarding-sequence";

function BookingForm({ setResult }) {
  const [input, setInput] = useState(
`101 A1,B1
120 A20,C2`
  );

  const handleSubmit = async () => {
    const lines = input.trim().split("\n");

    const payload = lines.map(line => {
      const [bookingId, seats] = line.split(" ");
      return {
        bookingId: Number(bookingId),
        seats: seats.split(",")
      };
    });

    const response = await fetch(API_URL, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });

    const data = await response.json();
    setResult(data);
  };

  return (
    <div className="card">
      <h3>Booking Input</h3>
      <p>Format: <b>BookingID Seat1,Seat2</b></p>

      <textarea
        rows="5"
        value={input}
        onChange={(e) => setInput(e.target.value)}
      />

      <button onClick={handleSubmit}>
        Generate Boarding Sequence
      </button>
    </div>
  );
}

export default BookingForm;
