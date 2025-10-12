import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

public class MyServletLF extends HttpServlet {

    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        System.out.println("Servlet initialized.");
    }

    public void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
     
               PrintWriter out = response.getWriter();
               out.println("Servlet service called.");
               //scontext is an object of Servlet Context which is common for entair project
               ServletContext scontext=request.getServletContext();
               String res =scontext.getInitParameter("name");
               out.println("COntext "+res);

               ServletConfig sconfig=getServletConfig();
               String res1 =sconfig.getInitParameter("name");
               out.println("Config "+res1);
    }

    public void destroy() {
        System.out.println("Servlet destroyed.");
    }

}