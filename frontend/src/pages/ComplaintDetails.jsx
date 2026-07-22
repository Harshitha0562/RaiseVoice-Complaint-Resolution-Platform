import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import Navbar from "../components/Navbar";
import { getComplaintById } from "../services/complaintService";
import "../styles/ComplaintDetails.css";

function ComplaintDetails() {

    const { id } = useParams();

    const navigate = useNavigate();

    const [complaint, setComplaint] = useState(null);

    useEffect(() => {
        loadComplaint();
    }, []);

    const loadComplaint = async () => {

        try {

            const data = await getComplaintById(id);

            setComplaint(data);

        } catch (error) {

            console.log(error);

            alert("Unable to fetch complaint");

        }

    };

    if (!complaint) {

        return (
            <>
                <Navbar />
                <h2 className="loading-text">Loading...</h2>
            </>
        );

    }

    return (

        <>
            <Navbar />

            <div className="details-container">

                <div className="details-card">

                    <h2>Complaint Details</h2>

                    <div className="detail-row">
                        <strong>Title</strong>
                        <span>{complaint.title}</span>
                    </div>

                    <div className="detail-row">
                        <strong>Description</strong>
                        <span>{complaint.description}</span>
                    </div>

                    <div className="detail-row">
                        <strong>Category</strong>
                        <span>{complaint.category}</span>
                    </div>

                    <div className="detail-row">
                        <strong>Status</strong>

                        <span
                            className={`status ${complaint.status.toLowerCase()}`}
                        >
                            {complaint.status}
                        </span>
                    </div>

                    <div className="detail-row">
                        <strong>Created</strong>
                        <span>{complaint.createdAt}</span>
                    </div>

                    <div className="detail-row">
                        <strong>Remarks</strong>
                        <span>{complaint.remarks || "No Remarks"}</span>
                    </div>

                    {complaint.proofImage && (

                        <div className="image-section">

                            <h3>Proof Image</h3>

                            <img
                                src={`http://localhost:8080/files/complaints/${complaint.proofImage}`}
                                alt="Proof"
                            />

                        </div>

                    )}

                    <button
                        className="back-btn"
                        onClick={() => navigate("/my-complaints")}
                    >
                        Back
                    </button>

                </div>

            </div>

        </>

    );

}

export default ComplaintDetails;