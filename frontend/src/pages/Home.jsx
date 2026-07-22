import "../styles/Home.css";
import Navbar from "../components/Navbar";
import { Link } from "react-router-dom";
import {
    FaBullhorn,
    FaClipboardList,
    FaUsers,
    FaShieldAlt
} from "react-icons/fa";

import heroImage from "../assets/hero.png";

function Home() {

    return (

        <>

            <Navbar />

            <div className="home">

                {/* ================= HERO SECTION ================= */}

                <section className="hero">

                    <div className="hero-left">

                        <div className="hero-tag">

                            <FaBullhorn className="tag-icon" />

                            <span>
                                Your Voice. Our Action. Better Tomorrow.
                            </span>

                        </div>

                        <h1>

                            Complaint <br />

                            Resolution Platform

                        </h1>

                        <div className="hero-line"></div>

                        <p>

                            A simple and efficient platform to register,
                            track and resolve complaints for a better and
                            transparent society.

                        </p>

                        

                    </div>

                    {/* Right Side */}

                    <div className="hero-right">

    <img
        src={heroImage}
        alt="Dashboard"
        className="hero-image"
    />

    <div className="floating-card card-one">

        <h4>120+</h4>

        <p>Complaints Resolved</p>

    </div>

    <div className="floating-card card-two">

        <h4>96%</h4>

        <p>Resolution Rate</p>

    </div>

    <div className="floating-card card-three">

        <h4>24/7</h4>

        <p>Support</p>

    </div>

</div>

                </section>

                {/* ================= FEATURES ================= */}

                <section className="features">

                    <h4>

                        OUR FEATURES

                    </h4>

                    <h2>

                        Everything you need in one place

                    </h2>

                    <div className="feature-cards">

                        <div className="feature-card">

                            <FaBullhorn className="feature-icon"/>

                            <h3>

                                Easy Reporting

                            </h3>

                            <p>

                                Register complaints within
                                a few clicks using a
                                simple interface.

                            </p>

                        </div>

                        <div className="feature-card">

                            <FaClipboardList className="feature-icon"/>

                            <h3>

                                Track Progress

                            </h3>

                            <p>

                                Monitor complaint status
                                from Pending to Resolved.

                            </p>

                        </div>

                        <div className="feature-card">

                            <FaUsers className="feature-icon"/>

                            <h3>

                                Officer Assignment

                            </h3>

                            <p>

                                Admin assigns complaints
                                to responsible officers.

                            </p>

                        </div>

                        <div className="feature-card">

                            <FaShieldAlt className="feature-icon"/>

                            <h3>

                                Secure Platform

                            </h3>

                            <p>

                                JWT Authentication provides
                                secure access for every role.

                            </p>

                        </div>

                    </div>

                </section>

                {/* ================= FOOTER ================= */}

                <footer>

                    <h3>

                        RaiseVoice

                    </h3>

                    <p>

                        Complaint Management System

                    </p>

                    <span>

                        © 2026 RaiseVoice. All Rights Reserved.

                    </span>

                </footer>

            </div>

        </>

    );

}

export default Home;