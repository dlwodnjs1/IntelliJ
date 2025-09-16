package com.du;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dto.TinyDTO;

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
		
		if(com.equals("/")) {
			
			Connection conn = null;
			Statement stmt = null;
			ResultSet rs = null;
			try {
			    Class.forName("com.mysql.cj.jdbc.Driver");
			    conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "username", "password");
			    stmt = conn.createStatement();
			    rs = stmt.executeQuery("SELECT * FROM mytable");
			    while (rs.next()) {
			        out.println(rs.getString("columnname"));
			    }
			} catch (SQLException e) {
			    out.println("데이터베이스 오류: " + e.getMessage());
			} catch (ClassNotFoundException e) {
			    out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
			} finally {
			    try {
			        if (rs != null) rs.close();
			        if (stmt != null) stmt.close();
			        if (conn != null) conn.close();
			    } catch (SQLException e) {
			        out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
			    }
			}
			
			
			
			
			
			
			view = "list.jsp";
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
