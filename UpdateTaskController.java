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

@WebServlet("/UpdateTaskController")
public class UpdateTaskController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("UpdateTaskController called");

        String idString = request.getParameter("id");

        System.out.println("ID = " + idString);

        if (idString == null) {
            response.sendRedirect("ViewTaskController");
            return;
        }

        int id = Integer.parseInt(idString);

        UserDao ud = new UserDao();

        Task task = ud.FindTaskById(id);

        System.out.println("Task = " + task);

        if (task == null) {
            response.sendRedirect("ViewTaskController");
            return;
        }

        request.setAttribute("task", task);

        RequestDispatcher rd =
                request.getRequestDispatcher("UpdateTaskForm.jsp");

        rd.forward(request, response);
    }


    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("Update task request received");

        int id = Integer.parseInt(
                request.getParameter("taskId"));

        String taskName =
                request.getParameter("taskName");

        String taskDescription =
                request.getParameter("taskDescription");

        int storyPoints =
                Integer.parseInt(
                        request.getParameter("storyPoints"));

        String assignedTo =
                request.getParameter("assignedTo");


        Task task = new Task(
                taskName,
                taskDescription,
                storyPoints,
                assignedTo
        );

        task.setTask_id(id);

        UserDao ud = new UserDao();

        String status = ud.UpdateTaskbyid(task);

        if ("success".equals(status)) {

            response.sendRedirect("ViewTaskController");

        } else {

            response.sendRedirect(
                    "UpdateTaskController?id=" + id
            );
        }
    }
}
