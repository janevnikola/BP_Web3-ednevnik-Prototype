import { BrowserRouter as Router, Routes, Route } from "react-router-dom";

//opsto
import DashboardSelector from "./pages/dashboards/DashboardSelector/DashboardSelector.jsx";
import Stats from "./components/stats/Stats.jsx";
import Login from "./pages/Login/Login.jsx";
import KlasenRakovoditelDashboardViewPage from "./pages/dashboards/Klasen_RakovoditelDashboard/KlasenRakovoditelDashboardPage.jsx";
import RoditelDashboard from "./pages/dashboards/RoditelDashboard/RoditelDashboard.jsx";
import AdminPanelDashboard from "./pages/dashboards/DirektorAdminDashboard/AdminPanelDashboard.jsx";
//direktor admin pages
import Direktor_AdminPrisustvaZaStudent from "./pages/DirektorAdmin_Pages/Direktor_AdminPrisustvaZaStudent/Direktor_AdminPrisustvaZaStudent.jsx";
import CreateUcenik from "./pages/DirektorAdmin_Pages/CreateUcenik/CreateUcenik.jsx";
import DirektorAdmin_CreatePredmet from "./pages/DirektorAdmin_Pages/DirektorAdmin_CreatePredmet/DirektorAdmin_CreatePredmet.jsx";
import CreateRoditel from "./pages/DirektorAdmin_Pages/CreateRoditel/CreateRoditel.jsx";
import CreateBlagajnik from "./pages/DirektorAdmin_Pages/CreateBlagajnik/CreateBlagajnik.jsx";
import CreateKlasenRakovoditel from "./pages/DirektorAdmin_Pages/CreateKlasenRakovoditel/CreateKlasenRakovoditel.jsx";
import CreateNastavnik from "./pages/DirektorAdmin_Pages/CreateNastavnik/CreateNastavnik.jsx";
import AdminPanelClassPage from "./pages/DirektorAdmin_Pages/AdminPanelClassPage/AdminPanelClassPage.jsx";
import CreatePredmetenNastavnik from "./pages/DirektorAdmin_Pages/CreatePredmetenNastavnik/CreatePredmetenNastavnik.jsx";
import AddKlasenRakovoditelToClass from "./pages/DirektorAdmin_Pages/AddKlasenRakovoditelToClass/AddKlasenRakovoditelToClass.jsx";
import AdminPanelNedelniAktivnostiZaKlasPage from "./pages/DirektorAdmin_Pages/AdminPanelNedelniAktivnostiZaKlasPage/AdminPanelNedelniAktivnostiZaKlasPage.jsx";
import AdminPanelNedelniAktivnosti from "./pages/DirektorAdmin_Pages/AdminPanelNedelniAktivnost&Aktivnostii/AdminPanelNedelniAktivnosti.jsx";
import AdminPanelRasporedView from "./pages/DirektorAdmin_Pages/AdminPanelRasporedView/AdminPanelRasporedView.jsx";
import AdminPanelRasporedViewZaKlasPage from "./pages/DirektorAdmin_Pages/AdminPanelRasporedViewZaKlasPage/AdminPanelRasporedViewZaKlasPage.jsx";
import DirektorAdmin_ViewSubjectsForClass from "./pages/DirektorAdmin_Pages/DirektorAdmin_ViewSubjectsForClass/DirektorAdmin_ViewSubjectsForClass.jsx";
import AdminPanelSoopstenijaViewPage from "./pages/DirektorAdmin_Pages/AdminPanelSoopstenijaViewPage/AdminPanelSoopstenijaViewPage.jsx";
import AddActivityToPlan from "./pages/KlasenRakovoditel_Pages/AddActivityToPlan/AddActivityToPlan.jsx";
import Direktor_AdminSubjectsPage from "./pages/DirektorAdmin_Pages/Direktor_AdminSubjectsPage/Direktor_AdminSubjectsPage.jsx";
import Direktor_AdminViewInfoStudent from "./pages/DirektorAdmin_Pages/Direktor_AdminViewInfoStudent/Direktor_AdminViewInfoStudent.jsx";
//klasen rakovoditel pages
import Klasen_CreateSoopstenie from "./pages/KlasenRakovoditel_Pages/Klasen_CreateSoopstenie/Klasen_CreateSoopstenie.jsx";
import Klasen_NedelenPlan from "./pages/KlasenRakovoditel_Pages/Klasen_NedelenPlan/Klasen_NedelenPlan.jsx";
import Klasen_ViewPrisustvaZaUcenik from "./pages/KlasenRakovoditel_Pages/Klasen_ViewPrisustvaZaUcenik/Klasen_ViewPrisustvaZaUcenik.jsx";
import Klasen_VidiRasporedCasovi from "./pages/KlasenRakovoditel_Pages/Klasen_ViewRasporedCasovi/Klasen_ViewRasporedCasovi.jsx";

