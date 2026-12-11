package com.controller;

import java.io.IOException;
import java.util.List;

import com.Daointerface.UserDao;
import com.Model.Task;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CreateTaskController")
public class CreateTaskController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("========== CREATE TASK GET ==========");

        request.getRequestDispatcher("CreateTask.jsp")
               .forward(request, response);
    }


    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("========== CREATE TASK POST ==========");

        String taskName = request.getParameter("task_name");
        String description = request.getParameter("task_description");
        String storyPoint = request.getParameter("story_point");
        String assignTo = request.getParameter("assign_to");

        System.out.println("Task Name     = " + taskName);
        System.out.println("Description   = " + description);
        System.out.println("Story Point   = " + storyPoint);
        System.out.println("Assign To     = " + assignTo);
        Task t=new Task();
        t.setTask_name(taskName);
        t.setTask_description(description);
        t.setStory_point(Integer.parseInt(storyPoint));  
        t.setAssign_to(assignTo);
        UserDao ud=new UserDao();
        List<Task> status=ud.getAllTasks();
        if (status != null) {

            System.out.println("TASK INSERTED SUCCESSFULLY");

            response.sendRedirect("ViewTaskController");

        } else {

            System.out.println("TASK INSERT FAILED");

            response.sendRedirect("CreateTask.jsp");
        }
        response.setContentType("text/html");

        response.getWriter().println(
            "<h2>CreateTaskController POST is working</h2>"
        );

    }
}