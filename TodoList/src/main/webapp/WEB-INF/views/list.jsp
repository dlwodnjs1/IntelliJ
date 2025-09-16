<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<title>ToDo List</title>
	<style>
		.completed {
			text-decoration: line-through;
			color: gray;
		}
	</style>
</head>
<body>
<h2>할 일 목록</h2>
<a href="add">할 일 추가</a>
<ul>
	<c:forEach var="todoList" items="${todoList}">
		<li>
			<a href="toggle/${todoList.id}">
				<span class="${todoList.completed ? 'completed' : ''}">
					${todoList.title}
				</span>
				[${todoList.completed ? '완료됨' : '미완료' }]
			</a>
			<a href="delete/${todoList.id}">[삭제]</a>
		</li>
	</c:forEach>
</ul>
</body>
</html>