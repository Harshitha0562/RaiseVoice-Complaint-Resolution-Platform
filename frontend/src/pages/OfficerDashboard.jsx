import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import Navbar from "../components/Navbar";
import { getAssignedComplaints } from "../services/officerService";
import "../styles/OfficerDashboard.css";

function OfficerDashboard() {
  const [complaints, setComplaints] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    loadComplaints();
  }, []);

  const loadComplaints = async () => {
    try {
      const data = await getAssignedComplaints();
      setComplaints(data);
    } catch (error) {
      console.log(error);
      alert("Unable to load complaints");
    }
  };

  return (
    <>
      <Navbar />

      <div className="dashboard-container">
        <h2>Officer Dashboard</h2>

        {complaints.length === 0 ? (
          <div className="no-data">
            <h3>No Assigned Complaints</h3>
          </div>
        ) : (
          <table className="complaint-table">
            <thead>
              <tr>
                <th>ID</th>
                <th>Title</th>
                <th>Category</th>
                <th>Status</th>
                <th>Action</th>
              </tr>
            </thead>

            <tbody>
              {complaints.map((complaint) => (
                <tr key={complaint.id}>
                  <td>{complaint.id}</td>
                  <td>{complaint.title}</td>
                  <td>{complaint.category}</td>
                  <td>{complaint.status}</td>
                  <td>
                    <button
                      className="update-btn"
                      onClick={() =>
                        navigate(`/update-status/${complaint.id}`)
                      }
                    >
                      Update Status
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        )}
      </div>
    </>
  );
}

export default OfficerDashboard;