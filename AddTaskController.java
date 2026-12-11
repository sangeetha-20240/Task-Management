package com.controller;

import java.io.IOException;

import com.Daointerface.UserDao;
import com.Model.Task;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddTaskController")
public class AddTaskController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Open Add Task page
    @Override
    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher rd =
                request.getRequestDispatcher("AddTask.jsp");

        rd.forward(request, response);
    }


    // Save Task
    @Override
    protected void doPost(HttpServletRequest request,
                           HttpServletResponse response)
            throws ServletException, IOException {
    	System.out.println("request from the add task");
        String taskname = request.getParameter("taskname");
        String description = request.getParameter("description");
        String storypointString = request.getParameter("storypoint");
        String assignto = request.getParameter("assignto");

        int storypoint = Integer.parseInt(storypointString);

        Task t=new Task();

        t.setTask_name(taskname);
        t.setTask_description(description);
        t.setStory_point(storypoint);
        t.setAssign_to(assignto);

        UserDao ud=new UserDao();
        boolean status=ud.addTask(t);

        

        if (status) {

            response.sendRedirect("ViewTaskController");

        } else {

            request.setAttribute("error",
                    "Task could not be added!");

            RequestDispatcher rd =
                    request.getRequestDispatcher("AddTask.jsp");

            rd.forward(request, response);
        }
    }
}
