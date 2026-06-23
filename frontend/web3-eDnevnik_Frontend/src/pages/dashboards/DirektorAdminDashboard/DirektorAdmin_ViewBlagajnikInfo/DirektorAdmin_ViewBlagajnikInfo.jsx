import Navbar from "../../../../components/nav/Navbar.jsx";
import React, { useState, useEffect } from "react";
import axios from "axios";
import { useParams } from "react-router-dom";
const DirektorAdmin_ViewBlagajnikInfo = () => {
  const [blagajnikInfo, setBlagajnikInfo] = useState(null);
  const { blagajnikId } = useParams();
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const [direktorAdminInfo, setDirektorAdminInfo] = useState(null);
  useEffect(() => {
    const fetchData = async () => {
      try {
        setLoading(true);
        const resBlagajnikInfo = await axios.get(
          `http://localhost:8080/api/users/blagajnici/${blagajnikId}`,
          {
            withCredentials: true,
          }
        );
        const blagajnik = resBlagajnikInfo.data;
        setBlagajnikInfo(blagajnik);
        const resDirektorAdmin = await axios.get(
          `http://localhost:8080/api/users/admins/directorAdmins/${blagajnik.kreiranOdId}`,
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
    if (blagajnikId) fetchData();
  }, [blagajnikId]);

  if (loading) return <div>Вчитување...</div>;

  if (error) return <div>{error}</div>;

  return (
    <>
      <Navbar />
      <div className="container">
        <p className="text-center fs-3">
          {" "}
          Информации за Благајникот{" "}
          <span className="fw-bold">
            {blagajnikInfo.ime} {blagajnikInfo.prezime}
          </span>
        </p>
        <table className="table table-hover">
          <tbody>
            <tr>
              <td scope="col">Е-пошта</td>
              <td scope="col">{blagajnikInfo.e_posta}</td>
            </tr>
            <tr>
              <td scope="col">Пол</td>
              <td scope="col">{blagajnikInfo.pol}</td>
            </tr>
            <tr>
              <td scope="col">Адреса на живеење</td>
              <td scope="col">{blagajnikInfo.adresa}</td>
            </tr>
            <tr>
              <td scope="col">Metamusk адреса</td>
              <td scope="col">{blagajnikInfo.metamusk_adresa}</td>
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
                {blagajnikInfo.active ? "Активен" : "Неактивен"}
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </>
  );
};

export default DirektorAdmin_ViewBlagajnikInfo;
