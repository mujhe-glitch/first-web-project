package com.royal.controller;

import java.io.IOException;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class FifthServlet extends HttpServlet
{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		ServletContext context = getServletContext();
		String lang1 = context.getInitParameter("Lang 1");
		String lang2 = context.getInitParameter("Lang 2");
		String lang3 = context.getInitParameter("Lang 3");
		String lang4 = context.getInitParameter("Lang 4");
		String lang5 = context.getInitParameter("Lang 5");
	}
	
}
