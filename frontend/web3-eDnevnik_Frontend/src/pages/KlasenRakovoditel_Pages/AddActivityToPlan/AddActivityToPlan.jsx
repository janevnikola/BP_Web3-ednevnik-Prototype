import React, { useState, useEffect } from "react";
import axios from "axios";
import { useParams, useNavigate, Link } from "react-router-dom";
import Navbar from "../../../components/nav/Navbar.jsx";
import styles from "./AddActivityToPlanStyles.module.css";

const AddActivityToPlan = () => {
  const { classId } = useParams();
  const navigate = useNavigate();
  const [predmeti, setPredmeti] = useState([]);
  const [selectedPredmetId, setSelectedPredmetId] = useState("");

  const [planId, setPlanId] = useState(null);
  const [loading, setLoading] = useState(true);
  const [submitLoading, setSubmitLoading] = useState(false);

  const [formData, setFormData] = useState({
    naslov: "",
    opis: "",
    denVoNedelata: "Ponedelnik",
    predmet_id: null,
  });

  useEffect(() => {
    const fetchPlan = async () => {
      try {
        const res = await axios.get(
          `http://localhost:8080/api/klas/${classId}/nedelenPlan`,
          {
            withCredentials: true,
          }
        );
        setPlanId(res.data.id);
        const resPredmeti = await axios.get(
          `http://localhost:8080/api/klas/${classId}/predmeti`,

          { withCredentials: true }
        );
        setPredmeti(resPredmeti.data);
      } catch (err) {
        console.error("Грешка при наоѓање на планот:", err);
      } finally {
        setLoading(false);
      }
    };
    fetchPlan();
  }, [classId]);
  const handleChange = (e) => {
    const { name, value } = e.target;

    if (name === "predmetId") {
      const index = parseInt(value);
      const selectedPredmet = predmeti[index];

      setSelectedPredmetId(value);
      setFormData({
        ...formData,
        naslov: selectedPredmet ? selectedPredmet.ime : "",
        predmet_id: selectedPredmet ? selectedPredmet.id : null,
      });
    } else {
      setFormData({ ...formData, [name]: value });
    }
  };
  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!planId)
      return (
        <div class="alert alert-warning" role="alert">
          Не е пронајден активен план за овој клас
        </div>
      );

    setSubmitLoading(true);
    try {
      const resActivity = await axios.post(
        "http://localhost:8080/api/nedelnaAktivnost",
        formData,
        { withCredentials: true }
      );

      await axios.post(
        `http://localhost:8080/api/nedelenPlan/${planId}/aktivnosti`,
        { aktivnostZaNedelenPlanId: resActivity.data.id },
        { withCredentials: true }
      );

      <div className="alert alert-success" role="alert">
        Успешно додадено
      </div>;
      navigate(`/klasenRakovoditelDashboard/${classId}/weeklyPlan`);
    } catch (err) {
      <div className="alert alert-danger" role="alert">
        Грешка при додавање
      </div>;
    } finally {
      setSubmitLoading(false);
    }
  };

  if (loading)
    return (
      <div>
        <Navbar />
        <p>Вчитавање...</p>
      </div>
    );

  return (
    <div style={{ backgroundColor: "#f4f7f6", minHeight: "100vh" }}>
      <Navbar />

      <div className={styles.container}>
        <div className={styles.addCard}>
          <h2>Креирај и додади активност во неделниот план</h2>
          <form onSubmit={handleSubmit}>
            <div className={styles.inputGroup}>
              <label>Предмет</label>
              <select
                name="predmetId"
                value={selectedPredmetId}
                required
                onChange={handleChange}
              >
                <option value="">-- Избери Предмети --</option>
                {predmeti.map((n, index) => (
                  <option key={n.id} value={index}>
                    {n.ime} {n.fond_csovi}
                  </option>
                ))}
              </select>
            </div>
            <div className={styles.inputGroup}>
              <label>Наслов</label>
              <input
                type="text"
                name="naslov"
                value={formData.naslov}
                onChange={handleChange}
                required
              />
            </div>
            <div className={styles.inputGroup}>
              <label>Опис/Тема</label>
              <textarea
                name="opis"
                value={formData.opis}
                onChange={handleChange}
                required
              />
            </div>
            <div className={styles.inputGroup}>
              <label>Ден во неделата</label>
              <select
                name="denVoNedelata"
                value={formData.denVoNedelata}
                onChange={handleChange}
              >
                <option value="Ponedelnik">Понеделник</option>
                <option value="Vtornik">Вторник</option>
                <option value="Sreda">Среда</option>
                <option value="Cetvrtok">Четврток</option>
                <option value="Petok">Петок</option>
                <option value="Sabota">Сабота</option>
              </select>
            </div>
            <div className="text-center">
              <button
                type="submit"
                disabled={submitLoading}
                className="btn btn-primary"
              >
                {submitLoading ? "Се процесира..." : "Зачувај активност"}
              </button>
              <button
                onClick={() => navigate(-1)}
                className="btn btn-danger m-3"
              >
                Откажи
              </button>
            </div>
          </form>
        </div>
      </div>
    </div>
  );
};

export default AddActivityToPlan;
