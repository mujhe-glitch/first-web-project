package com.royal.controller;

import java.io.IOException;

import com.royal.bean.StudentBean;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ThirteenServlet extends HttpServlet
{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		StudentBean s1 = new StudentBean(1,"Sagar",11);
		StudentBean s2 = new StudentBean(2,"Ramesh",12);
		StudentBean s3 = new StudentBean(3,"Ankur",11);
		
		//Application Scope Data Application Get DAta From ALL Servlet + jsp
		
		ServletContext context = getServletContext();
		context.setAttribute("Student1", s1);
		context.setAttribute("Student2", s2);
		context.setAttribute("Student3", s3);
		
		System.out.println("ThirteenServlet ------------Service --- s1-s2-s3----Store Aplication");
	}
}
