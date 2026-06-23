import React, { useState, useEffect } from "react";
import axios from "axios";
import { useParams, useNavigate, Link } from "react-router-dom";
import styles from "./Roditel_ViewRasporedStyles.module.css";
import NavbarRoditelAndBlagajnik from "../../../components/NavbarRoditel/NavbarRoditel.jsx";

const Roditel_ViewRaspored = () => {
  const { classId } = useParams();
  const navigate = useNavigate();
  const [raspored, setRaspored] = useState(null);
  const [classDetails, setClassDetails] = useState(null);
  const [loading, setLoading] = useState(true);

  const daysMapping = [
    { label: "Понеделник", key: "Ponedelnik" },
    { label: "Вторник", key: "Vtornik" },
    { label: "Среда", key: "Sreda" },
    { label: "Четврток", key: "Cetvrtok" },
    { label: "Петок", key: "Petok" },
    { label: "Сабота", key: "Sabota" },
  ];

  const nastavniCasovi = [1, 2, 3, 4, 5, 6, 7, 8];

  const fetchAllData = async () => {
    try {
      setLoading(true);
      const [resRaspored, resClass] = await Promise.all([
        axios.get(`http://localhost:8080/api/klas/${classId}/raspored`, {
          withCredentials: true,
        }),
        axios.get(`http://localhost:8080/api/klas/${classId}`, {
          withCredentials: true,
        }),
      ]);

      setClassDetails(resClass.data);

      setRaspored(resRaspored.data);
    } catch (err) {
      console.error("Грешка при вчитување:", err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    if (classId) fetchAllData();
  }, [classId]);

  console.log(raspored);
  if (loading)
    return (
      <div className={styles.wrapper}>
        <NavbarRoditelAndBlagajnik />
        <div className={styles.loaderContainer}>
          <h2>Вчитување на Распоредот план...</h2>
        </div>
      </div>
    );

  return (
    <div className={styles.wrapper}>
      <NavbarRoditelAndBlagajnik />
      <div className={styles.contentContainer}>
        <div className={styles.headerRow}>
          <div className="container m-3 mx-auto bg-success text-white d-flex flex-row justify-content-between">
            <Link
              className="fs-4 text-white text-decoration-none  p-3"
              to={`/roditelDashboard`}
            >
              Неделен план
            </Link>
            <Link
              className="fs-4 text-white text-decoration-none  p-3"
              to={`/roditelDashboard/${classDetails.id}/weeklyPlan`}
            >
              Неделен план
            </Link>
            <Link
              className="fs-4 text-white text-decoration-underline  p-3"
              to={`/roditelDashboard/${classDetails.id}/raspored`}
            >
              Распоред
            </Link>
          </div>
          <h1 className={styles.title}>
            Клас {classDetails?.oddelenie}-{classDetails?.paralelka} — Распоред
          </h1>
        </div>

        <div className={styles.tableWrapper}>
          <table className={styles.weeklyTable}>
            <thead>
              <tr>
                <th className={styles.hourCol}>Час</th>
                {daysMapping.map((day) => (
                  <th key={day.key} className={styles.dayHeader}>
                    {day.label}
                  </th>
                ))}
              </tr>
            </thead>
            <tbody>
              {nastavniCasovi.map((casBroj, index) => (
                <tr key={casBroj}>
                  <td className={styles.hourCell}>{casBroj}</td>
                  {daysMapping.map((day) => {
                    const casZaDenot = raspored?.timetable?.[day.key] || [];
                    const cas = casZaDenot[index];

                    return (
                      <td key={day.key} className={styles.tableCell}>
                        {cas ? (
                          <div className={styles.activityCard}>
                            <div className={styles.subjectName}>{cas.ime}</div>
                          </div>
                        ) : (
                          <div className={styles.emptyCell}>—</div>
                        )}
                      </td>
                    );
                  })}
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </div>
    </div>
  );
};

export default Roditel_ViewRaspored;
