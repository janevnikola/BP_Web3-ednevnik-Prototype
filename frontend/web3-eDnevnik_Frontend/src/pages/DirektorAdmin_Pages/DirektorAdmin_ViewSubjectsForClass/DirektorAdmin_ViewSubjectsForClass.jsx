import { useParams, Link } from "react-router-dom";

import Navbar from "../../../components/nav/Navbar";
import { useEffect, useState } from "react";

import axios from "axios";
const DirektorAdmin_ViewSubjectsForClass = () => {
  const [predmeti, setPredmeti] = useState([]);
  const { classId } = useParams();
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  const fetchData = async () => {
    setLoading(true);
    try {
      const resPredmeti = await axios.get(
        `http://localhost:8080/api/klas/${classId}/predmeti`,
        { withCredentials: true }
      );
      setPredmeti(resPredmeti.data);
    } catch (err) {
      setError(err);
      console.log(err);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchData();
  }, [classId]);
  if (loading) {
    return <div>Вчитување на предмети за класот</div>;
  }

  return (
    <>
      <Navbar />
      <div className="container">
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
        </div>
        <div className="container">
          <h1>Класот ги слуша предметите: </h1>
          {console.log(predmeti)}
          <ul>
            {predmeti.length > 0 ? (
              predmeti.map((p) => (
                <li key={p.id}>
                  {p.ime} {p.fond_casovi}
                </li>
              ))
            ) : (
              <p>Nema</p>
            )}
          </ul>
        </div>
      </div>
    </>
  );
};

export default DirektorAdmin_ViewSubjectsForClass;
