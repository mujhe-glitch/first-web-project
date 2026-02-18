//package com.royal.controller;
//
//import java.io.IOException;
//import java.util.ArrayList;
//
//import com.royal.bean.StudentBean;
//import com.royal.bean.UserBean;
//import com.royal.dao.StudentDao;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//
//public class ListStudentServlet extends HttpServlet
//{
//	@Override
//	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
//	{
//		System.out.println("ListStudentServlet : service()");
//		
//		HttpSession session =  	request.getSession(false);
//		
//		if(session != null) 
//		{
//			UserBean userBean = (UserBean)session.getAttribute("userBean");
//			if(userBean!=null) 
//			{
//				StudentDao dao = new StudentDao();
//				
//				int page = 1;
//				int recordsPerPage=10;
//				if(request.getParameter("page")!=null) {
//					page = Integer.parseInt(request.getParameter("page"));
//				}
//				
//				int start = (page - 1 ) * recordsPerPage;
//				
//				
//				ArrayList<StudentBean> list = dao.getAllStudentRecords();
//				int totalRecords = dao.getAllStudentRecords();
//				int totalPages = (int)Math.ceil(totalRecords * 1.0 / recordsPerPage);
//				
//				request.setAttribute("list", list);
//				
//				System.out.println("ListStudentServlet records count: " + list.size());
//				
//				request.getRequestDispatcher("studlist.jsp").forward(request, response);
//			
//			}else 
//			{
//				request.setAttribute("loginAccess", "<font color='red'> Please Enter login first.</font");
//				request.getRequestDispatcher("login.jsp").forward(request, response);
//			}
//		}else 
//		{
//			request.setAttribute("loginAccess", "<font color='red'> Please Enter login first.</font");
//			request.getRequestDispatcher("login.jsp").forward(request, response);
//		}
//	}
//}
//
//

package com.royal.controller;

import java.io.IOException;
import java.util.ArrayList;

import com.royal.bean.StudentBean;
import com.royal.bean.UserBean;
import com.royal.dao.StudentDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class ListStudentServlet extends HttpServlet
{
	@Override
	protected void service(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException 
	{
		System.out.println("ListStudentServlet : service()");
		
		HttpSession session = request.getSession(false);
		
		if(session != null) 
		{
			UserBean userBean = (UserBean) session.getAttribute("userBean");
			
			if(userBean != null) 
			{
				StudentDao dao = new StudentDao();
				
				int page = 1;
				int recordsPerPage = 10;
				
				if(request.getParameter("page") != null) {
					page = Integer.parseInt(request.getParameter("page"));
				}
				
				int start = (page - 1) * recordsPerPage;
				
				ArrayList<StudentBean> list = dao.getStudentsByPage(start, recordsPerPage);
				
				int totalRecords = dao.getTotalRecords();
				
				int totalPages = (int) Math.ceil(totalRecords * 1.0 / recordsPerPage);
				
				request.setAttribute("list", list);
				request.setAttribute("currentPage", page);
				request.setAttribute("totalPages", totalPages);
				
				System.out.println("Records on this page: " + list.size());
				
				request.getRequestDispatcher("studlist.jsp").forward(request, response);
			}
			else 
			{
				request.setAttribute("loginAccess", "<font color='red'> Please Enter login first.</font>");
				request.getRequestDispatcher("login.jsp").forward(request, response);
			}
		}
		else 
		{
			request.setAttribute("loginAccess", "<font color='red'> Please Enter login first.</font>");
			request.getRequestDispatcher("login.jsp").forward(request, response);
		}
	}
}