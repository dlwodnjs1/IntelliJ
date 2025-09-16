package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import dto.DeptDto;

public class DeptDao {

  private Connection getConnection() throws ClassNotFoundException, SQLException {
    Class.forName("oracle.jdbc.driver.OracleDriver");
    return DriverManager.getConnection(
        "jdbc:oracle:thin:@localhost:1522:xe", "scott", "tiger");
  }

  // 목록
  public List<DeptDto> selectList() {
    List<DeptDto> list = new ArrayList<>();
    Connection conn = null;
    Statement stmt = null;
    ResultSet rs = null;
    try {
      conn = getConnection();
      stmt = conn.createStatement();
      rs = stmt.executeQuery("SELECT deptno, dname, loc FROM dept ORDER BY deptno");
      while (rs.next()) {
        String deptno = rs.getString("deptno");
        String dname  = rs.getString("dname");
        String loc    = rs.getString("loc");
        list.add(new DeptDto(deptno, dname, loc));
      }
    } catch (SQLException e) {
      System.out.println("데이터베이스 오류: " + e.getMessage());
    } catch (ClassNotFoundException e) {
      System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
    } finally {
      try { if (rs!=null) rs.close(); if (stmt!=null) stmt.close(); if (conn!=null) conn.close(); }
      catch (SQLException e) { System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage()); }
    }
    return list;
  }

  // 단건 조회
  public DeptDto selectOne(String deptno1) {
    DeptDto dto = null;
    Connection conn = null;
    Statement stmt = null;
    ResultSet rs = null;
    try {
      conn = getConnection();
      stmt = conn.createStatement();
      rs = stmt.executeQuery("SELECT deptno, dname, loc FROM dept WHERE deptno = " + deptno1);
      if (rs.next()) {
        String deptno = rs.getString("deptno");
        String dname = rs.getString("dname");
        String loc = rs.getString("loc");
        dto = new DeptDto(deptno, dname, loc);
      }
    } catch (SQLException e) {
      System.out.println("데이터베이스 오류: " + e.getMessage());
    } catch (ClassNotFoundException e) {
      System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
    } finally {
      try { if (rs!=null) rs.close(); if (stmt!=null) stmt.close(); if (conn!=null) conn.close(); }
      catch (SQLException e) { System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage()); }
    }
    return dto;
  }

  // 등록
  public void insertOne(DeptDto dto) {
    Connection conn = null;
    Statement stmt = null;
    try {
      conn = getConnection();
      stmt = conn.createStatement();
      String sql = String.format("insert into dept (deptno, dname, loc) values (%s, '%s', '%s')",
          dto.getDeptno(),
          dto.getDname().replace("'", "''"),
          dto.getLoc().replace("'", "''"));
      stmt.executeUpdate(sql);
    } catch (SQLException e) {
      System.out.println("데이터베이스 오류: " + e.getMessage());
    } catch (ClassNotFoundException e) {
      System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
    } finally {
      try { if (stmt!=null) stmt.close(); if (conn!=null) conn.close(); }
      catch (SQLException e) { System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage()); }
    }
  }

  // 수정
  public void updateOne(DeptDto dto) {
    Connection conn = null;
    Statement stmt = null;
    try {
      conn = getConnection();
      stmt = conn.createStatement();
      String sql = String.format("update dept SET dname='%s', loc='%s' WHERE deptno=%s",
          dto.getDname().replace("'", "''"),
          dto.getLoc().replace("'", "''"),
          dto.getDeptno());
      stmt.executeUpdate(sql);
    } catch (SQLException e) {
      System.out.println("데이터베이스 오류: " + e.getMessage());
    } catch (ClassNotFoundException e) {
      System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
    } finally {
      try { if (stmt!=null) stmt.close(); if (conn!=null) conn.close(); }
      catch (SQLException e) { System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage()); }
    }
  }

  // 삭제
  public void deleteOne(String deptno1) {
    Connection conn = null;
    Statement stmt = null;
    try {
      conn = getConnection();
      stmt = conn.createStatement();
      stmt.executeUpdate("delete dept where deptno = " + deptno1);
    } catch (SQLException e) {
      System.out.println("데이터베이스 오류: " + e.getMessage());
    } catch (ClassNotFoundException e) {
      System.out.println("드라이버를 찾을 수 없습니다: " + e.getMessage());
    } finally {
      try { if (stmt!=null) stmt.close(); if (conn!=null) conn.close(); }
      catch (SQLException e) { System.out.println("리소스를 닫는 도중 오류 발생: " + e.getMessage()); }
    }
  }
}
