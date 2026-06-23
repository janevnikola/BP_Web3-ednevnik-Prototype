import Navbar from "../../../components/nav/Navbar";
import axios from "axios";
import { useState } from "react";
import { useNavigate } from "react-router-dom";
const DirektorAdmin_CreatePredmet = () => {
  const [loading, setLoading] = useState(false);
  const [formData, setFormData] = useState({
    ime: "",
    fond_casovi: "",
  });
  const navigate = useNavigate();

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({
      ...prev,
      [name]:
        name === "fond_casovi" && value !== "" ? parseInt(value, 10) : value,
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    const predmetRequestDTO = {
      ime: formData.ime,
      fond_casovi: formData.fond_casovi,
    };

    try {
      setLoading(true);
      const response = await axios.post(
        "http://localhost:8080/api/predmeti",
        predmetRequestDTO,
        {
          withCredentials: true,
          headers: { "Content-Type": "application/json" },
        }
      );

      if (response.status === 200 || response.status === 201) {
        alert("Предметот е успешно креиран!, притиснете OK за редирекција");
        navigate("/adminDashboard/subjects");
      }
    } catch (err) {
      console.error("Грешка при POST:", err.response?.data);
      const serverMsg =
        err.response?.data?.message ||
        "Грешка при валидација. Проверете ги сите полиња.";
      console.log(serverMsg);
    } finally {
      setLoading(false);
    }
  };
  if (loading) {
    return (
      <>
        <Navbar />
        <div className="container">
          <h1>Вчитување на податоците, ве молиме почекајте</h1>
        </div>
      </>
    );
  }
  return (
    <>
      <Navbar />
      <div className="container">
        <h1>Креирај нов предмет</h1>
        <form onSubmit={handleSubmit}>
          <div className="form-group">
            <label>Внеси име на предмет</label>
            <input
              type="text"
              className="form-control"
              id="ime"
              name="ime"
              value={formData.ime}
              onChange={handleChange}
              min="2"
              max="30"
            />
          </div>
          <div className="form-group">
            <label>Внесете фонд на часови</label>
            <input
              type="number"
              name="fond_casovi"
              className="form-control"
              value={formData.fond_casovi}
              onChange={handleChange}
              step="10"
            />
          </div>
          <button type="submit" className="btn btn-primary">
            Креирај предмет
          </button>
        </form>
      </div>
    </>
  );
};

export default DirektorAdmin_CreatePredmet;
