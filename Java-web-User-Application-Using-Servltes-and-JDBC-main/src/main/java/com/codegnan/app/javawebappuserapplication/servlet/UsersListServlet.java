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

public class UsersListServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String url = "jdbc:mysql://localhost:3306/servlet";
        String dbUsername = "root";
        String dbPassword = "Parasuram@6281";

        String sql = "SELECT * FROM users";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(
                    url, dbUsername, dbPassword);

            PreparedStatement statement = connection.prepareStatement(sql);

            ResultSet resultSet = statement.executeQuery();

            out.println("<html>");
            out.println("<head>");
            out.println("<title>Users List</title>");
            out.println("</head>");
            out.println("<body>");

            out.println("<h1>PARASURAM USER LIST</h1>");

            out.println("<table border='1' cellpadding='10'>");

            out.println("<tr>");
            out.println("<th>User ID</th>");
            out.println("<th>First Name</th>");
            out.println("<th>Last Name</th>");
            out.println("<th>Credential ID</th>");
            out.println("<th>Username</th>");
            out.println("<th>Password</th>");
            out.println("</tr>");

            while (resultSet.next()) {

                out.println("<tr>");

                out.println("<td>" + resultSet.getInt("User_Id") + "</td>");

                out.println("<td>" + resultSet.getString("First_Name") + "</td>");

                out.println("<td>" + resultSet.getString("Last_Name") + "</td>");

                out.println("<td>" + resultSet.getInt("Credential_Id") + "</td>");

                out.println("<td>" + resultSet.getString("Username") + "</td>");

                out.println("<td>" + resultSet.getString("Password") + "</td>");

                out.println("</tr>");
            }

            out.println("</table>");

            out.println("<br><br>");
            out.println("<a href='index.html'>Go Home</a>");

            out.println("</body>");
            out.println("</html>");

            resultSet.close();
            statement.close();
            connection.close();

        } catch (Exception e) {
            e.printStackTrace(out);
        }
    }
}