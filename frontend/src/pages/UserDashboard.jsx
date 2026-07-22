import { useNavigate } from "react-router-dom";
import "../styles/UserDashboard.css";

function UserDashboard() {

    const navigate = useNavigate();

    const logout = () => {

        localStorage.removeItem("token");

        navigate("/login");

    };

    return (

        <div className="user-dashboard">

            <div className="hero-section">

                <h1>RaiseVoice</h1>

                <p>
                    Welcome! Report public issues, track their progress,
                    and help build a better community.
                </p>

            </div>

            <div className="dashboard-cards">

                <div
                    className="dashboard-card"
                    onClick={() => navigate("/create-complaint")}
                >

                    <div className="icon">📝</div>

                    <h3>Create Complaint</h3>

                    <p>
                        Submit a new complaint with complete details
                        and supporting proof.
                    </p>

                </div>

                <div
                    className="dashboard-card"
                    onClick={() => navigate("/my-complaints")}
                >

                    <div className="icon">📋</div>

                    <h3>My Complaints</h3>

                    <p>
                        View the complaints you have submitted and
                        monitor their current status.
                    </p>

                </div>

                <div
                    className="dashboard-card logout-card"
                    onClick={logout}
                >

                    <div className="icon">🚪</div>

                    <h3>Logout</h3>

                    <p>
                        Sign out securely from your RaiseVoice account.
                    </p>

                </div>

            </div>

        </div>

    );

}

export default UserDashboard;