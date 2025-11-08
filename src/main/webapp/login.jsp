<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head>
    <title>Welcome to Chatter Stack</title>
    <style>
        body {
            font-family: 'Segoe UI', Arial, sans-serif;
            background: #f5f6fa;
            margin: 0; padding: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
        }
        .welcome-container {
            background: rgba(255,255,255,0.9);
            padding: 50px 70px;
            border-radius: 15px;
            box-shadow: 0 4px 15px #8078ca66;
            text-align: center;
            max-width: 400px;
            width: 100%;
        }
        .welcome-container h1 {
            margin-bottom: 20px;
            color: #6c63ff;
            font-size: 2.5em;
        }
        .welcome-container p.description {
            font-size: 1.1em;
            margin-bottom: 35px;
            color: #444;
        }
        .welcome-container input[type="text"], .welcome-container input[type="email"] {
            padding: 12px 14px;
            font-size: 1em;
            width: 100%;
            border: 1.6px solid #bfcfff;
            border-radius: 10px;
            margin-bottom: 25px;
            box-sizing: border-box;
            font-family: inherit;
            outline: none;
        }
        .enter-btn {
            background: #6c63ff;
            color: white;
            border: none;
            padding: 15px 42px;
            font-size: 1.2em;
            border-radius: 10px;
            cursor: pointer;
            box-shadow: 0 2px 7px #b6c7ed66;
            transition: background-color 0.3s;
            width: 100%;
        }
        .enter-btn:hover {
            background: #4a47bb;
        }
        .error-msg {
            color: #e74c3c;
            margin-bottom: 20px;
            font-size: 1em;
        }
    </style>
</head>
<body>
    <div class="welcome-container">
        <h1>Welcome to Chatter Stack</h1>
        <p class="description">Java-based web chatbot. Enter your name and email to start chatting!</p>
        <%
            String error = "";
            if ("POST".equalsIgnoreCase(request.getMethod())) {
                String name = request.getParameter("username");
                String email = request.getParameter("email");
                System.out.println("Submitted name: " + name);
                System.out.println("Submitted email: " + email);
                if (name == null || name.trim().isEmpty()) {
                    error = "Please enter your name.";
                } else if (email == null || email.trim().isEmpty()) {
                    error = "Please enter your email.";
                } else if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
                    error = "Please enter a valid email address.";
                } else {
                    Connection conn = null;
                    PreparedStatement stmt = null;
                    try {
                        Class.forName("com.mysql.cj.jdbc.Driver");
                        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/chatbot_db", "root", "root");
                        String sql = "INSERT INTO users (username, email) VALUES (?, ?)";
                        stmt = conn.prepareStatement(sql);
                        stmt.setString(1, name.trim());
                        stmt.setString(2, email.trim());
                        int rowsInserted = stmt.executeUpdate();
                        System.out.println("Rows inserted: " + rowsInserted);
                        if (rowsInserted > 0) {
                            response.sendRedirect("index.jsp?username=" +
                                java.net.URLEncoder.encode(name.trim(), "UTF-8") + "&email=" +
                                java.net.URLEncoder.encode(email.trim(), "UTF-8"));
                            return;
                        } else {
                            error = "Failed to save user data.";
                        }
                    } catch (SQLException se) {
                        error = "Database error: " + se.getMessage();
                        System.out.println("SQLException: " + se.getMessage());
                    } catch (Exception e) {
                        error = "Error: " + e.getMessage();
                        System.out.println("Exception: " + e.getMessage());
                    } finally {
                        try { if (stmt != null) stmt.close(); } catch (Exception ex) {System.out.println(ex.getMessage());}
                        try { if (conn != null) conn.close(); } catch (Exception ex) {System.out.println(ex.getMessage());}
                    }
                }
            }
        %>
        <% if (!error.isEmpty()) { %>
            <div class="error-msg"><%= error %></div>
        <% } %>
        <form method="post">
            <input type="text" name="username" placeholder="Enter your name" autofocus />
            <input type="email" name="email" placeholder="Enter your email" />
            <input type="submit" value="Enter Chatbot" class="enter-btn" />
        </form>
    </div>
</body>
</html>
