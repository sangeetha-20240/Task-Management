package com.controller;

import java.io.IOException;

import com.Daointerface.UserDao;
import com.Model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
//	private static final long serialVersionUID = 1L;
    public LoginController() {
        
    }
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("hey!! iam login controller");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		System.out.println(email+" "+password);

	
		UserDao us=new UserDao();
		String status=us.loginuser(email,password);
		System.out.println("Status = " + status);
		if(status.equals("success")) {
				System.out.println("login sucessfully");

			response.sendRedirect("Taskhome.jsp");

		}else {
			System.out.println("invailed email or password");
			RequestDispatcher rd=request.getRequestDispatcher("login.jsp");
			rd.forward(request, response);
		
		
		
	}

	}
}

