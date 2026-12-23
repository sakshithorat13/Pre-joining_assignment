
package com.studentportal;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        
        if (name == null || email == null || password == null ||
            name.trim().isEmpty() ||
            email.trim().isEmpty() ||
            password.isEmpty()) {

            response.sendRedirect("register.jsp?error=empty");
            return;
        }

        name = name.trim();
        email = email.trim().toLowerCase();

        if (password.length() < 6) {

            response.sendRedirect("register.jsp?error=short");
            return;
        }

        // Check duplicate 
        if (UserStore.students.containsKey(email)) {

            response.sendRedirect("register.jsp?error=exists");
            return;
        }

       
        Student student = new Student(name, email, password);

        // Store student
        UserStore.students.put(email, student);
        //Redirect 
        response.sendRedirect("login.jsp?registered=1");

    }
}
