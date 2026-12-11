package com.controller;

import java.io.IOException;
import java.util.List;

import com.Daointerface.UserDao;
import com.Model.Task;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ViewTaskController")
public class ViewTaskController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {
    	System.out.println("requset from the view ");

        UserDao ud=new UserDao();

        List<Task> list = ud.getAllTasks();
        System.out.println("Task list = " + list);

        request.setAttribute("taskList", list	);

        RequestDispatcher rd =
                request.getRequestDispatcher("ViewTask.jsp");

        rd.forward(request, response);
    }
}
