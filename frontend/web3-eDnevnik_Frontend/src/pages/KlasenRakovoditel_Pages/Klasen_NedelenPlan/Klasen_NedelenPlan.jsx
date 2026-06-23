import React, { useState, useEffect } from "react";
import axios from "axios";
import { useParams, useNavigate, Link } from "react-router-dom";
import styles from "./Klasen_NedelenPlanStyles.module.css";
import NavbarKlasen from "../../../components/navbarKlasen/NavbarKlasen.jsx";

const Klasen_NedelenPlan = () => {
  const { classId } = useParams();

  const navigate = useNavigate();
  const [plan, setPlan] = useState(null);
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
      const [resPlan, resClass] = await Promise.all([
        axios.get(`http://localhost:8080/api/klas/${classId}/nedelenPlan`, {
          withCredentials: true,
        }),
        axios.get(`http://localhost:8080/api/klas/${classId}`, {
          withCredentials: true,
        }),
      ]);
      setPlan(resPlan.data);
      console.log(resPlan.data);
      setClassDetails(resClass.data);
    } catch (err) {
      console.error("Грешка при вчитување:", err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    if (classId) fetchAllData();
  }, [classId]);

  if (loading)
    return (
      <div className={styles.wrapper}>
        <NavbarKlasen />
        <div className={styles.loaderContainer}>
          <h2>Вчитување на неделниот план...</h2>
        </div>
      </div>
    );

  return (
    <div className={styles.wrapper}>
      <NavbarKlasen />
      <div className={styles.contentContainer}>
        <div className={styles.headerRow}>
          <div className="bg-success d-flex flex-row justify-content-flex-start">
            <a
              href="/dashboard"
              className="text-white m-3 fs-5 text-decoration-none"
            >
              Соопштенија
            </a>
            <Link
              to={`/klasenRakovoditelDashboard/${classId}/weeklyPlan`}
              className="text-white m-3 fs-5"
            >
              Види неделни активности
            </Link>
            <Link
              to={`/klasenRakovoditelDashboard/${classId}/raspored`}
              className="text-white m-3 fs-5 text-decoration-none"
            >
              Види распоред
            </Link>
          </div>
          <h1 className="text-center m-3">
            Клас {classDetails?.oddelenie}-{classDetails?.paralelka} — Неделни
            активности
          </h1>
          <Link
            className="btn btn-primary m-3"
            to={`/klasenRakovoditelDashboard/${classId}/addActivity`}
          >
            Креирај неделна активност
          </Link>
        </div>

        <div className="float-left">
          <span className={styles.dateRange}>
            Период: <strong>{plan?.datumOd}</strong> до{" "}
            <strong>{plan?.datumDo}</strong>
          </span>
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
                    const активностиЗаДенот = plan?.timetable?.[day.key] || [];
                    const активност = активностиЗаДенот[index];

                    return (
                      <td key={day.key} className={styles.tableCell}>
                        {активност ? (
                          <div className={styles.activityCard}>
                            <div className={styles.subjectName}>
                              {активност.naslov}
                            </div>
                            <div className={styles.subjectOpis}>
                              {активност.opis}
                            </div>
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

export default Klasen_NedelenPlan;
