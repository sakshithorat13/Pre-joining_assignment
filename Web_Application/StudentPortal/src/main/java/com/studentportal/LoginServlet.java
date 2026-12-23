
package com.studentportal;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || password == null ||
            email.trim().isEmpty() || password.isEmpty()) {

            response.sendRedirect("login.jsp?error=1");
            return;
        }

        email = email.trim().toLowerCase();

        
        Student student = UserStore.students.get(email);

        // Check password
        if (student != null &&
                student.getPassword().equals(password)) {

            HttpSession session = request.getSession();

            session.setAttribute("studentName", student.getName());
            session.setAttribute("studentEmail", student.getEmail());

            response.sendRedirect("welcome.jsp");

        } else {

            response.sendRedirect("login.jsp?error=1");

        }

    }
}
