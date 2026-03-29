const express = require("express");
const cors = require("cors");

const app = express();
app.use(cors());
app.use(express.json());

let users = [];

// ✅ SIGNUP
app.post("/api/auth/signup", (req, res) => {
    const { name, email, password } = req.body;

    const newUser = {
        id: (users.length + 1).toString(),
        name,
        email,
        password
    };

    users.push(newUser);

    res.json({
        success: "User registered successfully"
    });
});

// ✅ LOGIN
app.post("/api/auth/login", (req, res) => {
    const { email, password } = req.body;

    const user = users.find(
        u => u.email === email && u.password === password
    );

    if (!user) {
        return res.status(400).json({
            message: "Invalid credentials",
            token: "",
            user: null,
            tmdbApiKey: "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI1NDc4NzMxNGUwYjk2ZGI4MDEwYmVkYmUyZWU1ZjM4MyIsIm5iZiI6MTc3NDY3NzE5OS42MzkwMDAyLCJzdWIiOiI2OWM3NmNjZmE1MWI3MDBkZTBhZDk5ZTUiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.75X3e7ohFkvvQptDY6grUkLDChHES-NMZG74G-J9Xvs"
        });
    }

    res.json({
        message: "Login successful",
        token: "abc123",
        user: {
            id: user.id,
            name: user.name,
            email: user.email
        },
        tmdbApiKey: "eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiI1NDc4NzMxNGUwYjk2ZGI4MDEwYmVkYmUyZWU1ZjM4MyIsIm5iZiI6MTc3NDY3NzE5OS42MzkwMDAyLCJzdWIiOiI2OWM3NmNjZmE1MWI3MDBkZTBhZDk5ZTUiLCJzY29wZXMiOlsiYXBpX3JlYWQiXSwidmVyc2lvbiI6MX0.75X3e7ohFkvvQptDY6grUkLDChHES-NMZG74G-J9Xvs"
    });
});

// TEST
app.get("/", (req, res) => {
    res.send("API Running");
});

app.listen(3000, () => console.log("Server running"));