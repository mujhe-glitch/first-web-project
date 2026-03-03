package com.royal.listener;

import jakarta.servlet.ServletRequestEvent;
import jakarta.servlet.ServletRequestListener;
import jakarta.servlet.annotation.WebListener;


public class TestServletRequestListener implements ServletRequestListener 
{
	@Override
	public void requestInitialized(ServletRequestEvent sre) {
		System.out.println("Test Servlet REquest Listener requestInitialized");
	}
	@Override
	public void requestDestroyed(ServletRequestEvent sre) {
		System.out.println("test servlet request listner requestdestroy");
	}
	
	
}
