package example.listners;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

/**
 * Application Lifecycle Listener implementation class WebAppListner
 *
 */
@WebListener
public class WebAppListner implements ServletContextListener {

    /**
     * Default constructor. 
     */
    public WebAppListner() {
        // TODO Auto-generated constructor stub
    }

	/**
     * @see ServletContextListener#contextInitialized(ServletContextEvent)
     */
    public void contextInitialized(ServletContextEvent sce)  { 
         // TODO Auto-generated method stub
    	System.out.println("Application is starting up...");
    	//Obtaining a handle to the application specific object i.e. ServletContext
    	ServletContext appContext = sce.getServletContext();
    	
    	//Binding some data at application level
    	appContext.setAttribute("ourSlogan", "Change is the way of life");
    }

	/**
     * @see ServletContextListener#contextDestroyed(ServletContextEvent)
     */
    public void contextDestroyed(ServletContextEvent sce)  { 
         // TODO Auto-generated method stub
    	System.out.println("Application is Shutting down...");
    }
	
}
