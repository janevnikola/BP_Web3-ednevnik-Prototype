import { useParams } from "react-router-dom";
import Navbar from "../../../components/nav/Navbar";
import { useEffect, useState } from "react";
import axios from "axios";

const DirektorAdmin_PaymentsForPaymentAnnoucement = () => {
  const { paymentAnnoucementId } = useParams();
  const [payments, setPayments] = useState([]);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    const fetchData = async () => {
      try {
        setLoading(true);
        const resPayments = await axios.get(
          `http://localhost:8080/api/payments/notice/${paymentAnnoucementId}`,
          { withCredentials: true }
        );

        setPayments(resPayments.data);
      } catch (err) {
        console.log("error while fetching payments");
        console.log(err);
      } finally {
        setLoading(false);
      }
    };
    fetchData();
  }, [paymentAnnoucementId]);
  return (
    <>
      <Navbar />

      <table className="table stripped">
        <thead>
          <tr>
            <th scope="col">Статус</th>
            <th scope="col">Tx hash</th>
            <th scope="col">Износ</th>
            <th scope="col">Платено на</th>
            <th scope="col">Платено од</th>
            <th scope="col">Креирано на</th>
          </tr>
        </thead>
        <tbody>
          {payments && payments.length > 0 ? (
            payments.map((p) => (
              <tr key={p.id}>
                <td>{p.status}</td>
                <td>{p.txHash}</td>
                <td>
                  {Number(p.iznos).toFixed(18)} - {p.valuta}
                </td>
                <td>{p.platenoNa}</td>
                <td>
                  {p.imeRoditel} {p.prezimeRoditel}
                </td>
                <td>{p.createdAt}</td>
              </tr>
            ))
          ) : (
            <tr>
              <td className="col-1">Нема</td>
            </tr>
          )}
        </tbody>
      </table>
    </>
  );
};

export default DirektorAdmin_PaymentsForPaymentAnnoucement;
