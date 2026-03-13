import './App.css';
import axios from "axios";
import { useEffect, useState } from "react";

function App() {

 const [data, setData] = useState({
  moisture: 0,
  temperature: 0,
  nitrogen: 0,
  phosphorus: 0,
  potassium: 0,
  health: 0
});

useEffect(() => {
  fetchData();
}, []);

const fetchData = () => {
  axios.get("http://localhost:8080/soil-data")
    .then(res => {
      setData(res.data);
    })
    .catch(err => {
      console.error(err);
    });
};

  return (
    <div className="dashboard">

      <header className="header">
        <h1>🌱 Smart Soil Monitoring</h1>
        <p>Agricultural IoT Dashboard</p>
      </header>

      <div className="grid">

        <div className="card sensor">
          <h3>Soil Moisture</h3>
          <p className="value">{data.moisture}%</p>
        </div>

        <div className="card sensor">
          <h3>Temperature</h3>
          <p className="value">{data.temperature}°C</p>
        </div>

        <div className="card npk">
          <h3>Nitrogen (N)</h3>
          <p className="value">{data.nitrogen}</p>
        </div>

        <div className="card npk">
          <h3>Phosphorus (P)</h3>
          <p className="value">{data.phosphorus}</p>
        </div>

        <div className="card npk">
          <h3>Potassium (K)</h3>
          <p className="value">{data.potassium}</p>
        </div>

        <div className="card health">
          <h3>Soil Health</h3>
          <p className="healthScore">{data.health}</p>
          <span className="status">Healthy</span>
        </div>

      </div>

    </div>
  );
}

export default App;