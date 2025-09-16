package control;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.EmpDao;
import dto.EmpDto;
import dao.DeptDao;
import dto.DeptDto;

/**
 * Servlet implementation class Controller
 */
@WebServlet("/")
public class Controller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Controller() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String view = null;
		String uri = request.getRequestURI();
		String conPath = request.getContextPath();
		String com = uri.substring(conPath.length());
		
		if (com.equals("/list") || com.equals("/")) {
			EmpDao dao = new EmpDao();
			List<EmpDto> list = dao.selectList();
			request.setAttribute("list", list);
			view = "list.jsp";
		} else if (com.equals("/insertForm")) {
			view = "redirect:insertForm.jsp";
		} else if (com.equals("/insert")) {
			String empno = request.getParameter("empno");
			String ename = request.getParameter("ename");
			String job = request.getParameter("job");
			String hiredate = request.getParameter("hiredate");
			EmpDao dao = new EmpDao();
			dao.insertOne(new EmpDto(empno, ename, job, hiredate));
			view = "redirect:list";
		} else if (com.equals("/delete")) {
			EmpDao dao = new EmpDao();
			dao.deleteOne();
			view = "redirect:list";
		} else if (com.equals("/updateForm")) {
			String num = request.getParameter("num");
			EmpDao dao = new EmpDao();
			EmpDto dto = dao.selectOne(num);
			request.setAttribute("dto", dto);
			view = "updateForm.jsp";
		} else if (com.equals("/update")) {
			
			String content = request.getParameter("content");
			
			
			view = "redirect:list";
		}
		
		if (view.startsWith("redirect:")) {
			response.sendRedirect(view.substring(9));
		} else {
			request.getRequestDispatcher(view).forward(request, response);
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
