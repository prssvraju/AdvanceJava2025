import javax.servlet.ServletContext;    
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;  
import javax.servlet.annotation.WebListener;
public class CountUserListener implements HttpSessionListener {
    ServletContext ctx =null;
    static int total = 0,current = 0;

    @Override
    public void sessionCreated(HttpSessionEvent se) {
        ctx = se.getSession().getServletContext();
        ctx.setAttribute("total", ++total);
        ctx.setAttribute("current", ++current);
    }
    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        ctx = se.getSession().getServletContext();
        ctx.setAttribute("current", --current);
    }
} 
