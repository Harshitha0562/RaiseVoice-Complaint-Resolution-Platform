import { Routes, Route } from "react-router-dom";

import Home from "./pages/Home";
import Login from "./pages/Login";
import Register from "./pages/Register";
import UserDashboard from "./pages/UserDashboard";
import AdminDashboard from "./pages/AdminDashboard";
import OfficerDashboard from "./pages/OfficerDashboard";
import CreateComplaint from "./pages/CreateComplaint";
import MyComplaints from "./pages/MyComplaints";
import ComplaintDetails from "./pages/ComplaintDetails";
import NotFound from "./pages/NotFound";
import UpdateComplaintStatus from "./pages/UpdateComplaintStatus";
import AssignComplaint from "./pages/AssignComplaint";

function App() {
  return (
    <Routes>
      <Route path="/" element={<Home />} />

      <Route path="/login" element={<Login />} />

      <Route path="/register" element={<Register />} />

      <Route path="/user/dashboard" element={<UserDashboard />} />

      <Route path="/admin/dashboard" element={<AdminDashboard />} />

      <Route path="/officer/dashboard" element={<OfficerDashboard />} />

      <Route path="/create-complaint" element={<CreateComplaint />} />

      <Route path="/my-complaints" element={<MyComplaints />} />

      <Route path="/complaint/:id" element={<ComplaintDetails />} />
  

      <Route path="*" element={<NotFound />} />
    

<Route
    path="/update-status/:id"
    element={<UpdateComplaintStatus />}
/>
<Route
    path="/assign/:id"
    element={<AssignComplaint />}
/>
    </Routes>
  );
}

export default App;