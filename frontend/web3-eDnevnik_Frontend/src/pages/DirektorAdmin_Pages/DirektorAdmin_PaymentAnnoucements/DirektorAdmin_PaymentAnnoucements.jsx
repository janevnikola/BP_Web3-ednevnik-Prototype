import { useEffect, useState } from "react";
import Navbar from "../../../components/nav/Navbar";
import axios from "axios";
import { Link } from "react-router-dom";
import dayjs from "dayjs";

const DirektorAdmin_PaymentAnnoucements = () => {
  const [paymentAnnoucements, setPaymentAnnoucements] = useState([]);
  const [selectedStatus, setSelectedStatus] = useState("PENDING");
  const [blagajnikInfo, setBlagajnikInfo] = useState(null);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState(false);
  const [direktorId, setDirektorId] = useState(null);

  useEffect(() => {
    const fetchData = async () => {
      try {
        setLoading(true);
        const resPaymentAnnoucements = await axios.get(
          `http://localhost:8080/api/paymentsSoopstenija/direktorAdmin`,
          {
            params: { status: selectedStatus },
            withCredentials: true,
          }
        );
        setPaymentAnnoucements(resPaymentAnnoucements.data);
        const blagajnikId = resPaymentAnnoucements.data[0].blagajnikId;

        const resBlagajnikInfo = await axios.get(
          `http://localhost:8080/api/users/blagajnici/${blagajnikId}`,
          { withCredentials: true }
        );

        setBlagajnikInfo(resBlagajnikInfo.data);
        const resMe = await axios.get("http://localhost:8080/api/auth/me", {
          withCredentials: true,
        });
        setDirektorId(resMe.data.id);
      } catch (err) {
        setError(err);
        console.log(err);
      } finally {
        setLoading(false);
      }
    };

    fetchData();
  }, [selectedStatus]);

  if (loading) {
    return <div>loading</div>;
  }

  const handleSelectChange = (e) => {
    setSelectedStatus(e.target.value);
  };

  const handleReject = async (soopstenieId) => {
    try {
      setLoading(true);
      await axios.put(
        `http://localhost:8080/api/paymentsSoopstenija/${soopstenieId}/reject`,
        {
          direktorId: direktorId,
        },
        {
          withCredentials: true,
        }
      );
      setPaymentAnnoucements((prev) =>
        prev.map((p) =>
          p.id === soopstenieId ? { ...p, status: "REJECTED" } : p
        )
      );
    } catch (err) {
      console.log("error while rejecting");
      console.log(err);
    } finally {
      setLoading(false);
    }
  };

  const handleApprove = async (soopstenieId) => {
    try {
      setLoading(true);
      await axios.put(
        `http://localhost:8080/api/paymentsSoopstenija/${soopstenieId}/approve`,
        {
          direktorId: direktorId,
        },
        {
          withCredentials: true,
        }
      );
      setPaymentAnnoucements((prev) =>
        prev.map((p) =>
          p.id === soopstenieId ? { ...p, status: "APPROVED" } : p
        )
      );
    } catch (err) {
      console.log("error while approving");
      console.log(err);
    } finally {
      setLoading(false);
    }
  };
  return (
    <>
      <Navbar />
      <div className="container-fluid">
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
          <Link
            to="/adminDashboard/paymentAnnoucements"
            className="mx-3 text-white text-decoration-none fs-6"
          >
            Соопштенија за плаќање
          </Link>
        </div>
        <div className="container">
          <h1 className="text-center">Листа на соопштенија за плаќања</h1>
          <div className="input-group">
            <label htmlFor="custom-select">Промени го статусот</label>
            <select
              className="custom-select"
              id="custom-select"
              value={selectedStatus}
              onChange={handleSelectChange}
            >
              <option defaultValue="PENDING">PENDING</option>

              <option value="APPROVED">APPROVED</option>
              <option value="REJECTED">REJECTED</option>
            </select>
          </div>
          <div className="row">
            <h3 className="text-center">{selectedStatus} Соопштенија</h3>
            {paymentAnnoucements.length > 0 ? (
              paymentAnnoucements.map((pA) => (
                <div key={pA.id} className="row">
                  <div className="col-4">
                    <div className="card">
                      <div className="card-body">
                        <h5 className="card-title">{pA.naslov}</h5>
                        <p className="card-text">STATUS: {pA.status}</p>
                        <p>Рок за плаќање: {pA.rokZaPlakjanje}</p>
                        <p className="card-text">{pA.sodrzina}</p>
                        <p className="card-text">
                          {pA.valuta} {Number(pA.iznos).toFixed(18)}
                        </p>
                        <p>
                          Креирано на{" "}
                          {dayjs(pA.createdAt).format("HH:mm DD.MM.YYYY")}
                        </p>
                        <p>
                          Креирано од: {blagajnikInfo.ime}{" "}
                          {blagajnikInfo.prezime}
                        </p>
                        {pA.status === "PENDING" && (
                          <div className="buttons">
                            <button
                              className="btn btn-primary"
                              onClick={() => handleApprove(pA.id)}
                            >
                              Одобри
                            </button>
                            <button
                              className="btn btn-danger"
                              onClick={() => handleReject(pA.id)}
                            >
                              Одбиј
                            </button>
                          </div>
                        )}
                        {pA.status === "APPROVED" && (
                          <div>
                            <p className="badge bg-success">
                              Одобрено соопштение за плаќање
                              {console.log(
                                `direktor id in APPROVED: ${direktorId}`
                              )}
                            </p>
                            <p>
                              Одобрено од {pA.direktorIme} {pA.direktorPrezime}
                            </p>
                            <Link
                              to={`/adminDashboard/paymentAnnoucement/${pA.id}`}
                            >
                              Види плаќања
                            </Link>
                          </div>
                        )}
                        {pA.status === "REJECTED" && (
                          <div>
                            <p className="badge bg-danger">
                              Одбиено соопштение за плаќање
                              {console.log(`direktor id in REJECTED: ${pA}`)}
                            </p>
                            <p>
                              {console.log("ahahah")}
                              Одбиено од {pA.direktorIme} {pA.direktorPrezime}
                            </p>
                          </div>
                        )}
                      </div>
                    </div>
                  </div>
                </div>
              ))
            ) : (
              <div>нема Соопштенија за плаќање</div>
            )}
          </div>
        </div>
      </div>
    </>
  );
};

export default DirektorAdmin_PaymentAnnoucements;
