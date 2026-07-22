import api from "./api";

// Get all complaints
export const getAllComplaints = async () => {
    const response = await api.get("/admin/complaints");
    return response.data;
};

// Get complaints by status
export const getComplaintsByStatus = async (status) => {
    const response = await api.get(
        `/admin/complaints/status/${status}`
    );

    return response.data;
};

// Assign complaint
export const assignComplaint = async (
    complaintId,
    staffId
) => {

    const response = await api.put(
        `/admin/complaints/${complaintId}/assign`,
        {
            staffId: Number(staffId)
        }
    );

    return response.data;
};