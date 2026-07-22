import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import Navbar from "../components/Navbar";
import { getMyComplaints, deleteComplaint } from "../services/complaintService";
import "../styles/MyComplaints.css";

function MyComplaints() {

    const [complaints, setComplaints] = useState([]);

    const navigate = useNavigate();

    useEffect(() => {
        loadComplaints();
    }, []);

    const loadComplaints = async () => {

        try {

            const data = await getMyComplaints();

            setComplaints(data);

        } catch (error) {

            console.log(error);

            alert("Unable to load complaints");

        }

    };

    const handleDelete = async (id) => {

        if (!window.confirm("Delete this complaint?")) return;

        try {

            await deleteComplaint(id);

            alert("Complaint Deleted");

            loadComplaints();

        } catch (error) {

            console.log(error);

            alert("Delete Failed");

        }

    };

    return (
        <>
            <Navbar />

            <div className="my-container">

                <h2>My Complaints</h2>

                {complaints.length === 0 ? (

                    <div className="empty-box">
                        <h3>No Complaints Found</h3>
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

                                    <td>
                                        <span className={`status ${complaint.status.toLowerCase()}`}>
                                            {complaint.status}
                                        </span>
                                    </td>

                                    <td>

                                        <button
                                            className="view-btn"
                                            onClick={() =>
                                                navigate(`/complaint/${complaint.id}`)
                                            }
                                        >
                                            View
                                        </button>

                                        <button
                                            className="delete-btn"
                                            onClick={() =>
                                                handleDelete(complaint.id)
                                            }
                                        >
                                            Delete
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

export default MyComplaints;