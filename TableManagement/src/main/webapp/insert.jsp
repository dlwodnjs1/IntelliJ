<%@page import="dto.EmpDto"%>
<%@page import="dao.EmpDao"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%
String content = request.getParameter("content");
EmpDao dao = new EmpDao();
dao.insertOne(new EmpDto(0, content));
response.sendRedirect("list.jsp");
%>
