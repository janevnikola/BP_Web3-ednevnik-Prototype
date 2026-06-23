import Navbar from "../../../components/nav/Navbar";
import React, { useState, useEffect } from "react";
import axios from "axios";
import { useParams } from "react-router-dom";
const Direktor_AdminViewInfoStudent = () => {
  const [studentInfo, setStudentInfo] = useState(null);
  const { studentId } = useParams();
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [staratelInfo, setStaratelInfo] = useState(null);
  const [direktorAdminInfo, setDirektorAdminInfo] = useState(null);
  useEffect(() => {
    const fetchData = async () => {
      try {
        setLoading(true);
        const resStudentInfo = await axios.get(
          `http://localhost:8080/api/users/ucenici/${studentId}`,
          {
            withCredentials: true,
          }
        );
        const student = resStudentInfo.data;
        setStudentInfo(student);
        const [resStaratel, resDirektorAdmin] = await Promise.all([
          axios.get(
            `http://localhost:8080/api/users/roditeli/${student.staratelId}`,
            { withCredentials: true }
          ),
          axios.get(
            `http://localhost:8080/api/users/admins/directorAdmins/${student.kreiranOdId}`,
            { withCredentials: true }
          ),
        ]);
        setStaratelInfo(resStaratel.data);
        setDirektorAdminInfo(resDirektorAdmin.data);
      } catch (err) {
        setError("Грешка при вчитување");
        console.error(err);
      } finally {
        setLoading(false);
      }
    };
    if (studentId) fetchData();
  }, [studentId]);

  if (loading) return <div>Вчитување...</div>;

  if (error) return <div>{error}</div>;
  return (
    <>
      <Navbar />
      <div className="container">
        <p className="text-center fs-3">
          {" "}
          Информации за студентот{" "}
          <span className="fw-bold">
            {studentInfo.ime} {studentInfo.prezime}
          </span>
        </p>
        <table className="table table-hover">
          <tbody>
            <tr>
              <td scope="col">Е-пошта</td>
              <td scope="col">{studentInfo.e_posta}</td>
            </tr>
            <tr>
              <td scope="col">Пол</td>
              <td scope="col">{studentInfo.pol}</td>
            </tr>
            <tr>
              <td scope="col">Адреса на живеење</td>
              <td scope="col">{studentInfo.adresa}</td>
            </tr>
            <tr>
              <td scope="col">Место на раѓање</td>
              <td scope="col">{studentInfo.mestoNaRagjanje}</td>
            </tr>
            <tr>
              <td scope="col">Мобилен телефон</td>
              <td scope="col">{studentInfo.mobilenTelefon}</td>
            </tr>
            <tr>
              <td scope="col">Датум на раѓање</td>
              <td scope="col">{studentInfo.datumNaRagjanje}</td>
            </tr>
            <tr>
              <td scope="col">Старател</td>
              <td scope="col">
                {staratelInfo.ime} {staratelInfo.prezime}
              </td>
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
                {studentInfo.active ? "Активен" : "Неактивен"}
              </td>
            </tr>
          </tbody>
        </table>
      </div>
    </>
  );
};

export default Direktor_AdminViewInfoStudent;
