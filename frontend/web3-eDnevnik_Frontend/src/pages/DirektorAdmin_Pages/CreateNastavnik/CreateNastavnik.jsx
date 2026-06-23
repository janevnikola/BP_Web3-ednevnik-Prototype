import React, { useState, useEffect } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import styles from "./CreateNastavnikStyles.module.css";
import Navbar from "../../../components/nav/Navbar.jsx";

const CreateNastavnik = () => {
  const navigate = useNavigate();

  const [adminId, setAdminId] = useState("");

  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);

  const [formData, setFormData] = useState({
    e_posta: "",
    lozinka: "",
    ime: "",
    prezime: "",
    pol: "Masko",
    adresa: "",
  });

  useEffect(() => {
    const fetchInitialData = async () => {
      try {
        setLoading(true);

        const [resMe] = await Promise.all([
          axios.get("http://localhost:8080/api/auth/me", {
            withCredentials: true,
          }),
        ]);

        setAdminId(resMe.data.id || resMe.data.userId);
      } catch (err) {
        console.error("Грешка при вчитување податоци:", err);
        setError(
          "Грешка при вчитување на admin Id на логираниот директор админ"
        );
      } finally {
        setLoading(false);
      }
    };
    fetchInitialData();
  }, []);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setFormData((prev) => ({
      ...prev,
      [name]: value,
    }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");

    const blagajnikRequestDTO = {
      e_posta: formData.e_posta,
      lozinka: formData.lozinka,
      ime: formData.ime,
      prezime: formData.prezime,
      pol: formData.pol,
      adresa: formData.adresa,
      kreiranOdId: adminId,
    };

    try {
      const response = await axios.post(
        "http://localhost:8080/api/users/nastavnici",
        blagajnikRequestDTO,
        {
          withCredentials: true,
          headers: { "Content-Type": "application/json" },
        }
      );

      if (response.status === 200 || response.status === 201) {
        alert("Наставникот е успешно креиран!");
        navigate("/adminDashboard/users");
      }
    } catch (err) {
      console.error("Грешка при POST:", err.response?.data);
      const serverMsg =
        err.response?.data?.message ||
        "Грешка при валидација. Проверете ги сите полиња.";
      setError(serverMsg);
    }
  };

  if (loading)
    return (
      <div style={{ padding: "50px", textAlign: "center" }}>
        <Navbar />
        <h2>Вчитување на формата...</h2>
      </div>
    );

  return (
    <div style={{ backgroundColor: "#fdf8e1", minHeight: "100vh" }}>
      <Navbar />
      <div className={styles.container}>
        <h2 className={styles.title}>Креирај нов Наставник</h2>

        {error && <div className={styles.errorBanner}>{error}</div>}

        <form onSubmit={handleSubmit} className={styles.formGrid}>
          <div className={styles.inputGroup}>
            <label>Име *</label>
            <input
              type="text"
              name="ime"
              value={formData.ime}
              required
              onChange={handleChange}
              className={styles.inputField}
            />
          </div>

          <div className={styles.inputGroup}>
            <label>Презиме *</label>
            <input
              type="text"
              name="prezime"
              value={formData.prezime}
              required
              onChange={handleChange}
              className={styles.inputField}
            />
          </div>

          <div className={styles.inputGroup}>
            <label>Е-пошта *</label>
            <input
              type="email"
              name="e_posta"
              value={formData.e_posta}
              required
              onChange={handleChange}
              className={styles.inputField}
            />
          </div>

          <div className={styles.inputGroup}>
            <label>Лозинка * (мин. 6 карактери)</label>
            <input
              type="password"
              name="lozinka"
              value={formData.lozinka}
              required
              onChange={handleChange}
              className={styles.inputField}
            />
          </div>

          <div className={styles.inputGroup}>
            <label>Пол *</label>
            <select
              name="pol"
              value={formData.pol}
              onChange={handleChange}
              className={styles.inputField}
            >
              <option value="Masko">Машко</option>
              <option value="Zensko">Женско</option>
            </select>
          </div>
          <div className={styles.inputGroup + " " + styles.fullWidth}>
            <label>Адреса</label>
            <input
              type="text"
              name="adresa"
              value={formData.adresa}
              onChange={handleChange}
              className={styles.inputField}
            />
          </div>

          <div className={styles.fullWidth}>
            <button type="submit" className={styles.submitBtn}>
              Креирај Наставник
            </button>
          </div>
        </form>
      </div>
    </div>
  );
};

export default CreateNastavnik;