import Klasen_ViewStudentsInClass from "./pages/KlasenRakovoditel_Pages/Klasen_ViewStudentsInClass/Klasen_ViewStudentsInClass.jsx";
import Klasen_ViewOcenkiZaUcenik from "./pages/KlasenRakovoditel_Pages/Klasen_ViewOcenkiZaUcenik/Klasen_ViewOcenkiZaUcenik.jsx";
import AddSubjectToClass from "./pages/DirektorAdmin_Pages/addSubjectToClass/AddSubjectToClass.jsx";
import Klasen_ViewStudentsPrisustvaPage from "./pages/KlasenRakovoditel_Pages/Klasen_ViewStudentsPrisustvaPage/Klasen_ViewStudentsPrisustvaPage.jsx";
import Klasen_ViewSlusaniPredmeti from "./pages/KlasenRakovoditel_Pages/Klasen_ViewSlusaniPredmeti/Klasen_ViewSlusaniPredmeti.jsx";

//roditel pages
import RoditelSettings from "./components/RoditelSettings/RoditelSettings.jsx";
import Roditel_NedelenPlan from "./pages/RoditelPages/Roditel_NedelenPlan/Roditel_NedelenPlan.jsx";
import Roditel_ViewRaspored from "./pages/RoditelPages/Roditel_Raspored/Roditel_ViewRaspored.jsx";
import Roditel_ViewOcenki from "./pages/RoditelPages/Roditel_ViewOcenki/Roditel_ViewOcenki.jsx";
import Roditel_ViewPrisustva from "./pages/RoditelPages/Roditel_ViewPrisustva/Roditel_ViewPrisustva.jsx";
import Direktor_ViewRoditelInfo from "./pages/dashboards/DirektorAdminDashboard/DirektorAdmin_ViewRoditelInfo/DirektorAdmin_ViewRoditelInfo.jsx";
import DirektorAdmin_ViewBlagajnikInfo from "./pages/dashboards/DirektorAdminDashboard/DirektorAdmin_ViewBlagajnikInfo/DirektorAdmin_ViewBlagajnikInfo.jsx";
import DirektorAdmin_ViewKlasenRakovoditelInfo from "./pages/dashboards/DirektorAdminDashboard/DirektorAdmin_ViewKlasenRakovoditelInfo/DirektorAdmin_ViewKlasenRakovoditelInfo.jsx";
import DirektorAdmin_ViewPredmetenNastavnikInfo from "./pages/dashboards/DirektorAdminDashboard/DirektorAdmin_ViewPredmetenNastavnikInfo/DirektorAdmin_ViewPredmetenNastavnikInfo.jsx";
import Predmeten_NastavnikDashboard from "./pages/dashboards/Predmeten_NastavnikDashboard/Predmeten_NastavnikDashboard.jsx";

