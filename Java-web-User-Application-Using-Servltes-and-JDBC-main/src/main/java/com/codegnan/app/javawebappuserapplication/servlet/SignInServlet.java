 package com.codegnan.app.javawebappuserapplication.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class SignInServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("uname");
        String password = request.getParameter("lpass");

        String url = "jdbc:mysql://localhost:3306/servlet";
        String dbUsername = "root";
        String dbPassword = "Parasuram@6281";

        String sql = "SELECT * FROM users WHERE Username = ? AND Password = ?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(
                    url, dbUsername, dbPassword);

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, username);
            statement.setString(2, password);

            ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {

                out.println("<h1>Login Successful</h1>");
                out.println("<h2>Welcome " + resultSet.getString("First_Name") + "</h2>");
                out.println("<br>");
                out.println("<a href='index.html'>Go Home</a>");

            } else {

                out.println("<h1>Invalid Username or Password</h1>");
                out.println("<br>");
                out.println("<a href='signin-form.html'>Try Again</a>");
            }

            resultSet.close();
            statement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}