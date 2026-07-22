import { useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import Navbar from "../components/Navbar";
import { updateComplaintStatus } from "../services/officerService";
import "../styles/UpdateComplaintStatus.css";

function UpdateComplaintStatus() {

    const { id } = useParams();
    const navigate = useNavigate();

    const [status, setStatus] = useState("");
    const [remarks, setRemarks] = useState("");

    const handleSubmit = async (e) => {

        e.preventDefault();

        try {

            await updateComplaintStatus(
                id,
                status,
                remarks
            );

            alert("Status Updated Successfully");

            navigate("/officer/dashboard");

        } catch (error) {

            console.log(error);

            alert("Update Failed");

        }

    };

    return (
        <>
            <Navbar />

            <div className="update-container">

                <form className="update-form" onSubmit={handleSubmit}>

                    <h2>Update Complaint Status</h2>

                    <select
                        value={status}
                        onChange={(e) => setStatus(e.target.value)}
                        required
                    >
                        <option value="">Select Status</option>
                        <option value="PENDING">PENDING</option>
                        <option value="ASSIGNED">ASSIGNED</option>
                        <option value="IN_PROGRESS">IN PROGRESS</option>
                        <option value="RESOLVED">RESOLVED</option>
                        <option value="REJECTED">REJECTED</option>
                    </select>

                    <textarea
                        rows="5"
                        placeholder="Enter Remarks"
                        value={remarks}
                        onChange={(e) => setRemarks(e.target.value)}
                    />

                    <button type="submit">
                        Update Complaint
                    </button>

                </form>

            </div>
        </>
    );
}

export default UpdateComplaintStatus;