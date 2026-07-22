import { Link } from "react-router-dom";
import "./Navbar.css";
import { FaBullhorn, FaSignInAlt, FaUserPlus } from "react-icons/fa";

function Navbar() {
    return (
        <nav className="navbar">

            <div className="logo">

                <FaBullhorn className="logo-icon"/>

                <div>

                    <h2>
                        Raise<span>Voice</span>
                    </h2>

                    <p>Complaint Management System</p>

                </div>

            </div>

            <ul className="nav-links">

                <li><a href="#">Home</a></li>

                <li><a href="#about">About</a></li>

                <li><a href="#features">Features</a></li>

                <li><a href="#works">How It Works</a></li>

                <li><a href="#contact">Contact</a></li>

            </ul>

            <div className="nav-buttons">

                <Link to="/login" className="login-btn">

                    <FaSignInAlt />

                    Login

                </Link>

                <Link to="/register" className="register-btn">

                    <FaUserPlus />

                    Register

                </Link>

            </div>

        </nav>
    );
}

export default Navbar;