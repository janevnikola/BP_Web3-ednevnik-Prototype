import Navbar from "../../../../components/nav/Navbar.jsx";
import React, { useState, useEffect } from "react";
import axios from "axios";
import { useParams } from "react-router-dom";
const DirektorAdmin_ViewPredmetenNastavnikInfo = () => {
  const [predmetenNastavnikInfo, setPredmetenNastavnikInfo] = useState(null);
  const { predmetenNastavnikId } = useParams();
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const [direktorAdminInfo, setDirektorAdminInfo] = useState(null);
  useEffect(() => {
    const fetchData = async () => {
      try {
        setLoading(true);
        const resPredmetenNastavnikInfo = await axios.get(
          `http://localhost:8080/api/users/nastavnici/predmetniNastavnici/${predmetenNastavnikId}`,
          {
            withCredentials: true,
          }
        );
        const predmetenNastavnik = resPredmetenNastavnikInfo.data;
        setPredmetenNastavnikInfo(predmetenNastavnik);
        const resDirektorAdmin = await axios.get(
          `http://localhost:8080/api/users/admins/directorAdmins/${predmetenNastavnik.kreiranOd_Id}`,
          { withCredentials: true }
        );

        setDirektorAdminInfo(resDirektorAdmin.data);
      } catch (err) {
        setError("Грешка при вчитување");
        console.error(err);
      } finally {
        setLoading(false);
      }
    };
    if (predmetenNastavnikId) fetchData();
  }, [predmetenNastavnikId]);

  if (loading) return <div>Вчитување...</div>;

  if (error) return <div>{error}</div>;

  console.log(predmetenNastavnikInfo);
  return (
    <>
      <Navbar />
      <div className="container">
        <p className="text-center fs-3">
          {" "}
          Информации за Предметен наставник{" "}
          <span className="fw-bold">
            {predmetenNastavnikInfo.ime} {predmetenNastavnikInfo.prezime}
          </span>
        </p>
        <table className="table table-hover">
          <tbody>
            <tr>
              <td scope="col">Е-пошта</td>
              <td scope="col">{predmetenNastavnikInfo.e_posta}</td>
            </tr>
            <tr>
              <td scope="col">Пол</td>
              <td scope="col">{predmetenNastavnikInfo.pol}</td>
            </tr>
            <tr>
              <td scope="col">Адреса на живеење</td>
              <td scope="col">{predmetenNastavnikInfo.adresa}</td>
            </tr>

            <tr>
              <td scope="col">Креиран од</td>
              <td scope="col">
                {direktorAdminInfo.ime} {direktorAdminInfo.prezime}
              </td>
            </tr>
            <tr>
              <td scope="col">Активен ?</td>
              <td scope="col">
                {predmetenNastavnikInfo.active ? "Активен" : "Неактивен"}
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </>
  );
};

export default DirektorAdmin_ViewPredmetenNastavnikInfo;
