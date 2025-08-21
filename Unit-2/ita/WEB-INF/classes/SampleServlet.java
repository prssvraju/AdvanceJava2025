import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class SampleServlet extends HttpServlet

{
        public void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException,IOException
        {
            res.setContentType("text/html");
            PrintWriter out=res.getWriter();
            
            ServletContext scontext=getServletContext();
            String name =scontext.getInitParameter("name");
            out.println("COntext "+name);

            
            ServletConfig sconfig=getServletConfig();
            String res1 =sconfig.getInitParameter("name");
            out.println("Config "+res1);
            out.println("IT-A");
        }

} 