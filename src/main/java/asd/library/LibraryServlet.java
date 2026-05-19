package asd.library;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class LibraryServlet extends javax.servlet.http.HttpServlet {

    private String page = """
<html>
<head>
<title>Book {title}</title>
<body>
    
</body>
</html>
"""
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        process(request, response, request.getParameter("data"));
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        process(request, response, request.getParameter("data"));
    }

    private void process(HttpServletRequest request, HttpServletResponse response, String data) throws IOException {
        response.setStatus(200);
        response.getWriter().write(responseTemplate1);
        if (data != null) {
            response.getWriter().write(data);
        } else {
            response.getWriter().write("data is not provided");
        }
        response.getWriter().write(responseTemplate2);
    }
}
