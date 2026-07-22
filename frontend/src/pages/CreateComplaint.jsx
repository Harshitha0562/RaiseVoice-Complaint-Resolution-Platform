import { useState } from "react";
import { useNavigate } from "react-router-dom";
import Navbar from "../components/Navbar";
import { createComplaint } from "../services/complaintService";
import "../styles/CreateComplaint.css";

function CreateComplaint() {

    const navigate = useNavigate();

    const [complaint, setComplaint] = useState({
        title: "",
        description: "",
        category: ""
    });

    const [proofImage, setProofImage] = useState(null);

    const handleChange = (e) => {
        setComplaint({
            ...complaint,
            [e.target.name]: e.target.value
        });
    };

    const handleImageChange = (e) => {
        setProofImage(e.target.files[0]);
    };

    const handleSubmit = async (e) => {

        e.preventDefault();

        const formData = new FormData();

        formData.append("title", complaint.title);
        formData.append("description", complaint.description);
        formData.append("category", complaint.category);

        if (proofImage) {
            formData.append("proofImage", proofImage);
        }

        try {

            await createComplaint(formData);

            alert("Complaint Submitted Successfully");

            navigate("/my-complaints");

        } catch (error) {

            console.log(error);

            alert("Unable to submit complaint");

        }

    };

    return (
        <>
            <Navbar />

            <div className="create-container">

                <form className="create-form" onSubmit={handleSubmit}>

                    <h2>Create Complaint</h2>

                    <input
                        type="text"
                        name="title"
                        placeholder="Complaint Title"
                        value={complaint.title}
                        onChange={handleChange}
                        required
                    />

                    <textarea
                        name="description"
                        placeholder="Describe your complaint..."
                        rows="5"
                        value={complaint.description}
                        onChange={handleChange}
                        required
                    />

                    <select
                        name="category"
                        value={complaint.category}
                        onChange={handleChange}
                        required
                    >
                        <option value="">Select Category</option>
                        <option value="Roads">Roads</option>
                        <option value="Electricity">Electricity</option>
                        <option value="Water Supply">Water Supply</option>
                        <option value="Sanitation">Sanitation</option>
                        <option value="Garbage">Garbage</option>
                        <option value="Others">Others</option>
                    </select>

                    <label className="file-label">
                        Upload Proof Image
                    </label>

                    <input
                        type="file"
                        onChange={handleImageChange}
                    />

                    <button type="submit">
                        Submit Complaint
                    </button>

                </form>

            </div>

        </>
    );
}

export default CreateComplaint;