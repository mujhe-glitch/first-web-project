package com.royal.controller;

import java.io.IOException;

import com.sun.net.httpserver.Request;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class FirstServlet extends HttpServlet 
{
	
	public void init() throws ServletException {
		System.out.println("-----------------------------------------------");
		System.out.println("FirstServlet Init method object created:"+this);
		System.out.println("-----------------------------------------------");
	}
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		System.out.println("===============================================");
		System.out.println("First Servlet Service()---- FirstServlet object "+this);
		
		resp.sendRedirect("https://www.google.com/");
//		System.out.println("Request obj:"+req);
//		System.out.println("Request.getRemoteHost() : "+req.getRemoteHost());
//		System.out.println("Request.getRemoteAddr() : "+req.getRemoteAddr());
//		System.out.println("Request.getRemotePort() : "+req.getRemotePort());
//		System.out.println("Request.getRemoteUser() : "+req.getRemoteUser());
//		System.out.println("Response obj:"+resp);
		
		
		
		System.out.println("===============================================");
	}
	@Override
	public void destroy() {
		System.out.println("FirstServlet delete method object deleted"+this);
	}
//	@Override
//	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		System.out.println("First servlet!!");
//	}
	
}

