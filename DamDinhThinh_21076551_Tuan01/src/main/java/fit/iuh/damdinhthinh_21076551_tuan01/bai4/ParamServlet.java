package fit.iuh.damdinhthinh_21076551_tuan01.bai4;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(
        name = "ParamServlet",
        urlPatterns = {"/param"},
        initParams = {
                @WebInitParam(name = "author", value = "Dam Dinh Thinh"),
                @WebInitParam(name = "version", value = "1.0")
        }
)
public class ParamServlet extends HttpServlet {

    private String author;
    private String version;

    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        author = config.getInitParameter("author");
        version = config.getInitParameter("version");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        ServletContext context = getServletContext();
        String appName = context.getInitParameter("appName");

        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<html><body>");
            out.println("<h2>Thông tin từ init-param:</h2>");
            out.println("<p>Tác giả: " + author + "</p>");
            out.println("<p>Phiên bản: " + version + "</p>");

            out.println("<h2>Thông tin từ context-param:</h2>");
            out.println("<p>Tên ứng dụng: " + appName + "</p>");
            out.println("</body></html>");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response); // Cho tiện, POST gọi lại GET
    }
}
