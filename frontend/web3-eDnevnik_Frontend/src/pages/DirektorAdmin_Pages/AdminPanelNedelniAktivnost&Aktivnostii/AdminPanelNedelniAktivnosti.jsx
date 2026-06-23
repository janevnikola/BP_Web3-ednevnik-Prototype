import React, { useState, useEffect } from "react";
import axios from "axios";
import styles from "./AdminPanelNedelniAktivnosti.module.css";
import Navbar from "../../../components/nav/Navbar.jsx";
import { Link } from "react-router-dom";

const AdminPanelNedelniAktivnosti = () => {
  const [nedelniPlanovi, setNedelniPlanovi] = useState([]);
  const [siteAktivnosti, setSiteAktivnosti] = useState([]);
  const [allClasses, setAllClasses] = useState([]);
  const [loading, setLoading] = useState(true);
  const [predmeti, setPredmeti] = useState([]);

  const [showAktModal, setShowAktModal] = useState(false);
  const [showPlanModal, setShowPlanModal] = useState(false);
  const [showAddToPlanModal, setShowAddToPlanModal] = useState(false);

  const [selectedPlanId, setSelectedPlanId] = useState(null);
  const [selectedAktivnostId, setSelectedAktivnostId] = useState("");

  const [planFormData, setPlanFormData] = useState({
    datumOd: "",
    datumDo: "",
    sledenOdKlasId: null,
  });
  const [aktFormData, setAktFormData] = useState({
    naslov: "",
    opis: "",
    denVoNedelata: "",
    predmet_id: "",
  });

  const fetchData = async () => {
    try {
      setLoading(true);
      const [resPlanovi, resSiteAktivnosti, resClasses] = await Promise.all([
        axios.get("http://localhost:8080/api/nedelenPlan", {
          withCredentials: true,
        }),
        axios.get("http://localhost:8080/api/nedelnaAktivnost", {
          withCredentials: true,
        }),
        axios.get("http://localhost:8080/api/klas", { withCredentials: true }),
      ]);

      const enrichedPlanovi = await Promise.all(
        resPlanovi.data.map(async (plan) => {
          const [resKlas, resAktivnosti, resPredmeti] = await Promise.all([
            axios.get(`http://localhost:8080/api/klas/${plan.sledenOdKlasId}`, {
              withCredentials: true,
            }),
            axios.get(
              `http://localhost:8080/api/nedelenPlan/${plan.id}/aktivnosti`,
              { withCredentials: true }
            ),
            axios.get(`http://localhost:8080/api/predmeti`, {
              withCredentials: true,
            }),
          ]);
          setPredmeti(resPredmeti.data);
          return {
            ...plan,
            klasIme: `${resKlas.data.oddelenie}-${resKlas.data.paralelka}`,
            aktivnosti: resAktivnosti.data,
          };
        })
      );

      setNedelniPlanovi(enrichedPlanovi);
      setSiteAktivnosti(resSiteAktivnosti.data);
      setAllClasses(resClasses.data);
    } catch (err) {
      console.error("Грешка:", err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchData();
  }, []);

  const handleSubmitPlan = async (e) => {
    e.preventDefault();
    try {
      await axios.post("http://localhost:8080/api/nedelenPlan", planFormData, {
        withCredentials: true,
      });
      setShowPlanModal(false);
      setPlanFormData({ datumOd: "", datumDo: "", sledenOdKlasId: "" });
      fetchData();
    } catch (err) {
      alert("Грешка при креирање план.");
    }
  };

  const handleSubmitAktivnost = async (e) => {
    e.preventDefault();
    try {
      await axios.post(
        "http://localhost:8080/api/nedelnaAktivnost",
        aktFormData,
        { withCredentials: true }
      );
      setShowAktModal(false);
      setAktFormData({ naslov: "", opis: "", denVoNedelata: "" });
      fetchData();
    } catch (err) {
      alert("Грешка при креирање активност.");
    }
  };

  if (loading)
    return (
      <div className={styles.adminWrapper}>
        <Navbar />
        <h2 style={{ textAlign: "center", marginTop: "50px" }}>Вчитување...</h2>
      </div>
    );

  return (
    <div className={styles.adminWrapper}>
      {console.log("predmeti vo telo")}
      {console.log(predmeti)}
      <Navbar />

      <div className={styles.mainContainer}>
        <div className={styles.toolbar}>
          <button
            className={styles.mainBtn}
            onClick={() => setShowAktModal(true)}
          >
            Креирај неделна активност
          </button>
          <button
            className={styles.mainBtn}
            onClick={() => setShowPlanModal(true)}
          >
            Креирај неделен план
          </button>
        </div>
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
        <div className={styles.contentSplit}>
          <div className={styles.columnSection}>
            <h2 className={styles.columnTitle}>НЕДЕЛНИ ПЛАНОВИ</h2>
            {nedelniPlanovi.map((plan) => (
              <div key={plan.id} className={styles.planCard}>
                <div className={styles.planHeader}>
                  <span>
                    <strong>Клас:</strong> {plan.klasIme}
                  </span>
                  <span>
                    {plan.datumOd} / {plan.datumDo}
                  </span>
                </div>
                <div className={styles.planActivitiesList}>
                  {plan.aktivnosti.map((akt) => (
                    <div key={akt.id} className={styles.miniActivity}>
                      <strong>{akt.denVo_Nedelata}:</strong> {akt.naslov}
                    </div>
                  ))}
                </div>
              </div>
            ))}
          </div>

          <div className={styles.columnSection}>
            <h2 className={styles.columnTitle}>СИТЕ ДОСТАПНИ АКТИВНОСТИ</h2>
            <div className={styles.activitiesScrollContainer}>
              {siteAktivnosti.map((akt) => (
                <div key={akt.id} className={styles.libraryCard}>
                  <div className={styles.libraryTopRow}>
                    <span className={styles.libraryTitle}>{akt.naslov}</span>
                    <span className={styles.dayBadge}>
                      {akt.denVo_Nedelata}
                    </span>
                  </div>
                  <p className={styles.libraryDesc}>{akt.opis}</p>
                </div>
              ))}
            </div>
          </div>
        </div>
      </div>

      {showAktModal && (
        <div className={styles.modalOverlay}>
          <div className={styles.modalContent}>
            <h2 className={styles.modalTitle}>Нова Активност</h2>
            <form onSubmit={handleSubmitAktivnost}>
              <div className={styles.inputGroup}>
                <label>Наслов:</label>
                <input
                  type="text"
                  maxLength="30"
                  required
                  value={aktFormData.naslov}
                  onChange={(e) =>
                    setAktFormData({ ...aktFormData, naslov: e.target.value })
                  }
                />
              </div>
              <div className={styles.inputGroup}>
                <label>Опис:</label>
                <textarea
                  maxLength="80"
                  required
                  value={aktFormData.opis}
                  onChange={(e) =>
                    setAktFormData({ ...aktFormData, opis: e.target.value })
                  }
                />
              </div>
              <div className={styles.inputGroup}>
                <label>Ден:</label>
                <select
                  required
                  value={aktFormData.denVoNedelata}
                  onChange={(e) =>
                    setAktFormData({
                      ...aktFormData,
                      denVoNedelata: e.target.value,
                    })
                  }
                >
                  <option value="">Избери ден</option>
                  <option value="Ponedelnik">Понеделник</option>
                  <option value="Vtornik">Вторник</option>
                  <option value="Sreda">Среда</option>
                  <option value="Cetvrtok">Четврток</option>
                  <option value="Petok">Петок</option>
                  <option value="Sabota">Сабота</option>
                </select>
              </div>
              <div className={styles.inputGroup}>
                <label>Избери предмет:</label>
                <select
                  required
                  value={aktFormData.predmet_id}
                  onChange={(e) =>
                    setAktFormData({
                      ...aktFormData,
                      predmet_id: e.target.value,
                    })
                  }
                >
                  <option value="">-- Предмети --</option>
                  {predmeti.map((p) => (
                    <option key={p.id} value={p.id}>
                      {p.ime}-{p.fond_casovi}
                    </option>
                  ))}
                </select>
              </div>
              <div className={styles.modalActions}>
                <button
                  type="button"
                  className={styles.cancelBtn}
                  onClick={() => setShowAktModal(false)}
                >
                  Откажи
                </button>
                <button type="submit" className={styles.saveBtn}>
                  Зачувај
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

      {showPlanModal && (
        <div className={styles.modalOverlay}>
          <div className={styles.modalContent}>
            <h2 className={styles.modalTitle}>Нов Неделен План</h2>
            <form onSubmit={handleSubmitPlan}>
              <div className={styles.inputGroup}>
                <label>Датум од:</label>
                <input
                  type="date"
                  required
                  value={planFormData.datumOd}
                  onChange={(e) =>
                    setPlanFormData({
                      ...planFormData,
                      datumOd: e.target.value,
                    })
                  }
                />
              </div>
              <div className={styles.inputGroup}>
                <label>Датум до:</label>
                <input
                  type="date"
                  required
                  value={planFormData.datumDo}
                  onChange={(e) =>
                    setPlanFormData({
                      ...planFormData,
                      datumDo: e.target.value,
                    })
                  }
                />
              </div>
              <div className={styles.inputGroup}>
                <label>Клас:</label>
                <select
                  required
                  value={planFormData.sledenOdKlasId}
                  onChange={(e) =>
                    setPlanFormData({
                      ...planFormData,
                      sledenOdKlasId: e.target.value,
                    })
                  }
                >
                  <option value="">-- Избери клас --</option>
                  {allClasses.map((k) => (
                    <option key={k.id} value={k.id}>
                      {k.oddelenie}-{k.paralelka}
                    </option>
                  ))}
                </select>
              </div>
              <div className={styles.modalActions}>
                <button
                  type="button"
                  className={styles.cancelBtn}
                  onClick={() => setShowPlanModal(false)}
                >
                  Откажи
                </button>
                <button type="submit" className={styles.saveBtn}>
                  Креирај
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

      {showAddToPlanModal && (
        <div className={styles.modalOverlay}>
          <div className={styles.modalContent}>
            <h2 className={styles.modalTitle}>Додади во План</h2>
            <form onSubmit={handleAddAktivnostToPlan}>
              <div className={styles.inputGroup}>
                <label>Избери активност:</label>
                <select
                  required
                  value={selectedAktivnostId}
                  onChange={(e) => setSelectedAktivnostId(e.target.value)}
                >
                  <option value="">-- Избери активност --</option>
                  {siteAktivnosti.map((akt) => (
                    <option key={akt.id} value={akt.id}>
                      {akt.denVo_Nedelata}: {akt.naslov}
                    </option>
                  ))}
                </select>
              </div>
              <div className={styles.modalActions}>
                <button
                  type="button"
                  className={styles.cancelBtn}
                  onClick={() => setShowAddToPlanModal(false)}
                >
                  Откажи
                </button>

                <button type="submit" className={styles.saveBtn}>
                  Додади
                </button>
              </div>
            </form>
          </div>
        </div>
      )}
    </div>
  );
};

export default AdminPanelNedelniAktivnosti;
