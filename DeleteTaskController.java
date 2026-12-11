package com.controller;

import java.io.IOException;

import com.Daointerface.UserDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteTaskController")
public class DeleteTaskController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    public DeleteTaskController() {
        super();
    }

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("Request came for delete task");

        String taskId = request.getParameter("task_id");

        System.out.println("Task ID received = " + taskId);

        if (taskId == null || taskId.isEmpty()) {

            System.out.println("Task ID is missing");

            response.sendRedirect("ViewTaskController");

            return;
        }

        int id = Integer.parseInt(taskId);

        System.out.println("ID = " + id);

        UserDao ud = new UserDao();

        String status = ud.DeleteTaskByid(id);

        System.out.println("Delete status = " + status);

        response.sendRedirect("ViewTaskController");
    }
}