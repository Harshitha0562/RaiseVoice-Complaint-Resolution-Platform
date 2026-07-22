import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { jwtDecode } from "jwt-decode";
import Navbar from "../components/Navbar";
import { loginUser } from "../services/authService";
import "../styles/Login.css";

function Login() {

    const navigate = useNavigate();

    const [loginData, setLoginData] = useState({
        email: "",
        password: ""
    });

    const handleChange = (e) => {

        setLoginData({
            ...loginData,
            [e.target.name]: e.target.value
        });

    };

    const handleSubmit = async (e) => {

        e.preventDefault();

        try {

            const response = await loginUser(loginData);

            localStorage.setItem("token", response.token);

            const decoded = jwtDecode(response.token);

            const role = decoded.role;

            alert("Login Successful");

            if (role === "ADMIN") {

                navigate("/admin/dashboard");

            } else if (role === "OFFICER") {

                navigate("/officer/dashboard");

            } else {

                navigate("/user/dashboard");

            }

        } catch (error) {

            console.log(error);

            alert("Invalid Email or Password");

        }

    };

    return (
    <>
        <Navbar />

        <div className="login-page">

            <div className="login-card">

                <form onSubmit={handleSubmit}>

                    <h2>Login</h2>

                    <p>Welcome back to RaiseVoice</p>

                    <input
                        type="email"
                        name="email"
                        placeholder="Enter Email"
                        value={loginData.email}
                        onChange={handleChange}
                        required
                    />

                    <input
                        type="password"
                        name="password"
                        placeholder="Enter Password"
                        value={loginData.password}
                        onChange={handleChange}
                        required
                    />

                    <button type="submit">
                        Login
                    </button>

                </form>

            </div>

        </div>
    </>
);

}

export default Login;