import { useState, useEffect } from "react";
import { useParams, Link, useNavigate } from "react-router-dom";
import NavbarKlasen from "../../../components/navbarKlasen/NavbarKlasen";

import axios from "axios";

const PredmetenNastavnik_CreatePismenaOcenka = () => {
  const navigate = useNavigate();
  const { studentId } = useParams();
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);
  const [teacherId, setTeacherId] = useState("");
  const { classId } = useParams();
  const [studentInfo, setStudentInfo] = useState("");
  const [predmeti, setPredmeti] = useState([]);
  const [aktivnosti, setAktivnosti] = useState([]);
  const [selectedAktivnostId, setSelectedAktivnostId] = useState("");
  const [nedelenPlan, setNedelenPlan] = useState([]);
  const [formData, setFormData] = useState({
    ocenka: "",
    datum: "",
    zabeleska: "",
    vnesena_Od: teacherId,
    dobienaZaUcenikot_Id: studentId,
    eZaPredmetot_Id: predmeti.id,
    zaAktivnosta_id: "",
    tema: "",
    osvoeni_poeni: "",
    max_poeni: "",
    vid: "",
  });

  useEffect(() => {
    const fetchInitialData = async () => {
      try {
        setLoading(true);

        const [resMe, resStudent] = await Promise.all([
          axios.get("http://localhost:8080/api/auth/me", {
            withCredentials: true,
          }),
          axios.get(`http://localhost:8080/api/users/ucenici/${studentId}`, {
            withCredentials: true,
          }),
        ]);

        const tId = resMe.data.id;

        setTeacherId(tId);
        setStudentInfo(resStudent.data);
        setFormData((prev) => ({
          ...prev,
          vnesena_Od: tId,
        }));

        const resPredmeti = await axios.get(
          `http://localhost:8080/api/klas/${classId}/predmeti`,
          { withCredentials: true }
        );

        setPredmeti(resPredmeti.data);
        const resNedelenPlan = await axios.get(
          `http://localhost:8080/api/klas/${classId}/nedelenPlan`,
          { withCredentials: true }
        );

        setNedelenPlan(resNedelenPlan.data);
        setAktivnosti(
          Object.entries(resNedelenPlan.data.timetable).flatMap(
            ([den, aktivnosti]) =>
              aktivnosti.map((a) => ({
                ...a,
                den,
              }))
          )
        );
        console.log(resNedelenPlan.data);
      } catch (err) {
        console.error("Грешка при вчитување на податоците:", err);
        setError(
          "Неуспешно вчитување на податоците за наставникот кој е логиран."
        );
      } finally {
        setLoading(false);
      }
    };
    fetchInitialData();
  }, []);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError("");

    try {
      const response = await axios.post(
        `http://localhost:8080/api/users/ucenici/${studentId}/enterPismenaOcenka`,
        formData,
        {
          withCredentials: true,
          headers: { "Content-Type": "application/json" },
        }
      );

      if (response.status === 200 || response.status === 201) {
        alert("Успешно е креирана писмена оценка за ученикот ");
        navigate(
          `/predmetenNastavnikDashboard/klas/${classId}/student/${studentId}/grades`
        );
      }
    } catch (err) {
      console.error("Грешка при POST:", err.response?.data);
      const serverMsg = err.response?.data?.message || "Полињата се грешка";
      setError(serverMsg);
    }
  };

  if (loading)
    return (
      <div style={{ padding: "50px", textAlign: "center" }}>
        <NavbarKlasen />
        <h2>Вчитување на податоците...</h2>
      </div>
    );
  const handleChange = (e) => {
    const { name, value } = e.target;

    if (name === "predmetId") {
      setFormData((prev) => ({
        ...prev,
        eZaPredmetot_Id: value,
      }));
      return;
    }

    if (name === "zaAktivnosta_id") {
      const selectedAktivnost = aktivnosti.find((a) => a.id === value);
      setSelectedAktivnostId(value);
      setFormData((prev) => ({
        ...prev,
        zaAktivnosta_id: value,
        tema: selectedAktivnost ? selectedAktivnost.naslov : "",
      }));
      return;
    }

    setFormData((prev) => ({
      ...prev,
      [name]: value,
    }));
  };
  const vidoviIsprasuvanje = [
    "PISMENA_RABOTA",
    "TEST",
    "RASKAZUVANJE_LEKTIRA",
    "ESEJ",
  ];

  return (
    <>
      <NavbarKlasen />
      <div className="container-fluid">
        <nav className="navbar navbar-expand-lg bg-dark  align-items-center">
          <div className="container-fluid ">
            <div className="navbar-nav mx-auto ">
              <Link
                className="nav-link text-white"
                to="/predmetenNastavnikDashboard"
              >
                Соопштенија
              </Link>

              <Link
                className="nav-link text-white"
                to={`/predmetenNastavnikDashboard/${classId}/weeklyPlan`}
              >
                Види неделни активности
              </Link>

              <Link
                className="nav-link text-white"
                to={`/predmetenNastavnikDashboard/${classId}/raspored`}
              >
                Види распоред
              </Link>

              <Link
                className="nav-link text-white"
                to={`/predmetenNastavnikDashboard/${classId}/students`}
              >
                Студенти
              </Link>
            </div>
          </div>
        </nav>

        <div className="w-75 m-3 bg-secondary mx-auto rounded">
          <h1 className="text-center text-white">
            Внеси писмена оценка за {studentInfo.ime} {studentInfo.prezime}
          </h1>
          {console.log(`aktivnosti: ${aktivnosti}`)}

          <form onSubmit={handleSubmit}>
            <div className="row m-3 align-items-center">
              <label
                htmlFor="ocenka"
                className="col-form-label col-3 m-3 text-center text-white"
              >
                Внеси оценка од 1 до 5
              </label>
              <div className="col-8">
                <input
                  name="ocenka"
                  type="number"
                  required
                  className="form-control w-75 m-3 mx-auto"
                  placeholder="Оценката мора да биде од 1 до 5"
                  min="1"
                  max="5"
                  value={formData.ocenka}
                  onChange={handleChange}
                />
              </div>
            </div>
            <div className="row mb-3 align-items-center">
              <label
                htmlFor="datum"
                className="col-form-label col-3 m-3 text-center text-white"
              >
                Внеси датум на внесување на оценката
              </label>
              <div className="col-8">
                <input
                  name="datum"
                  type="date"
                  className="form-control w-75 m-3 mx-auto"
                  required
                  value={formData.datum}
                  onChange={handleChange}
                />
              </div>
            </div>
            <div className="row mb-3 align-items-center">
              <label
                htmlFor="zabeleska"
                className="col-3 col-form-label m-3 text-white"
              >
                забелешка
              </label>
              <textarea
                name="zabeleska"
                value={formData.zabeleska}
                required
                placeholder="Внесете забелешка за оценката доколку ја имате"
                onChange={handleChange}
                className="form-control w-75 mx-auto"
                style={{ minHeight: "200px", resize: "horizontal" }}
              />
            </div>
            <div className="row mb-3 align-items-center">
              <label className="form-label m-3 col-3 text-center text-white">
                Избери Предмет
              </label>
              <div className="col-8">
                <select
                  name="predmetId"
                  value={formData.eZaPredmetot_Id} //treba nekako da se zeme id?
                  required
                  onChange={handleChange}
                  className="form-control w-75 mx-auto"
                >
                  <option value="">-- Избери предмет --</option>
                  {predmeti.map((n) => (
                    <option key={n.id} value={n.id}>
                      {n.ime} {n.fond_casovi}
                    </option>
                  ))}
                </select>
              </div>
            </div>

            <div className="row mb-3 align-items-center">
              <label className="form-label text-center p-3 col-3 text-white">
                Избери активност?
              </label>
              <div className="col-9">
                <select
                  name="zaAktivnosta_id"
                  value={formData.zaAktivnosta_id}
                  required
                  onChange={handleChange}
                  className="form-control w-75 m-3 mx-auto"
                >
                  <option value="">-- Избери активност --</option>
                  {aktivnosti.map((n) => {
                    const predmet = predmeti.find((p) => p.id === n.predmetId);
                    return (
                      <option key={n.id} value={n.id}>
                        Активност: {n.naslov} - Ден: {n.den} - Предмет:{" "}
                        {predmet ? predmet.ime : "непознато име"}
                      </option>
                    );
                  })}
                </select>
              </div>
            </div>
            <div className="row align-items-center mb-3">
              <label
                htmlFor="osvoeni_poeni"
                className="form-label col-3 p-3 text-center text-white"
              >
                Внеси освоени поени за ученикот од 1 до 100
              </label>
              <div className="col-9">
                <input
                  name="osvoeni_poeni"
                  type="number"
                  required
                  className="form-control w-75 mx-auto"
                  min="1"
                  max="100"
                  value={formData.osvoeni_poeni}
                  onChange={handleChange}
                />
              </div>
            </div>
            <div className="row mb-3 align-items-center">
              <label
                htmlFor="max_poeni"
                className="text-white col-3 p-3 text-center form-label"
              >
                Внеси максимум поени што може да се освојат од 1 до 100
              </label>
              <div className="col-9">
                <input
                  name="max_poeni"
                  type="number"
                  required
                  className="form-control m-3 w-75 mx-auto"
                  min="1"
                  max="100"
                  value={formData.max_poeni}
                  onChange={handleChange}
                />
              </div>
            </div>
            <div className="row mb-3 align-items-center">
              <label
                htmlFor="vid"
                className="form-label col-3  p-3 text-center text-white"
              >
                Избери вид на усно испрашување
              </label>
              <div className="col-9">
                <select
                  name="vid"
                  value={formData.vid}
                  required
                  onChange={handleChange}
                  className="form-control m-3  w-75 mx-auto"
                >
                  <option value="">-- Избери вид писмено испрашување --</option>
                  {vidoviIsprasuvanje.map((n) => (
                    <option key={n} value={n}>
                      {n}
                    </option>
                  ))}
                </select>
              </div>
            </div>
            <div className="text-center">
              <button className="btn btn-primary m-3 " type="submit">
                Внеси писмена оценка
              </button>
              <a className="btn btn-danger m-3">Откажи</a>
            </div>
          </form>
        </div>
      </div>
    </>
  );
};

export default PredmetenNastavnik_CreatePismenaOcenka;
