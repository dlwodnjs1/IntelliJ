package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dto.EmpDto;

public class EmpDao {
	
	private Connection getConnection() throws ClassNotFoundException, SQLException {  // DBMS 접속
		Class.forName("oracle.jdbc.driver.OracleDriver");
	    Connection conn = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1522:xe", "scott", "tiger");
		return conn;
	}
	
	public List<EmpDto> selectList() {  // tiny 테이블의 모든 자료를 가져옴
		List<EmpDto> list = new ArrayList<EmpDto>();
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		try {
		    conn = getConnection();
		    stmt = conn.createStatement();
		    rs = stmt.executeQuery("SELECT * FROM emp;");
		    while (rs.next()) {
		        int num = rs.getInt("");
		        String content = rs.getString("");
		        list.add(new EmpDto());
		    }
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
		    try {
		        if (rs != null) rs.close();
		        if (stmt != null) stmt.close();
		        if (conn != null) conn.close();
		    } catch (SQLException e) {
		    	System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
		    }
		}
		return list;
	}
	
	public void insertOne(EmpDto dto) {
		Connection conn = null;
		Statement stmt = null;

		try {
		    conn = getConnection();
		    stmt = conn.createStatement();
		    stmt.executeUpdate(String.format("", dto.()));
		  
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
		    try {
		        if (stmt != null) stmt.close();
		        if (conn != null) conn.close();
		    } catch (SQLException e) {
		    	System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
		    }
		}
	}

	public void deleteOne(EmpDto dto) {
		Connection conn = null;
		Statement stmt = null;

		try {
			conn = getConnection();
			stmt = conn.createStatement();
			stmt.executeUpdate(String.format("", ));
	  
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
			try {
				if (stmt != null) stmt.close();
				if (conn != null) conn.close();
			} catch (SQLException e) {
				System.out.println("" + e.getMessage());
			}
		}
	}

	public EmpDto selectOne(EmpDto dto) {  
		EmpDto dto = null;
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		try {
	    	conn = getConnection();
	    	stmt = conn.createStatement();
	    	rs = stmt.executeQuery("" + );
	    	while (rs.next()) {
	        	int num1 = rs.getInt("num");
	        	String content = rs.getString("content");
	        	dto = new EmpDto(, );
	    	}
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
	    	try {
	        	if (rs != null) rs.close();
	        	if (stmt != null) stmt.close();
	        	if (conn != null) conn.close();
	    	} catch (SQLException e) {
	    		System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
	    	}
		}
		return dto;
	}
	
	public void updateOne(EmpDto dto) {
		Connection conn = null;
		Statement stmt = null;

		try {
		    conn = getConnection();
		    stmt = conn.createStatement();
		    stmt.executeUpdate(String.format("", dto.(), dto.()));
		  
		} catch (SQLException e) {
			System.out.println("데이터베이스 오류: " + e.getMessage());
		} catch (ClassNotFoundException e) {
			System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
		} finally {
		    try {
		        if (stmt != null) stmt.close();
		        if (conn != null) conn.close();
		    } catch (SQLException e) {
		    	System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage());
		    }
		}
		
	}
}