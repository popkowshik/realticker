import React, { useEffect, useState } from "react";

function App() {
  const [stocks, setStocks] = useState([]);
  const [history, setHistory] = useState([]);
  const [analysis, setAnalysis] = useState("");
  const [selected, setSelected] = useState(null);

  useEffect(() => {
    fetch("http://localhost:8080/api/stocks/top10")
      .then(res => res.json())
      .then(data => setStocks(data));
  }, []);

  const handleAnalyze = (stock) => {
    setSelected(stock);

    fetch(`http://localhost:8080/api/stocks/${stock.ticker}/history`)
      .then(res => res.json())
      .then(data => setHistory(data));

    fetch(`http://localhost:8080/api/stocks/${stock.ticker}/analyze`, {
      method: "POST"
    })
      .then(res => res.text())
      .then(data => setAnalysis(data));
  };

  return (
    <div style={{ padding: 20 }}>
      <h2>RealTicker - Top 10 Stocks</h2>

      <table border="1">
        <thead>
          <tr>
            <th>Ticker</th>
            <th>Company</th>
            <th>Price</th>
            <th>Change</th>
            <th>Volume</th>
            <th>Action</th>
          </tr>
        </thead>
        <tbody>
          {stocks.map((s, i) => (
            <tr key={i}>
              <td>{s.ticker}</td>
              <td>{s.companyName}</td>
              <td>{s.price}</td>
              <td>{s.changePercent}</td>
              <td>{s.volume}</td>
              <td>
                <button onClick={() => handleAnalyze(s)}>Analyze</button>
              </td>
            </tr>
          ))}
        </tbody>
      </table>

      {selected && (
        <>
          <h3>{selected.ticker} - 6 Month History</h3>

          <table border="1">
            <thead>
              <tr>
                <th>Day</th>
                <th>Price</th>
              </tr>
            </thead>
            <tbody>
              {history.map((h, i) => (
                <tr key={i}>
                  <td>{i + 1}</td>
                  <td>{h}</td>
                </tr>
              ))}
            </tbody>
          </table>

          <h3>AI Analysis</h3>
          <pre>{analysis}</pre>

          <p style={{ color: "gray" }}>
            This is AI-generated analysis and not financial advice.
          </p>
        </>
      )}
    </div>
  );
}

export default App;