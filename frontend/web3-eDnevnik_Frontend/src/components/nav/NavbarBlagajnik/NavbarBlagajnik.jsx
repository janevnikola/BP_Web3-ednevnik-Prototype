import { useNavigate, Link } from "react-router-dom";
import axios from "axios";
import styles from "./NavbarBlagajnik.module.css";

function NavbarBlagajnik() {
  const navigate = useNavigate();

  const handleLogout = async (e) => {
    e.preventDefault();

    try {
      await axios.post(
        "http://localhost:8080/api/auth/logout",
        {},
        { withCredentials: true }
      );

      navigate("/login");
    } catch (err) {
      console.error("Грешка при одјавување:", err);

      navigate("/login");
    }
  };

  return (
    <nav className={styles.navbar}>
      <div className={styles.brandSection}>
        <h1 className={styles.brandTitle}>ВебЗ-Е Дневник</h1>
        <span className={styles.brandSubtitle}>СОУ Орце Николов - Скопје</span>
      </div>

      <ul className={styles.navLinks}>
        <li>
          <Link to="/dashboard" className={styles.navItem}>
            Почетна
          </Link>
        </li>
        <li>
          <Link to="/stats" className={styles.navItem}>
            Профил
          </Link>
        </li>
        <li>
          <Link
            to="/blagajnikDashboard/settings"
            className={`${styles.navItem} `}
          >
            Опции
          </Link>
        </li>

        <li>
          <a href="/logout" onClick={handleLogout} className={styles.navItem}>
            Одјави се
          </a>
        </li>
      </ul>
    </nav>
  );
}

export default NavbarBlagajnik;