//predmeten nastavnik pages
import Predmeten_ViewSlusaniPredmeti from "./pages/PredmetenNastavnikPages/PredmetenNastavnik_ViewSlusaniPredmeti/PredmetenNastavnik_ViewSlusaniPredmeti.jsx";
import PredmetenNastavnikSoopstenijaView from "./pages/PredmetenNastavnikPages/PredmetenNastavnikSoopstenijaView/PredmetenNastavnikSoopstenijaView.jsx";
import PredmetenNastavnik_NedelenPlan from "./pages/PredmetenNastavnikPages/PredmetenNastavnik_NedelenPlan/PredmetenNastavnik_NedelenPlan.jsx";
import PredmetenNastavnik_RasporedView from "./pages/PredmetenNastavnikPages/PredmetenNastavnik_RasporedView/PredmetenNastavnik_RasporedView.jsx";
import PredmetenNastavnik_StudentsView from "./pages/PredmetenNastavnikPages/PredmetenNastavnik_StudentsView/PredmetenNastavnik_StudentsView.jsx";
import PredmetenNastavnik_PrisustvaZaStudentView from "./pages/PredmetenNastavnikPages/PredmetenNastavnik_PrisustvaZaStudentView/PredmetenNastavnik_PrisustvaZaStudentView.jsx";
import PredmetenNastavnik_AddAktivnostZaKlas from "./pages/PredmetenNastavnikPages/PredmetenNastavnik_AddAktivnostZaKlas/PredmetenNastavnik_AddAktivnostZaKlas.jsx";
import Roditel_UcenikPage from "./pages/RoditelPages/Roditel_UcenikPage/Roditel_UcenikPage.jsx";
import DirektorAdmin_PaymentAnnoucements from "./pages/DirektorAdmin_Pages/DirektorAdmin_PaymentAnnoucements/DirektorAdmin_PaymentAnnoucements.jsx";
import BlagajnikDashboard from "./pages/dashboards/BlagajnikDashboard/BlagajnikDashboard.jsx";
import Roditel_MyPayments from "./pages/RoditelPages/Roditel_MyPayments/Roditel_MyPayments.jsx";
import Roditel_PaymentAnnoucements from "./pages/RoditelPages/Roditel_PaymentAnnoucements/Roditel_PaymentAnnoucements.jsx";
import { AuthProvider } from "./contexts/AuthContext.jsx";

import DirektorAdmin_PaymentsForPaymentAnnoucement from "./pages/DirektorAdmin_Pages/DirektorAdmin_PaymentsForPaymentAnnoucement/DirektorAdmin_PaymentsForPaymentAnnoucement.jsx";
import PredmetenNastavnik_ViewOcenkiZaStudent from "./pages/PredmetenNastavnikPages/PredmetenNastavnik_ViewOcenkiZaStudent/PredmetenNastavnik_ViewOcenkiZaStudent.jsx";
import PredmetenNastavnik_CreateUsnaOcenka from "./pages/PredmetenNastavnikPages/PredmetenNastavnik_CreateUsnaOcenka/PredmetenNastavnik_CreateUsnaOcenka.jsx";
import PredmetenNastavnik_CreatePismenaOcenka from "./pages/PredmetenNastavnikPages/PredmetenNastavnik_CreatePismenaOcenka/PredmetenNastavnik_CreatePismenaOcenka.jsx";
import PredmetenNastavnik_CreateKrajnaOcenka from "./pages/PredmetenNastavnikPages/PredmetenNastavnik_CreateKrajnaOcenka/PredmetenNastavnik_CreateKrajnaOcenka.jsx";

//blagajnik pages
import Blagajnik_ViewPaymentsForPaymentSoopstenie from "./pages/Blagajnik_Pages/Blagajnik_ViewPaymentsForPaymentSoopstenie/Blagajnik_ViewPaymentsForPaymentSoopstenie.jsx";

