package fit.iuh.damdinhthinh_21076551_tuan01.bai3;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "UserServlet", urlPatterns = {"/user"})
public class UserServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Tạo object User mẫu
        User user = new User(1, "Nguyen Van A", "nguyenvana@example.com");

        // Set content type JSON
        response.setContentType("application/json;charset=UTF-8");

        // Convert object -> JSON string bằng Jackson
        ObjectMapper mapper = new ObjectMapper();
        String json = mapper.writeValueAsString(user);

        // Trả về cho client
        response.getWriter().write(json);
    }
}

