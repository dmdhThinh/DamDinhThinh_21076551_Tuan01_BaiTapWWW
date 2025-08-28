package fit.iuh.damdinhthinh_21076551_tuan01.bai5;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "RegistrationServlet", urlPatterns = {"/register"})
public class RegistrationServlet extends HttpServlet {

    // Hiển thị form hoặc xử lý nếu submit bằng GET
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Nếu form chưa submit (không có tham số) -> hiển thị form
        if (request.getParameterMap().isEmpty()) {
            showForm(request, response);
        } else {
            printResultPage("GET", request, response);
        }
    }
    // Xử lý form khi submit bằng POST
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        printResultPage("POST", request, response);
    }

    // ========== helper methods ==========

    private void showForm(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = response.getWriter()) {
            out.println("<!doctype html><html><head><meta charset='UTF-8'><title>Register</title>");
            out.println("<style>");
            out.println("body{font-family:Arial,Helvetica,sans-serif;background:#f4f6f8;display:flex;justify-content:center;align-items:center;height:100vh;margin:0;}");
            out.println(".container{background:#fff;padding:30px;border-radius:12px;box-shadow:0 4px 12px rgba(0,0,0,0.1);width:400px}");
            out.println("h1{text-align:center;color:#333;margin-bottom:20px}");
            out.println("label{display:block;margin-top:12px;font-weight:bold;color:#444}");
            out.println("input,select,textarea{width:100%;padding:8px 10px;margin-top:4px;border:1px solid #ccc;border-radius:6px;box-sizing:border-box}");
            out.println("textarea{resize:vertical}");
            out.println(".btn{margin-top:18px;padding:10px;width:100%;border:none;border-radius:8px;background:#007bff;color:#fff;font-size:16px;cursor:pointer;}");
            out.println(".btn:hover{background:#0056b3}");
            out.println("</style>");
            out.println("</head><body>");
            out.println("<div class='container'>");
            out.println("<h1>Registration Form</h1>");
            out.println("<form method='post' action='" + request.getContextPath() + "/register'>");

            out.println("<label>First Name</label><input name='firstName' required>");
            out.println("<label>Last Name</label><input name='lastName' required>");
            out.println("<label>Username</label><input name='username' required>");
            out.println("<label>E-mail</label><input type='email' name='email' required>");
            out.println("<label>Password</label><input type='password' name='password' required>");

            out.println("<label>Country</label>");
            out.println("<select name='country'>");
            out.println("<option value='VN'>Viet Nam</option>");
            out.println("<option value='US'>United States</option>");
            out.println("<option value='JP'>Japan</option>");
            out.println("</select>");

            out.println("<label>Interests</label>");
            out.println("<input type='checkbox' name='interests' value='coding'> Coding ");
            out.println("<input type='checkbox' name='interests' value='music'> Music ");
            out.println("<input type='checkbox' name='interests' value='sports'> Sports ");

            out.println("<label>Short Bio</label>");
            out.println("<textarea name='bio' rows='4' placeholder='Say something about yourself...'></textarea>");

            out.println("<button type='submit' class='btn'>Submit</button>");
            out.println("</form>");
            out.println("</div></body></html>");
        }
    }

    private void printResultPage(String method, HttpServletRequest request, HttpServletResponse response)
            throws IOException {

        String firstName = request.getParameter("firstName");
        String lastName  = request.getParameter("lastName");
        String username  = request.getParameter("username");
        String email     = request.getParameter("email");
        String country   = request.getParameter("country");
        String[] interests = request.getParameterValues("interests");
        String bio       = request.getParameter("bio");

        String interestsStr = (interests == null) ? "(none)" : String.join(", ", interests);

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!doctype html><html><head><meta charset='UTF-8'><title>Result</title></head><body>");
            out.println("<h2>Kết quả submit (" + method + ")</h2>");
            out.println("<p>First Name: " + firstName + "</p>");
            out.println("<p>Last Name: " + lastName + "</p>");
            out.println("<p>Username: " + username + "</p>");
            out.println("<p>Email: " + email + "</p>");
            out.println("<p>Password: ******** (ẩn)</p>");
            out.println("<p>Country: " + country + "</p>");
            out.println("<p>Interests: " + interestsStr + "</p>");
            out.println("<p>Bio: " + bio + "</p>");

            out.println("<p><a href='" + request.getContextPath() + "/register'>Quay lại form</a></p>");
            out.println("</body></html>");
        }
    }
}
