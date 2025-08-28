<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html>
<head>
    <meta charset="UTF-8">
    <title>JSP - Hello World</title>
</head>
<body>
<h1><%= "Hello World!" %></h1>
<br/>
<a href="${pageContext.request.contextPath}/hello-servlet">Hello Servlet</a>
<br/>
<a href="${pageContext.request.contextPath}/user">User JSON (Bài 3)</a>
<br/>
<a href="${pageContext.request.contextPath}/param">Servlet Params (Bài 4)</a>
<br/>
<a href="${pageContext.request.contextPath}/register">Registration Form (Bài 5)</a>

</body>
</html>
