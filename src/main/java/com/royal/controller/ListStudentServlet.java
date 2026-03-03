package com.royal.controller;

import java.io.IOException;
import java.util.List;

import com.royal.bean.StudentBean;
import com.royal.bean.UserBean;
import com.royal.dao.StudentDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class ListStudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("ListStudentServlet : doGet()");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userBean") == null) {

            request.setAttribute("loginAccess",
                    "<font color='red'> Please Enter login first.</font>");
            request.getRequestDispatcher("login.jsp").forward(request, response);
            return;
        }

        int page = 1;
        int recordsPerPage = 10;

        if (request.getParameter("page") != null) {
            page = Integer.parseInt(request.getParameter("page"));
        }

        if (request.getParameter("size") != null) {
            recordsPerPage = Integer.parseInt(request.getParameter("size"));
        }

        StudentDao dao = new StudentDao();

        int totalRecords = dao.getTotalRecords();

        int totalPages = (int) Math.ceil((double) totalRecords / recordsPerPage);

        int start = (page - 1) * recordsPerPage;

        List<StudentBean> list = dao.getStudents(start, recordsPerPage);

        request.setAttribute("list", list);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("size", recordsPerPage);

        System.out.println("Records on this page: " + list.size());

        request.getRequestDispatcher("studlist.jsp").forward(request, response);
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("ListStudentServlet : doPost()");
        doGet(request, response);
    }
}
