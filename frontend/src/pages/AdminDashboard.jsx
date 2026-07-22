import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import Navbar from "../components/Navbar";
import { getAllComplaints } from "../services/adminService";
import "../styles/AdminDashboard.css";

function AdminDashboard() {
  const [complaints, setComplaints] = useState([]);
  const navigate = useNavigate();

  useEffect(() => {
    loadComplaints();
  }, []);

  const loadComplaints = async () => {
    try {
      const data = await getAllComplaints();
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
        <h2>Admin Dashboard</h2>

        <table className="complaint-table">
          <thead>
            <tr>
              <th>ID</th>
              <th>Title</th>
              <th>Category</th>
              <th>Status</th>
              <th>Created At</th>
              <th>Action</th>
            </tr>
          </thead>

          <tbody>
            {complaints.length > 0 ? (
              complaints.map((complaint) => (
                <tr key={complaint.id}>
                  <td>{complaint.id}</td>
                  <td>{complaint.title}</td>
                  <td>{complaint.category}</td>
                  <td>{complaint.status}</td>
                  <td>
                    {complaint.createdAt
                      ? complaint.createdAt.substring(0, 10)
                      : "-"}
                  </td>
                  <td>
                    <button
                      onClick={() =>
                        navigate(`/assign/${complaint.id}`)
                      }
                    >
                      Assign
                    </button>
                  </td>
                </tr>
              ))
            ) : (
              <tr>
                <td colSpan="6">No Complaints Found</td>
              </tr>
            )}
          </tbody>
        </table>
      </div>
    </>
  );
}

export default AdminDashboard;