<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<div>
		<h1 id="title">AJAX를 활용</h1>
	</div>
	<button type="button" onclick="loadXMLDocs()">
	버튼
	</button>
	
<script>
function loadXMKDocs() {
	const xmlHttp = new XMLHttpRequest();
	const url = 'aaa.txt';
	xmlHttp.open("GET", url, true);
	xmlHttp.send();
	
		xmlHttp.onreadystatechange = function() {
			if (xmlHttp.readyState==4) {
				if(xmlHttp.status==200) {
					const response = JSON.parse(xmlHttp.responseText);
					let tb = "";
					for	()
				}
			}
		};
	
}
</script>
</body>
</html>