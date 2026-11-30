package example.servlets;

import jakarta.servlet.RequestDispatcher;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

import example.dao.AppDao;
import example.entity.Department;
import example.dao.DepartmentDao;

/**
 * Servlet implementation class DeptSearchServlet
 */
@WebServlet("/DeptSearchServlet")
public class DeptSearchServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public DeptSearchServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String dept_no = request.getParameter("dept_no");
		int deptNo = Integer.parseInt(dept_no);
		AppDao<Department,Integer> daoRef = new DepartmentDao();
		Department searchedDept = daoRef.getById(deptNo);
		RequestDispatcher dispatcher=null;
		
		Object searchDepartment = null;
		if(searchDepartment==null) { //if dept id does  exist
			
			//goBack
			dispatcher = request.getRequestDispatcher("searchbutton.html");
			out.println("<h1>Department not Found,try  again....");
			dispatcher.include(request,response);
			
		}else {
			
			//go ahead
			dispatcher = request.getRequestDispatcher("deptView");
			
			//Attaching the  loaded Dept data to the existing request
			request.setAttribute("loadedDept",searchedDept);
			dispatcher.forward(request, response);
			
		}
			
		//response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
