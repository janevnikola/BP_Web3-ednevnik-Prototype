import React, { useState, useEffect } from "react";
import axios from "axios";
import { useParams, useNavigate } from "react-router-dom";

import NavbarKlasen from "../../../components/navbarKlasen/NavbarKlasen.jsx";

const PredmetenNastavnik_ViewOcenkiZaStudent = () => {
  const { studentId } = useParams();
  const { classId } = useParams();
  const navigate = useNavigate();
  const [data, setData] = useState(null);
  const [loading, setLoading] = useState(true);
  const [teachersMap, setTeachersMap] = useState({});

  useEffect(() => {
    const fetchFullData = async () => {
      try {
        setLoading(true);
        const response = await axios.get(
          `http://localhost:8080/api/users/ucenici/${studentId}/ocenki`,
          { withCredentials: true }
        );

        const gradesData = response.data;

        if (!gradesData || !gradesData.predmeti) {
          setData(gradesData);
          setLoading(false);
          return;
        }

        setData(gradesData);

        const teacherIds = new Set();

        gradesData.predmeti.forEach((predmet) => {
          (predmet.usniOcenki || []).forEach((o) =>
            teacherIds.add(o.vnesena_Od)
          );
          (predmet.pismeniOcenki || []).forEach((o) =>
            teacherIds.add(o.vnesena_Od)
          );
          (predmet.krajniOcenki || []).forEach((o) =>
            teacherIds.add(o.vnesena_Od)
          );
        });

        const teacherMap = {};
        await Promise.all(
          Array.from(teacherIds).map(async (tId) => {
            if (!tId) return;
            try {
              const tRes = await axios.get(
                `http://localhost:8080/api/users/nastavnici/${tId}`,
                { withCredentials: true }
              );
              teacherMap[tId] = `${tRes.data.ime} ${tRes.data.prezime}`;
            } catch (e) {
              console.warn(`Наставникот со ID ${tId} не е најден.`);
              teacherMap[tId] = "Непознат наставник";
            }
          })
        );

        setTeachersMap(teacherMap);
      } catch (err) {
        console.error("Грешка при вчитување на податоците:", err);
      } finally {
        setLoading(false);
      }
    };

    if (studentId) fetchFullData();
  }, [studentId]);

  if (loading) return <div className="container">Вчитување...</div>;
  if (!data)
    return <div className="container">Нема податоци за овој ученик.</div>;

  const handleVnesiUsnaOcenka = () => {
    navigate(
      `/predmetenNastavnikDashboard/klas/${classId}/student/${studentId}/grades/insertUsnaOcenka`
    );
  };

  const handleVnesiPismenaOcenka = () => {
    navigate(
      `/predmetenNastavnikDashboard/klas/${classId}/student/${studentId}/grades/insertPismenaOcenka`
    );
  };
  const handleVnesiKrajnaOcenka = () => {
    navigate(
      `/predmetenNastavnikDashboard/klas/${classId}/student/${studentId}/grades/insertKrajnaOcenka`
    );
  };

  return (
    <>
      <NavbarKlasen />
      {console.log(classId)}
      <div className="container">
        <div className="container">
          <div className="container">
            <h1>
              Оценки за {data.ime} {data.prezime}
            </h1>
          </div>
          <div className="container d-flex flex-row justify-content-between">
            <nav className="navbar navbar-expand-lg ">
              <span className="nav-item active">Сите оценки</span>
              <button
                className="nav-item btn btn-primary"
                onClick={handleVnesiUsnaOcenka}
              >
                Внеси усна оценка
              </button>
              <button
                className="nav-item btn btn-primary"
                onClick={handleVnesiPismenaOcenka}
              >
                Внеси писмена оценка
              </button>
              <button
                className="nav-item btn btn-primary"
                onClick={handleVnesiKrajnaOcenka}
              >
                Внеси крајна оценка
              </button>
            </nav>
          </div>

          {data.predmeti.map((predmet) => (
            <div
              key={predmet.predmetId}
              className="bg-secondary p-3 mb-5 rounded"
            >
              <h2 className="text-white text-center fw-bold">
                Предмет: {predmet.predmetIme}
              </h2>

              <div>
                <h3 className="text-center text-white">Усни оценки</h3>
                <table className="table">
                  <thead className="table-dark">
                    <tr>
                      <th scope="col">#</th>
                      <th scope="col">Оценка</th>
                      <th scope="col">датум</th>
                      <th scope="col">Забелешка</th>
                      <th scope="col">Тема</th>
                      <th scope="col">Освоени поени/Мах поени</th>
                      <th scope="col">вид</th>
                      <th scope="col">Внесена од</th>
                    </tr>
                  </thead>
                  <tbody>
                    {predmet.usniOcenki.length > 0 ? (
                      predmet.usniOcenki.map((o, index) => (
                        <tr key={o.id}>
                          <th scope="row">{index + 1}</th>
                          <td>{o.ocenka}</td>
                          <td>{o.datum}</td>
                          <td>{o.zabeleska}</td>
                          <td>{o.tema}</td>
                          <td>
                            {o.osvoeni_poeni}/{o.max_poeni}
                          </td>
                          <td>{o.vid_isprasuvanje}</td>
                          <td>{teachersMap[o.vnesena_Od]}</td>
                        </tr>
                      ))
                    ) : (
                      <tr>
                        <td scope="row">/</td>
                        <td>/</td>
                        <td>/</td>
                        <td>/</td>
                        <td>/</td>
                        <td>/</td>
                        <td>/</td>
                        <td>/</td>
                      </tr>
                    )}
                  </tbody>
                </table>
              </div>

              <div>
                <h3 className="text-white text-center">Писмени оценки</h3>
                <table className="table">
                  <thead className="table-dark">
                    <tr>
                      <th scope="col">#</th>
                      <th scope="col">Оценка</th>
                      <th scope="col">датум</th>
                      <th scope="col">Забелешка</th>
                      <th scope="col">Тема</th>
                      <th scope="col">Освоени поени/Мах поени</th>
                      <th scope="col">вид</th>
                      <th scope="col">Внесена од</th>
                    </tr>
                  </thead>
                  <tbody>
                    {predmet.pismeniOcenki.length > 0 ? (
                      predmet.pismeniOcenki.map((o, index) => (
                        <tr key={o.id}>
                          <th scope="row">{index + 1}</th>
                          <td>{o.ocenka}</td>
                          <td>{o.datum}</td>
                          <td>{o.zabeleska}</td>
                          <td>{o.tema}</td>
                          <td>
                            {o.osvoeni_poeni}/{o.max_poeni}
                          </td>
                          <td>{o.vid}</td>
                          <td>{teachersMap[o.vnesena_Od]}</td>
                        </tr>
                      ))
                    ) : (
                      <tr>
                        <th scope="row">/</th>
                        <td>/</td>
                        <td>/</td>
                        <td>/</td>
                        <td>/</td>
                        <td>/</td>
                        <td>/</td>
                        <td>/</td>
                      </tr>
                    )}
                  </tbody>
                </table>
              </div>

              <div>
                <h3 className="text-white text-center">Крајни Оценки</h3>
                <table className="table">
                  <thead className="table-dark">
                    <tr>
                      <th scope="col">#</th>
                      <th scope="col">Оценка</th>
                      <th scope="col">датум</th>
                      <th scope="col">Забелешка</th>
                      <th scope="col">вид</th>
                      <th scope="col">Внесена од</th>
                    </tr>
                  </thead>
                  <tbody>
                    {predmet.krajniOcenki.length > 0 ? (
                      predmet.krajniOcenki.map((o, index) => (
                        <tr key={o.id}>
                          <th scope="row">{index + 1}</th>
                          <td>{o.ocenka}</td>
                          <td>{o.datum}</td>
                          <td>{o.zabeleska}</td>
                          <td>{o.tip}</td>
                          <td>{teachersMap[o.vnesena_Od]}</td>
                        </tr>
                      ))
                    ) : (
                      <tr>
                        <th scope="row">/</th>
                        <td>/</td>
                        <td>/</td>
                        <td>/</td>
                        <td>/</td>
                        <td>/</td>
                      </tr>
                    )}
                  </tbody>
                </table>
              </div>
            </div>
          ))}
        </div>
      </div>
    </>
  );
};

export default PredmetenNastavnik_ViewOcenkiZaStudent;
