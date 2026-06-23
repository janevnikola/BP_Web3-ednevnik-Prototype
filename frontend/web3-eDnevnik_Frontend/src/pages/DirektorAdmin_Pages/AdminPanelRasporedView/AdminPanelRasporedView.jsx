import React, { useState, useEffect } from "react";
import axios from "axios";
import styles from "./AdminPanelRasporedViewStyles.module.css";
import Navbar from "../../../components/nav/Navbar.jsx";
import { Link } from "react-router-dom";

const AdminPanelRasporedView = () => {
  const [klasoviSoRaspored, setKlasoviSoRaspored] = useState([]);
  const [siteCasovi, setSiteCasovi] = useState([]);
  const [allClasses, setAllClasses] = useState([]);
  const [sitePredmeti, setSitePredmeti] = useState([]);
  const [loading, setLoading] = useState(true);
  const [adminId, setAdminId] = useState("");
  const [rasporedi, setRasporedi] = useState([]);

  const [showRasporedModal, setShowRasporedModal] = useState(false);
  const [showCasModal, setShowCasModal] = useState(false);
  const [showRasporedChangeModal, setShowRasporedChangeModal] = useState(false);
  const [showAddToRasporedModal, setShowAddToRasporedModal] = useState(false);

  const [selectedRasporedId, setSelectedRasporedId] = useState(null);
  const [selectedCasId, setSelectedCasId] = useState("");
  const [selectedKlasId, setSelectedKlasId] = useState(null);
  const [selectedNewRasporedId, setSelectedNewRasporedId] = useState("");

  const [rasporedFormData, setRasporedFormData] = useState({
    naslov: "",
    tipRaspored: "",
    klasId: "",
  });

  const [casFormData, setCasFormData] = useState({
    ime: "",
    reden_cas: "",
    predmet_Id: "",
    denVo_Nedelata: "",
  });

  const fetchData = async () => {
    try {
      setLoading(true);
      const [resClasses, resCasovi, resMe, resPredmeti] = await Promise.all([
        axios.get("http://localhost:8080/api/klas", { withCredentials: true }),
        axios.get("http://localhost:8080/api/casovi", {
          withCredentials: true,
        }),
        axios.get("http://localhost:8080/api/auth/me", {
          withCredentials: true,
        }),
        axios.get("http://localhost:8080/api/predmeti", {
          withCredentials: true,
        }),
      ]);

      const currentAdminId = resMe.data.id || resMe.data.userId;
      setAdminId(currentAdminId);
      setAllClasses(resClasses.data);
      setSiteCasovi(resCasovi.data);
      setSitePredmeti(resPredmeti.data);

      const enrichedClasses = await Promise.all(
        resClasses.data.map(async (klas) => {
          try {
            const resR = await axios.get(
              `http://localhost:8080/api/klas/${klas.id}/raspored`,
              { withCredentials: true }
            );
            return {
              ...klas,
              imeKlas: `${klas.oddelenie}-${klas.paralelka}`,
              rasporedData: resR.data,
            };
          } catch {
            return {
              ...klas,
              imeKlas: `${klas.oddelenie}-${klas.paralelka}`,
              rasporedData: null,
            };
          }
        })
      );

      setKlasoviSoRaspored(enrichedClasses);
    } catch (err) {
      console.error("Грешка при вчитување:", err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchData();
  }, []);

  const getRasporedi = async () => {
    setShowRasporedChangeModal(true);
    try {
      const resRasporedi = await axios.get(
        "http://localhost:8080/api/raspored",
        {
          withCredentials: true,
        }
      );
      setRasporedi(resRasporedi.data);
    } catch (err) {
      console.log("greska pri get na site rasporedi");
      console.log(err);
    }
  };
  const handleSubmitRaspored = async (e) => {
    e.preventDefault();

    try {
      const payload = {
        naslov: rasporedFormData.naslov,
        tipRaspored: rasporedFormData.tipRaspored,
        klasId: rasporedFormData.klasId,
        izgotvenOdId: adminId,
      };

      await axios.post("http://localhost:8080/api/raspored", payload, {
        withCredentials: true,
      });

      setShowRasporedModal(false);

      setRasporedFormData({
        naslov: "",
        tipRaspored: "",
        klasId: "",
      });

      await fetchData();
    } catch (err) {
      alert("Грешка при креирање распоред.");
    }
  };

  const handleSubmitCas = async (e) => {
    e.preventDefault();
    try {
      await axios.post("http://localhost:8080/api/casovi", casFormData, {
        withCredentials: true,
      });
      setShowCasModal(false);
      setCasFormData({
        ime: "",
        reden_cas: "",
        predmet_Id: "",
        denVo_Nedelata: "",
      });
      fetchData();
    } catch (err) {
      alert("Грешка при креирање час.");
    }
  };
  const handleRasporedChange = async (classId) => {
    setSelectedKlasId(classId);
    setSelectedNewRasporedId("");
    try {
      const resRasporedi = await axios.get(
        "http://localhost:8080/api/raspored",
        { withCredentials: true }
      );
      setRasporedi(resRasporedi.data);
      setShowRasporedChangeModal(true);
    } catch (err) {
      console.log("Грешка при get на сите распореди");
      console.log(err);
    }
  };

  const handleSaveRasporedChange = async () => {
    if (!selectedNewRasporedId) return alert("Изберете распоред!");
    try {
      await axios.put(
        `http://localhost:8080/api/klas/${selectedKlasId}/raspored`,
        { rasporedId: selectedNewRasporedId },
        { withCredentials: true }
      );
      setShowRasporedChangeModal(false);
      setSelectedKlasId(null);
      setSelectedNewRasporedId("");
      await fetchData();
    } catch (err) {
      alert("Грешка при менување на распоред.");
    }
  };
  const handleAddCasToRaspored = async (e) => {
    e.preventDefault();
    if (!selectedCasId) return alert("Изберете час!");
    try {
      await axios.post(
        `http://localhost:8080/api/raspored/${selectedRasporedId}/casovi`,
        { casId: selectedCasId },
        { withCredentials: true }
      );
      setShowAddToRasporedModal(false);
      setSelectedCasId("");
      fetchData();
    } catch (err) {
      alert("Грешка при додавање на часот.");
    }
  };

  if (loading)
    return (
      <div className={styles.adminWrapper}>
        <Navbar />
        <div className={styles.loader}>
          <h2>Вчитување...</h2>
        </div>
      </div>
    );

  return (
    <div className={styles.adminWrapper}>
      <Navbar />
      <div className={styles.mainContainer}>
        <div className={styles.toolbar}>
          <button
            className={styles.mainBtn}
            onClick={() => setShowCasModal(true)}
          >
            Креирај нов час
          </button>
          <button
            className={styles.mainBtn}
            onClick={() => setShowRasporedModal(true)}
          >
            Креирај нов распоред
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
            <h2 className={styles.columnTitle}>РАСПОРЕДИ ПО КЛАС</h2>
            {klasoviSoRaspored.map((item) => (
              <div key={item.id} className={styles.planCard}>
                <div className={styles.planHeader}>
                  <span>
                    <strong>Клас: {item.imeKlas}</strong>
                  </span>
                  {item.rasporedData && (
                    <span
                      className={styles.dayBadge}
                      style={{ background: "#333" }}
                    >
                      {item.rasporedData.tipRaspored}
                    </span>
                  )}
                  <button
                    className="btn btn-primary"
                    onClick={() => handleRasporedChange(item.id)}
                  >
                    Измени распоред
                  </button>
                </div>

                <div className={styles.planActivitiesList}>
                  {item.rasporedData ? (
                    <>
                      <h4
                        style={{
                          margin: "0 0 10px 0",
                          textDecoration: "underline",
                        }}
                      >
                        {item.rasporedData.naslov}
                      </h4>
                      {Object.entries(item.rasporedData.timetable || {}).map(
                        ([den, casovi]) => (
                          <div key={den} style={{ marginBottom: "10px" }}>
                            <span className={styles.dayLabel}>{den}:</span>
                            {casovi.map((c) => (
                              <div key={c.id} className={styles.miniActivity}>
                                <strong>{c.reden_cas}.</strong> {c.ime}
                              </div>
                            ))}
                          </div>
                        )
                      )}
                      <button
                        className={styles.addAktToPlanBtn}
                        onClick={() => {
                          setSelectedRasporedId(item.rasporedData.id);
                          setShowAddToRasporedModal(true);
                        }}
                      >
                        + Додади час во распоред
                      </button>
                    </>
                  ) : (
                    <p className={styles.noDataText}>Нема активен распоред.</p>
                  )}
                </div>
              </div>
            ))}
          </div>

          <div className={styles.columnSection}>
            <h2 className={styles.columnTitle}>Сите часови</h2>
            <div className={styles.activitiesScrollContainer}>
              {siteCasovi.map((cas) => (
                <div key={cas.id} className={styles.libraryCard}>
                  <div className={styles.libraryTopRow}>
                    <span className={styles.libraryTitle}>{cas.ime}</span>
                    <span className={styles.dayBadge}>
                      {cas.denVo_Nedelata}
                    </span>
                  </div>
                  <p className={styles.libraryDesc}>
                    Реден час: {cas.reden_cas}
                  </p>
                </div>
              ))}
            </div>
          </div>
        </div>
      </div>
      {showRasporedChangeModal && (
        <div className="modal d-block" tabIndex="-1">
          <div className="modal-dialog">
            <div className="modal-content">
              <div className="modal-header">
                <h5 className="modal-title">Промени распоред</h5>
                <button
                  className="btn-close"
                  onClick={() => setShowRasporedChangeModal(false)}
                />
              </div>
              <div className="modal-body">
                <select
                  required
                  value={selectedNewRasporedId}
                  onChange={(e) => setSelectedNewRasporedId(e.target.value)}
                >
                  <option value="">-- Избери распоред --</option>
                  {Array.isArray(rasporedi) &&
                    rasporedi.map((r) => (
                      <option key={r.id} value={r.id}>
                        {r.naslov} — {r.tipRaspored}
                      </option>
                    ))}
                </select>
              </div>
              <div className="modal-footer">
                <button
                  className="btn btn-secondary"
                  onClick={() => setShowRasporedChangeModal(false)}
                >
                  Откажи
                </button>
                <button
                  className="btn btn-primary"
                  onClick={handleSaveRasporedChange}
                >
                  Зачувај
                </button>
              </div>
            </div>
          </div>
        </div>
      )}

      {showRasporedModal && (
        <div className={styles.modalOverlay}>
          <div className={styles.modalContent}>
            <h2 className={styles.modalTitle}>Нов Распоред</h2>
            <form onSubmit={handleSubmitRaspored}>
              <div className={styles.inputGroup}>
                <label>Клас:</label>
                <select
                  required
                  value={rasporedFormData.klasId}
                  onChange={(e) =>
                    setRasporedFormData({
                      ...rasporedFormData,
                      klasId: e.target.value,
                    })
                  }
                >
                  <option value="">-- Избери --</option>
                  {allClasses.map((k) => (
                    <option key={k.id} value={k.id}>
                      {k.oddelenie}-{k.paralelka}
                    </option>
                  ))}
                </select>
              </div>
              <div className={styles.inputGroup}>
                <label>Наслов:</label>
                <input
                  type="text"
                  required
                  value={rasporedFormData.naslov}
                  onChange={(e) =>
                    setRasporedFormData({
                      ...rasporedFormData,
                      naslov: e.target.value,
                    })
                  }
                />
              </div>
              <div className={styles.inputGroup}>
                <label>Тип:</label>
                <select
                  required
                  value={rasporedFormData.tipRaspored}
                  onChange={(e) =>
                    setRasporedFormData({
                      ...rasporedFormData,
                      tipRaspored: e.target.value,
                    })
                  }
                >
                  <option value="">-- Избери --</option>
                  <option value="privremen">Привремен</option>
                  <option value="finalen">Финален</option>
                </select>
              </div>
              <div className={styles.modalActions}>
                <button
                  type="button"
                  className={styles.cancelBtn}
                  onClick={() => setShowRasporedModal(false)}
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

      {showCasModal && (
        <div className={styles.modalOverlay}>
          <div className={styles.modalContent}>
            <h2 className={styles.modalTitle}>Креирај Нов Час</h2>
            <form onSubmit={handleSubmitCas}>
              <div className={styles.inputGroup}>
                <label>Име на часот </label>
                <input
                  type="text"
                  required
                  value={casFormData.ime}
                  onChange={(e) =>
                    setCasFormData({ ...casFormData, ime: e.target.value })
                  }
                />
              </div>

              <div className={styles.inputGroup}>
                <label>Предмет:</label>
                <select
                  required
                  value={casFormData.predmet_Id}
                  onChange={(e) =>
                    setCasFormData({
                      ...casFormData,
                      predmet_Id: e.target.value,
                    })
                  }
                >
                  <option value="">-- Избери Предмет --</option>
                  {sitePredmeti.map((p) => (
                    <option key={p.id} value={p.id}>
                      {p.ime}
                    </option>
                  ))}
                </select>
              </div>

              <div className={styles.inputGroup}>
                <label>Реден час:</label>
                <input
                  type="number"
                  required
                  value={casFormData.reden_cas}
                  onChange={(e) =>
                    setCasFormData({
                      ...casFormData,
                      reden_cas: e.target.value,
                    })
                  }
                />
              </div>

              <div className={styles.inputGroup}>
                <label>Ден во неделата:</label>
                <select
                  required
                  value={casFormData.denVo_Nedelata}
                  onChange={(e) =>
                    setCasFormData({
                      ...casFormData,
                      denVo_Nedelata: e.target.value,
                    })
                  }
                >
                  <option value="">-- Избери Ден --</option>
                  <option value="Ponedelnik">Понеделник</option>
                  <option value="Vtornik">Вторник</option>
                  <option value="Sreda">Среда</option>
                  <option value="Cetvrtok">Четврток</option>
                  <option value="Petok">Петок</option>
                  <option value="Sabota">Сабота</option>
                </select>
              </div>

              <div className={styles.modalActions}>
                <button
                  type="button"
                  className={styles.cancelBtn}
                  onClick={() => setShowCasModal(false)}
                >
                  Откажи
                </button>
                <button type="submit" className={styles.saveBtn}>
                  Зачувај Час
                </button>
              </div>
            </form>
          </div>
        </div>
      )}

      {showAddToRasporedModal && (
        <div className={styles.modalOverlay}>
          <div className={styles.modalContent}>
            <h2 className={styles.modalTitle}>Додади во Распоред</h2>
            <form onSubmit={handleAddCasToRaspored}>
              <div className={styles.inputGroup}>
                <label>Избери час од библиотека:</label>
                <select
                  required
                  value={selectedCasId}
                  onChange={(e) => setSelectedCasId(e.target.value)}
                >
                  <option value="">-- Избери --</option>
                  {siteCasovi.map((cas) => (
                    <option key={cas.id} value={cas.id}>
                      {cas.denVo_Nedelata}: {cas.ime} ({cas.reden_cas}. час)
                    </option>
                  ))}
                </select>
              </div>
              <div className={styles.modalActions}>
                <button
                  type="button"
                  className={styles.cancelBtn}
                  onClick={() => setShowAddToRasporedModal(false)}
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

export default AdminPanelRasporedView;
