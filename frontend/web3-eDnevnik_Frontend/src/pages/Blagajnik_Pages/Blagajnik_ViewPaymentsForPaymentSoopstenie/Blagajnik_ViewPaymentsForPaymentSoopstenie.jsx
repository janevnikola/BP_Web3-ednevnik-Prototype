import { useParams } from "react-router-dom";
import NavbarBlagajnik from "../../../components/nav/NavbarBlagajnik/NavbarBlagajnik";
import { useEffect, useState } from "react";
import axios from "axios";

const Blagajnik_ViewPaymentsForPaymentSoopstenie = () => {
  const { paymentSoopstenieId } = useParams();
  const [paymentsForSoopstenie, setPaymentsForSoopstenie] = useState([]);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    const fetchInitialData = async () => {
      try {
        setLoading(true);
        const resPaymentsForSoopstenie = await axios.get(
          `http://localhost:8080/api/payments/notice/${paymentSoopstenieId}`,
          { withCredentials: true }
        );

        setPaymentsForSoopstenie(resPaymentsForSoopstenie.data);
      } catch (err) {
        console.log(`error withing fetching initial data ${err}`);
      } finally {
        setLoading(false);
      }
    };
    fetchInitialData();
  }, [paymentSoopstenieId]);
  return (
    <>
      <NavbarBlagajnik />
      {console.log(paymentSoopstenieId)}
      {console.log(`payments for soopstenie id: ${paymentsForSoopstenie}`)}
      <div className="container-fluid">
        <h1 className="text-center">
          Плаќања за соопштението {paymentSoopstenieId}
        </h1>
        <table className="table table-stripped">
          <thead>
            <tr>
              <th scope="col">#</th>
              <th scope="col">Креирано на</th>
              <th scope="col">Платено на</th>
              <th scope="col">Статус</th>
              <th scope="col">Износ - Валута</th>
              <th scope="col">TX Hash</th>
              <th scope="col">Платено од</th>
            </tr>
          </thead>
          <tbody>
            {paymentsForSoopstenie.length > 0 ? (
              paymentsForSoopstenie.map((p, index) => (
                <tr key={p.id}>
                  <th scope="row">{index + 1}</th>
                  <td>{p.createdAt}</td>
                  <td>{p.platenoNa}</td>
                  <td>{p.status}</td>
                  <td>
                    {Number(p.iznos).toFixed(18)} - {p.valuta}
                  </td>
                  <td>{p.txHash}</td>
                  <td>
                    {" "}
                    {p.imeRoditel} {p.prezimeRoditel}
                  </td>
                </tr>
              ))
            ) : (
              <tr>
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
    </>
  );
};

export default Blagajnik_ViewPaymentsForPaymentSoopstenie;
