import { useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import Navbar from "../components/Navbar";
import { assignComplaint } from "../services/adminService";
import "../styles/AssignComplaint.css";

function AssignComplaint() {

    const { id } = useParams();

    const navigate = useNavigate();

    const [staffId, setStaffId] = useState("");

    const handleSubmit = async (e) => {

        e.preventDefault();

        try {

            await assignComplaint(id, staffId);

            alert("Complaint Assigned Successfully");

            navigate("/admin/dashboard");

        } catch (error) {

            console.log(error);

            alert("Assignment Failed");

        }

    };


    return (

        <>
            <Navbar />

            <div className="assign-container">

                <div className="assign-card">

                    <h2>Assign Complaint</h2>

                    <p>
                        Assign this complaint to an available officer
                    </p>


                    <form onSubmit={handleSubmit}>

                        <label>
                            Officer ID
                        </label>


                        <input
                            type="number"
                            placeholder="Enter Officer ID"
                            value={staffId}
                            onChange={(e) => setStaffId(e.target.value)}
                            required
                        />


                        <button type="submit">
                            Assign Complaint
                        </button>


                    </form>

                </div>

            </div>

        </>

    );

}

export default AssignComplaint;