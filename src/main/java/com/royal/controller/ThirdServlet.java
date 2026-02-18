package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class ThirdServlet extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		ServletConfig config = getServletConfig();
		
		String urlName = config.getInitParameter("urlName");
		String driverClass = config.getInitParameter("driverClass");
		String userName = config.getInitParameter("userName");
		String password = config.getInitParameter("password");
		
		PrintWriter out = resp.getWriter();
		
		out.print("<b> Url Name </b> : "+urlName+"</br>");
		out.print("<b> Driver Class </b> : "+driverClass+"</br>");
		out.print("<b> userName </b> : "+userName+"</br>");
		out.print("<b> Password </b> : "+password+"</br>");
		
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doGet(req, resp);
	}
}
