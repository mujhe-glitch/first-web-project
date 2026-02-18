package com.royal.controller;
import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws jakarta.servlet.ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String enroll = request.getParameter("enroll");
        String branch = request.getParameter("branch");
        String sem = request.getParameter("sem");

        if (name.isEmpty() || enroll.isEmpty() || branch.isEmpty() || sem.isEmpty()) {
            out.println("<h2 style='color:red'>All fields are required!</h2>");
            out.println("<a href='index.html'>Go Back</a>");
            return;
        }

        out.println("<h2>Registration Successful</h2>");
        out.println("<p>Student <b>" + name + "</b> (Enrollment: <b>" + enroll +
                "</b>) registered successfully in <b>" + branch +
                "</b> Semester <b>" + sem + "</b>.</p>");
    }
}
