 package com.codegnan.app.javawebappuserapplication.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ChangePasswordServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int userId = Integer.parseInt(request.getParameter("uid"));
        String username = request.getParameter("uname");
        String newPassword = request.getParameter("npass");

        String url = "jdbc:mysql://localhost:3306/servlet";
        String dbUsername = "root";
        String dbPassword = "Parasuram@6281";

        String sql = "UPDATE users SET Password = ? WHERE User_Id = ? AND Username = ?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(
                    url, dbUsername, dbPassword);

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, newPassword);
            statement.setInt(2, userId);
            statement.setString(3, username);

            int result = statement.executeUpdate();

            if (result > 0) {
                out.println("<h1>Password Changed Successfully</h1>");
            } else {
                out.println("<h1>User ID or Username is incorrect</h1>");
            }

            out.println("<br>");
            out.println("<a href='index.html'>Go Home</a>");

            statement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}