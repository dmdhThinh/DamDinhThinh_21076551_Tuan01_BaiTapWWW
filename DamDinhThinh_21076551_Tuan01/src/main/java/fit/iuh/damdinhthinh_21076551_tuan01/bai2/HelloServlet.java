package fit.iuh.damdinhthinh_21076551_tuan01.bai2;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "HelloServlet", urlPatterns = {"/hello-servlet"})
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            out.println("<!doctype html>");
            out.println("<html><head><meta charset='UTF-8'><title>Jakarta Servlet</title></head>");
            out.println("<body>");
            out.println("<h1>Xin chào từ doGet()!</h1>");
            out.println("<p>Thời gian server: " + java.time.LocalDateTime.now() + "</p>");
            out.println("</body></html>");
        }
    }
}
