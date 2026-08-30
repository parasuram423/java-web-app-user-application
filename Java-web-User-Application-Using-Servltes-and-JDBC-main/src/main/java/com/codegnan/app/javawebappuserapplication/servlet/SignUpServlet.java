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

public class SignUpServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int userId = Integer.parseInt(request.getParameter("uid"));
        String firstName = request.getParameter("fname");
        String lastName = request.getParameter("lname");
        int credentialId = Integer.parseInt(request.getParameter("cid"));
        String username = request.getParameter("uname");
        String password = request.getParameter("pass");

        String url = "jdbc:mysql://localhost:3306/servlet";
        String dbUsername = "root";
        String dbPassword = "Parasuram@6281";

        String sql = "INSERT INTO users "
                + "(User_Id, First_Name, Last_Name, Credential_Id, Username, Password) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(
                    url, dbUsername, dbPassword);

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setInt(1, userId);
            statement.setString(2, firstName);
            statement.setString(3, lastName);
            statement.setInt(4, credentialId);
            statement.setString(5, username);
            statement.setString(6, password);

            int result = statement.executeUpdate();

            if (result > 0) {
                out.println("<h1>User Registered Successfully</h1>");
                out.println("<a href='index.html'>Go Home</a>");
            } else {
                out.println("<h1>User Registration Failed</h1>");
            }

            statement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}