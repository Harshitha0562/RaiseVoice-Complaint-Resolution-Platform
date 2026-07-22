import api from "./api";

// Get assigned complaints
export const getAssignedComplaints = async () => {
    const response = await api.get("/officer/complaints");
    return response.data;
};

// Update complaint status
export const updateComplaintStatus = async (
    complaintId,
    status,
    remarks
) => {

    const response = await api.put(
        `/officer/complaints/${complaintId}/status`,
        {
            status,
            remarks
        }
    );

    return response.data;
};