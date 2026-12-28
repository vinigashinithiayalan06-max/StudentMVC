
package com.student.controller;

import com.student.dao.StudentDAO;
import com.student.model.Student;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet(name = "StudentServlet", urlPatterns = {"/students"})
public class StudentServlet extends HttpServlet {

    private StudentDAO studentDAO;

    @Override
    public void init() {
        studentDAO = new StudentDAO();
    }

    // READ: Display students or open add student form
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("new".equals(action)) {
            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("add-student.jsp");
            dispatcher.forward(request, response);
            return;
        }

        try {
            List<Student> listStudents = studentDAO.getAllStudents();

            request.setAttribute("studentList", listStudents);

            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("list-students.jsp");

            dispatcher.forward(request, response);

        } catch (SQLException e) {
            throw new ServletException(
                    "Database error while fetching students", e);
        }
    }

    // CREATE: Save new student
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String matricNo = request.getParameter("matricNo");
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String program = request.getParameter("program");

        Student newStudent = new Student();
        newStudent.setMatricNo(matricNo);
        newStudent.setName(name);
        newStudent.setEmail(email);
        newStudent.setProgram(program);

        try {
            studentDAO.addStudent(newStudent);

        } catch (SQLException e) {
            throw new ServletException(
                    "Database error while adding student", e);
        }

        response.sendRedirect("students");
    }
}
