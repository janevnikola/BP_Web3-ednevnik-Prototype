import React, { useEffect, useState } from "react";
import axios from "axios";
import { Link } from "react-router-dom";
import styles from "./Direktor_AdminSubjectsPageStyles.module.css";
import Navbar from "../../../components/nav/Navbar";

const Direktor_AdminSubjectsPage = () => {
  const [predmeti, setPredmeti] = useState([]);
  const [nastavnici, setNastavnici] = useState([]);
  const [nastavnikGoPredavaPredmetot, setNastavnikGoPredavaPredmetot] =
    useState([]);
  const [loading, setLoading] = useState(false);

  const [showMainModal, setShowMainModal] = useState(true);
  const [showAssignModal, setShowAssignModal] = useState(false);

  const [selectedPredmet, setSelectedPredmet] = useState(null);
  const [selectedNastavnikId, setSelectedNastavnikId] = useState("");

  const fetchAllData = async () => {
    try {
      setLoading(true);
      const [resPredmeti, resNastavnici, resVrski] = await Promise.all([
        axios.get("http://localhost:8080/api/predmeti", {
          withCredentials: true,
        }),
        axios.get("http://localhost:8080/api/users/nastavnici/all", {
          withCredentials: true,
        }),
        axios.get("http://localhost:8080/api/predmeti/getTeachers", {
          withCredentials: true,
        }),
      ]);

      setPredmeti(resPredmeti.data);
      setNastavnici(resNastavnici.data);
      setNastavnikGoPredavaPredmetot(resVrski.data);
    } catch (e) {
      console.error("Грешка при вчитување на податоците:", e);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchAllData();
  }, []);

  const handleAssign = async (e) => {
    e.preventDefault();
    try {
      await axios.post(
        `http://localhost:8080/api/predmeti/${selectedPredmet.id}/dodeli-nastavnik/${selectedNastavnikId}`,
        {},
        { withCredentials: true }
      );
      alert("Успешно доделен наставник!");

      setShowAssignModal(false);
      setShowMainModal(true);
      setSelectedNastavnikId("");
      fetchAllData();
    } catch (err) {
      alert(err.response?.data || "Грешка при доделување.");
    }
  };

  const closeAssignMode = () => {
    setShowAssignModal(false);
    setShowMainModal(true);
  };

  return (
    <>
      <Navbar />
      <div className={styles.wrapper}>
        <h1 className={styles.headerTitle}>Директор админ - предмети</h1>

        <div
          className="d-flex flex-row justify-content-center align-items-center p-2"
          style={{ backgroundColor: "#147176" }}
        >
          <Link
            to="/adminDashboard/users"
            className="mx-3 text-white text-decoration-none fs-6 opacity-100-hover"
          >
            Корисници
          </Link>

          <Link
            to="/adminDashboard/classes"
            className="mx-3 text-white text-decoration-none fs-6"
          >
            Класови
          </Link>

          <Link
            to="/adminDashboard/subjects"
            className="mx-3 text-white text-decoration-none fs-6"
          >
            Предмети
          </Link>

          <Link
            to="/adminDashboard/schedules"
            className="mx-3 text-white text-decoration-none fs-6"
          >
            Распореди
          </Link>

          <Link
            to="/adminDashboard/weeklyPlans"
            className="mx-3 text-white text-decoration-none fs-6"
          >
            Неделни планови
          </Link>
          <Link
            to="/adminDashboard/paymentAnnoucements"
            className="mx-3 text-white text-decoration-none fs-6"
          >
            Соопштенија за плаќање
          </Link>
        </div>

        {showMainModal && (
          <div className={styles.mainContainer}>
            <div className={styles.section}>
              <h2 className={styles.sectionTitle}>
                Наставник го предава предметот
              </h2>
              <table className="table table-stripped">
                <thead>
                  <tr>
                    <th>Наставник</th>
                    <th>Предмет</th>
                    <th>Фонд</th>
                  </tr>
                </thead>
                <tbody>
                  {nastavnikGoPredavaPredmetot.map((vrska, index) => (
                    <tr key={index}>
                      <td>
                        {vrska.ime} {vrska.prezime}
                      </td>
                      <td>
                        <strong>{vrska.predmetIme}</strong>
                      </td>
                      <td>{vrska.fond_casovi}</td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>

            <div className={styles.section}>
              <Link
                to="/adminDashboard/subjects/create"
                className="btn btn-primary"
              >
                Креирај предмет
              </Link>
              <h2 className={styles.sectionTitle}>Листа на предмети</h2>
              <table className={styles.dataTable}>
                <thead>
                  <tr>
                    <th>Име</th>
                    <th>Акција</th>
                  </tr>
                </thead>
                <tbody>
                  {predmeti.map((p) => (
                    <tr key={p.id}>
                      <td>{p.ime}</td>
                      <td>
                        <button
                          className={styles.assignBtn}
                          onClick={() => {
                            setSelectedPredmet(p);
                            setShowAssignModal(true);
                            setShowMainModal(false);
                          }}
                        >
                          Додели наставник
                        </button>
                      </td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </div>
        )}

        {showAssignModal && (
          <div className={styles.focusedAssignContainer}>
            <div className={styles.modalContent}>
              <h2>Доделување наставник</h2>
              <p>
                Избирате наставник за предметот:{" "}
                <strong>{selectedPredmet?.ime}</strong>
              </p>

              <form onSubmit={handleAssign}>
                <div className={styles.inputGroup}>
                  <label>Листа на достапни наставници:</label>
                  <select
                    value={selectedNastavnikId}
                    onChange={(e) => setSelectedNastavnikId(e.target.value)}
                    required
                  >
                    <option value="">-- Избери --</option>
                    {nastavnici.map((n) => (
                      <option key={n.id} value={n.id}>
                        {n.ime} {n.prezime}
                      </option>
                    ))}
                  </select>
                </div>

                <div className={styles.modalActions}>
                  <button type="button" onClick={closeAssignMode}>
                    Откажи
                  </button>
                  <button type="submit" className={styles.saveBtn}>
                    Потврди
                  </button>
                </div>
              </form>
            </div>
          </div>
        )}
      </div>
    </>
  );
};

export default Direktor_AdminSubjectsPage;
