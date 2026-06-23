import Navbar from "../../../../components/nav/Navbar.jsx";
import React, { useState, useEffect } from "react";
import axios from "axios";
import { useParams } from "react-router-dom";
const Direktor_ViewRoditelInfo = () => {
  const [parentInfo, setParentInfo] = useState(null);
  const { roditelId } = useParams();
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const [direktorAdminInfo, setDirektorAdminInfo] = useState(null);
  useEffect(() => {
    const fetchData = async () => {
      try {
        setLoading(true);
        const resRoditelInfo = await axios.get(
          `http://localhost:8080/api/users/roditeli/${roditelId}`,
          {
            withCredentials: true,
          }
        );
        const roditel = resRoditelInfo.data;
        setParentInfo(roditel);
        const resDirektorAdmin = await axios.get(
          `http://localhost:8080/api/users/admins/directorAdmins/${roditel.kreiranOdId}`,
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
    if (roditelId) fetchData();
  }, [roditelId]);

  if (loading) return <div>Вчитување...</div>;

  if (error) return <div>{error}</div>;

  return (
    <>
      <Navbar />
      <div className="container">
        <p className="text-center fs-3">
          {" "}
          Информации за родителот{" "}
          <span className="fw-bold">
            {parentInfo.ime} {parentInfo.prezime}
          </span>
        </p>
        <table className="table table-hover">
          <tbody>
            <tr>
              <td scope="col">Е-пошта</td>
              <td scope="col">{parentInfo.e_posta}</td>
            </tr>
            <tr>
              <td scope="col">Пол</td>
              <td scope="col">{parentInfo.pol}</td>
            </tr>
            <tr>
              <td scope="col">Адреса на живеење</td>
              <td scope="col">{parentInfo.adresa}</td>
            </tr>
            <tr>
              <td scope="col">Metamusk адреса</td>
              <td scope="col">{parentInfo.metamusk_adresa}</td>
            </tr>

            <tr>
              <td scope="col">Креиран од</td>
              <td scope="col">
                {direktorAdminInfo.ime} {direktorAdminInfo.prezime}
              </td>
            </tr>
            <tr>
              <td scope="col">Активен ?</td>
              <td scope="col">{parentInfo.active ? "Активен" : "Неактивен"}</td>
            </tr>
          </tbody>
        </table>
      </div>
    </>
  );
};

export default Direktor_ViewRoditelInfo;
