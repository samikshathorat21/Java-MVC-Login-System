package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.LoginAunthenticator;

import java.io.IOException;

import dto.UserDTO;

public class LoginChecker extends HttpServlet 
{
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		response.sendRedirect("login.html");
	}
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		String username = request.getParameter("username");
		String password = request.getParameter("password");	
		
		UserDTO user = new UserDTO();
		user.setUsername(username);
		user.setPassword(password);
		
		LoginAunthenticator l1 = new LoginAunthenticator();
		boolean login = l1.isLogin(user);
		
		if(login)
		{
			HttpSession session = request.getSession(true);  
			session.setAttribute("username", username);
			response.sendRedirect("home.jsp");
		}
		 
		else 
		{
			response.sendRedirect("login.html");
		}
		
	}
}
