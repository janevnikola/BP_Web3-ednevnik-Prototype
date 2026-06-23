import Navbar from "../../../../components/nav/Navbar.jsx";
import React, { useState, useEffect } from "react";
import axios from "axios";
import { useParams } from "react-router-dom";
const DirektorAdmin_ViewKlasenRakovoditelInfo = () => {
  const [klasenRakovoditelInfo, setKlasenRakovoditelInfo] = useState(null);
  const { klasenRakovoditelId } = useParams();
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  const [direktorAdminInfo, setDirektorAdminInfo] = useState(null);
  useEffect(() => {
    const fetchData = async () => {
      try {
        setLoading(true);
        const resKlasenRakovoditelInfo = await axios.get(
          `http://localhost:8080/api/users/nastavnici/klasniRakovoditeli/${klasenRakovoditelId}`,
          {
            withCredentials: true,
          }
        );
        const klasenRakovoditel = resKlasenRakovoditelInfo.data;
        setKlasenRakovoditelInfo(klasenRakovoditel);
        const resDirektorAdmin = await axios.get(
          `http://localhost:8080/api/users/admins/directorAdmins/${klasenRakovoditel.kreiranOd_Id}`,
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
    if (klasenRakovoditelId) fetchData();
  }, [klasenRakovoditelId]);

  if (loading) return <div>Вчитување...</div>;

  if (error) return <div>{error}</div>;

  console.log(klasenRakovoditelInfo);
  return (
    <>
      <Navbar />
      <div className="container">
        <p className="text-center fs-3">
          {" "}
          Информации за Класниот раководител{" "}
          <span className="fw-bold">
            {klasenRakovoditelInfo.ime} {klasenRakovoditelInfo.prezime}
          </span>
        </p>
        <table className="table table-hover">
          <tbody>
            <tr>
              <td scope="col">Е-пошта</td>
              <td scope="col">{klasenRakovoditelInfo.e_posta}</td>
            </tr>
            <tr>
              <td scope="col">Пол</td>
              <td scope="col">{klasenRakovoditelInfo.pol}</td>
            </tr>
            <tr>
              <td scope="col">Адреса на живеење</td>
              <td scope="col">{klasenRakovoditelInfo.adresa}</td>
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
                {klasenRakovoditelInfo.active ? "Активен" : "Неактивен"}
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </>
  );
};

export default DirektorAdmin_ViewKlasenRakovoditelInfo;
