package org.example.bai4ss8.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example.bai4ss8.dto.RegisterRequest;
import org.example.bai4ss8.service.RegisterService;
import org.example.bai4ss8.validation.ValidationError;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;

@WebServlet(name = "registerServlet", value = "/register")
public class RegisterServlet extends HttpServlet {
    private final RegisterService registerService = new RegisterService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        renderPage(response, new RegisterRequest(), Collections.<ValidationError>emptyList(), null);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");

        RegisterRequest registerRequest = new RegisterRequest(
                request.getParameter("username"),
                request.getParameter("password"),
                request.getParameter("confirmPassword")
        );

        List<ValidationError> errors = registerService.validate(registerRequest);
        if (errors.isEmpty()) {
            renderPage(response, new RegisterRequest(), Collections.<ValidationError>emptyList(), "Dang ky thanh cong.");
            return;
        }

        renderPage(response, registerRequest, errors, null);
    }

    private void renderPage(HttpServletResponse response,
                            RegisterRequest registerRequest,
                            List<ValidationError> errors,
                            String successMessage) throws IOException {
        response.setContentType("text/html; charset=UTF-8");

        PrintWriter out = response.getWriter();
        out.println("<!DOCTYPE html>");
        out.println("<html><head><meta charset='UTF-8'><title>Dang ky</title>");
        out.println("<style>");
        out.println("body{font-family:Arial,sans-serif;background:#f4f7fb;padding:32px;}");
        out.println(".card{max-width:480px;margin:auto;background:#fff;padding:24px;border-radius:12px;box-shadow:0 10px 30px rgba(0,0,0,.08);}");
        out.println("label{display:block;margin-top:12px;font-weight:bold;}");
        out.println("input{width:100%;padding:10px;margin-top:6px;box-sizing:border-box;}");
        out.println(".error{color:#c62828;margin:8px 0;}");
        out.println(".success{color:#2e7d32;margin-bottom:12px;font-weight:bold;}");
        out.println("button{margin-top:16px;padding:10px 16px;border:none;background:#1565c0;color:#fff;border-radius:6px;cursor:pointer;}");
        out.println("</style></head><body>");
        out.println("<div class='card'>");
        out.println("<h1>Form Dang ky</h1>");

        if (successMessage != null) {
            out.println("<div class='success'>" + escapeHtml(successMessage) + "</div>");
        }

        if (!errors.isEmpty()) {
            out.println("<div class='error'>");
            out.println("<ul>");
            for (ValidationError error : errors) {
                out.println("<li>" + escapeHtml(error.getMessage()) + "</li>");
            }
            out.println("</ul>");
            out.println("</div>");
        }

        out.println("<form method='post' action='register'>");
        out.println("<label for='username'>Username</label>");
        out.println("<input id='username' name='username' type='text' value='" + escapeHtml(nullToEmpty(registerRequest.getUsername())) + "' />");

        out.println("<label for='password'>Password</label>");
        out.println("<input id='password' name='password' type='password' />");

        out.println("<label for='confirmPassword'>Confirm Password</label>");
        out.println("<input id='confirmPassword' name='confirmPassword' type='password' />");

        out.println("<button type='submit'>Dang ky</button>");
        out.println("</form>");
        out.println("</div></body></html>");
    }

    private String nullToEmpty(String value) {
        return value == null ? "" : value;
    }

    private String escapeHtml(String value) {
        return value
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }
}
