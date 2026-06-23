import React from "react";
import AdminPanelDashboard from "../DirektorAdminDashboard/AdminPanelDashboard";
import KlasenRakovoditelDashboardPage from "../Klasen_RakovoditelDashboard/KlasenRakovoditelDashboardPage";
import RoditelDashboard from "../RoditelDashboard/RoditelDashboard.jsx";
import Predmeten_NastavnikDashboard from "../Predmeten_NastavnikDashboard/Predmeten_NastavnikDashboard.jsx";
import BlagajnikDashboard from "../BlagajnikDashboard/BlagajnikDashboard.jsx";
const DashboardSelector = () => {
  const rawUser = sessionStorage.getItem("user");

  if (!rawUser) {
    return <div>Не сте најавени.</div>;
  }

  const user = JSON.parse(rawUser);

  console.log("Parsed user:", user);

  if (user.roles.some((r) => r.authority === "ROLE_DIREKTOR_ADMIN")) {
    return <AdminPanelDashboard />;
  }

  if (user.roles.some((r) => r.authority === "ROLE_KLASEN_RAKOVODITEL")) {
    return <KlasenRakovoditelDashboardPage teacherId={user.id} />;
  }

  if (user.roles.some((r) => r.authority === "ROLE_RODITEL")) {
    return <RoditelDashboard parentId={user.id} />;
  }
  if (user.roles.some((r) => r.authority === "ROLE_PREDMETEN_NASTAVNIK")) {
    return <Predmeten_NastavnikDashboard predmetenNastavnikId={user.id} />;
  }
  if (user.roles.some((r) => r.authority === "ROLE_BLAGAJNIK")) {
    return <BlagajnikDashboard blagajnikId={user.id} />;
  }
  return <div>Немате овластување за овој преглед.</div>;
};

export default DashboardSelector;
