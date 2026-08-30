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

public class DeleteUserServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int userId = Integer.parseInt(request.getParameter("uid"));

        String url = "jdbc:mysql://localhost:3306/servlet";
        String dbUsername = "root";
        String dbPassword = "Parasuram@6281";

        String sql = "DELETE FROM users WHERE User_Id = ?";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(
                    url, dbUsername, dbPassword);

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, userId);

            int result = statement.executeUpdate();

            if (result > 0) {
                out.println("<h1>User Deleted Successfully</h1>");
            } else {
                out.println("<h1>User ID Not Found</h1>");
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