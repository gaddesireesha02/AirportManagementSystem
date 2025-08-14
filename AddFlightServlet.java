package com.airport;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/addFlight")
public class AddFlightServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String destination = request.getParameter("destination");
        String time = request.getParameter("time");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/airportdb", "root", "Sireesha");

            PreparedStatement pst = con.prepareStatement(
                "INSERT INTO flights (name, destination, time) VALUES (?, ?, ?)");
            pst.setString(1, name);
            pst.setString(2, destination);
            pst.setString(3, time);
            pst.executeUpdate();

            con.close();
            response.sendRedirect("index.html");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}