import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.ServletContext;
public class LoginServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		String name=request.getParameter("name");
		String password=request.getParameter("password");
		HttpSession session =request.getSession();
		session.setAttribute("name", name);
		ServletContext ctx = session.getServletContext();
		int total = (Integer) ctx.getAttribute("total");
		int current = (Integer) ctx.getAttribute("current");
		out.println("<html><body>");
		out.println("<h1>Welcome " + name + "</h1>");
		out.println("<p>Total users: " + total + "</p>");
		out.println("<p>Current users: " + current + "</p>");
		out.println("<a href='LogoutServlet'>Logout</a>");
		out.println("</body></html>");
		out.close();
	}

}