function App() {
  return (
    <AuthProvider>
      <Router>
        <Routes>
          <Route path="/login" element={<Login />} />

          <Route path="/dashboard" element={<DashboardSelector />} />
          <Route
            path="/klasenRakovoditelDashboard"
            element={<KlasenRakovoditelDashboardViewPage />}
          />
          <Route
            path="/predmetenNastavnikDashboard"
            element={<Predmeten_NastavnikDashboard />}
          />
          <Route
            path="/predmetenNastavnikDashboard/klas/:klasId/soopstenija"
            element={<PredmetenNastavnikSoopstenijaView />}
          />
          <Route
            path={"/roditelDashboard/ucenik/:studentId/soopstenija"}
            element={<Roditel_UcenikPage />}
          />
          <Route
            path="/predmetenNastavnikDashboard/klas/:classId/weeklyPlan"
            element={<PredmetenNastavnik_NedelenPlan />}
          />
          <Route
            path="/predmetenNastavnikDashboard/klas/:classId/subjects"
            element={<Predmeten_ViewSlusaniPredmeti />}
          />
          <Route
            path="/predmetenNastavnikDashboard/klas/:classId/student/:studentId/grades"
            element={<PredmetenNastavnik_ViewOcenkiZaStudent />}
          />
          <Route
            path="/predmetenNastavnikDashboard/klas/:classId/student/:studentId/grades/insertUsnaOcenka"
            element={<PredmetenNastavnik_CreateUsnaOcenka />}
          />
          <Route
            path="/predmetenNastavnikDashboard/klas/:classId/student/:studentId/grades/insertPismenaOcenka"
            element={<PredmetenNastavnik_CreatePismenaOcenka />}
          />
          <Route
            path="/predmetenNastavnikDashboard/klas/:classId/student/:studentId/grades/insertKrajnaOcenka"
            element={<PredmetenNastavnik_CreateKrajnaOcenka />}
          />
          <Route
            path="/predmetenNastavnikDashboard/klas/:classId/schedule"
            element={<PredmetenNastavnik_RasporedView />}
          />
          <Route
            path="/predmetenNastavnikDashboard/klas/:classId/students"
            element={<PredmetenNastavnik_StudentsView />}
          />
          <Route
            path="/adminDashboard/users"
            element={<AdminPanelDashboard />}
          />
          <Route
            path="adminDashboard/subjects/create"
            element={<DirektorAdmin_CreatePredmet />}
          />
          <Route
            path="/adminDashboard/classes"
            element={<AdminPanelClassPage />}
          />
          <Route
            path="/adminDashboard/weeklyPlans"
            element={<AdminPanelNedelniAktivnosti />}
          />
          <Route
            path="/adminDashboard/subjects"
            element={<Direktor_AdminSubjectsPage />}
          />
          <Route
            path="/adminDashboard/classes/:classId/viewSubjects"
            element={<DirektorAdmin_ViewSubjectsForClass />}
          />
          <Route
            path="/adminDashboard/classes/:classId/students/:studentId/attendancies"
            element={<Direktor_AdminPrisustvaZaStudent />}
          />

          <Route
            path="/adminDashboard/students/:studentId/info"
            element={<Direktor_AdminViewInfoStudent />}
          />
          <Route
            path="/adminDashboard/parents/:roditelId/info"
            element={<Direktor_ViewRoditelInfo />}
          />
          <Route
            path="/adminDashboard/treasurers/:blagajnikId/info"
            element={<DirektorAdmin_ViewBlagajnikInfo />}
          />
          <Route
            path="/adminDashboard/classTeacher/:klasenRakovoditelId/info"
            element={<DirektorAdmin_ViewKlasenRakovoditelInfo />}
          />
          <Route
            path="/adminDashboard/teacher/:predmetenNastavnikId/info"
            element={<DirektorAdmin_ViewPredmetenNastavnikInfo />}
          />
          <Route
            path="/klasenRakovoditelDashboard/createSoopstenie"
            element={<Klasen_CreateSoopstenie />}
          />
          <Route
            path="/klasenRakovoditelDashboard/:classId/students"
            element={<Klasen_ViewStudentsInClass />}
          />
          <Route path="/klasenRakovoditelDashboard/:classId">
            <Route path="student/:studentId">
              <Route path="grades">
                <Route index element={<Klasen_ViewOcenkiZaUcenik />} />
              </Route>
            </Route>
          </Route>
          <Route
            path="/klasenRakovoditelDashboard/:classId/student/:studentId/attendance"
            element={<Klasen_ViewPrisustvaZaUcenik />}
          />
          <Route
            path="/predmetenNastavnikDashboard/:classId/student/:studentId/attendance"
            element={<PredmetenNastavnik_PrisustvaZaStudentView />}
          />
          <Route
            path="/adminDashboard/schedules"
            element={<AdminPanelRasporedView />}
          />
          <Route
            path="/adminDashboard/classes"
            element={<AdminPanelClassPage />}
          />

          <Route
            path="/adminDashboard/classes/:classId/addKlasenRakovoditel"
            element={<AddKlasenRakovoditelToClass />}
          />

          <Route
            path="/adminDashboard/paymentAnnoucement/:paymentAnnoucementId"
            element={<DirektorAdmin_PaymentsForPaymentAnnoucement />}
          />
          <Route
            path="/adminDashboard/classes/:classId/addSubjects"
            element={<AddSubjectToClass />}
          />
          <Route
            path="/adminDashboard/classes/:classId/weeklyPlan"
            element={<AdminPanelNedelniAktivnostiZaKlasPage />}
          />

          <Route
            path="/adminDashboard/paymentAnnoucements"
            element={<DirektorAdmin_PaymentAnnoucements />}
          />
          <Route
            path="/klasenRakovoditelDashboard/:classId/attendancies"
            element={<Klasen_ViewStudentsPrisustvaPage />}
          />
          <Route
            path="/klasenRakovoditelDashboard/:classId/raspored"
            element={<Klasen_VidiRasporedCasovi />}
          />
          <Route
            path="/klasenRakovoditelDashboard/:classId/subjects"
            element={<Klasen_ViewSlusaniPredmeti />}
          />

          <Route
            path="/klasenRakovoditelDashboard/:classId/weeklyPlan"
            element={<Klasen_NedelenPlan />}
          />
          <Route
            path="/klasenRakovoditelDashboard/:classId/addActivity"
            element={<AddActivityToPlan />}
          />
          <Route
            path="/predmetenNastavnikDashboard/:classId/addActivity"
            element={<PredmetenNastavnik_AddAktivnostZaKlas />}
          />
          <Route
            path="/adminDashboard/classes/:classId/schedule"
            element={<AdminPanelRasporedViewZaKlasPage />}
          />
          <Route
            path="/adminDashboard/classes/:classId/soopstenija"
            element={<AdminPanelSoopstenijaViewPage />}
          />
          <Route path="/stats" element={<Stats />} />
          <Route path="/korisnici/createUcenik" element={<CreateUcenik />} />
          <Route path="/korisnici/createRoditel" element={<CreateRoditel />} />
          <Route
            path="/korisnici/nastavnici/createNastavnik"
            element={<CreateNastavnik />}
          />
          <Route
            path="/korisnici/createBlagajnik"
            element={<CreateBlagajnik />}
          />
          <Route
            path="/korisnici/nastavnici/createKlasenRakovoditel"
            element={<CreateKlasenRakovoditel />}
          />
          <Route
            path="/korisnici/nastavnici/createPredmetenNastavnik"
            element={<CreatePredmetenNastavnik />}
          />
          {/*roditel pages */}
          <Route path="/roditelDashboard" element={<RoditelDashboard />} />
          <Route
            path="/roditelDashboard/settings"
            element={<RoditelSettings />}
          />
          <Route
            path="/roditelDashboard/:classId/weeklyPlan"
            element={<Roditel_NedelenPlan />}
          />

          <Route
            path="/roditelDashboard/:classId/raspored"
            element={<Roditel_ViewRaspored />}
          />
          <Route
            path="/roditelDashboard/student/:studentId/grades"
            element={<Roditel_ViewOcenki />}
          />
          <Route
            path="/roditelDashboard/myPayments"
            element={<Roditel_MyPayments />}
          />
          <Route
            path="/roditelDashboard/student/:studentId/prisustva"
            element={<Roditel_ViewPrisustva />}
          />
          <Route
            path="/roditelDashboard/paymentAnnoucements"
            element={<Roditel_PaymentAnnoucements />}
          />

          <Route
            path="/blagajnikDashboard/:paymentSoopstenieId/payments"
            element={<Blagajnik_ViewPaymentsForPaymentSoopstenie />}
          />

          <Route path="/" element={<Login />} />
        </Routes>
      </Router>
    </AuthProvider>
  );
}

export default App;
