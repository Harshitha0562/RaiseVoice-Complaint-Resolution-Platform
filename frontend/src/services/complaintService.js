import api from "./api";

// Create Complaint
export const createComplaint = async (formData) => {
    const response = await api.post("/complaints", formData, {
        headers: {
            "Content-Type": "multipart/form-data",
        },
    });

    return response.data;
};

// Get My Complaints
export const getMyComplaints = async () => {
    const response = await api.get("/complaints/my");
    return response.data;
};

// Get Complaint By Id
export const getComplaintById = async (id) => {
    const response = await api.get(`/complaints/${id}`);
    return response.data;
};

// Update Complaint
export const updateComplaint = async (id, data) => {
    const response = await api.put(`/complaints/${id}`, data);
    return response.data;
};

// Delete Complaint
export const deleteComplaint = async (id) => {
    const response = await api.delete(`/complaints/${id}`);
    return response.data;
};