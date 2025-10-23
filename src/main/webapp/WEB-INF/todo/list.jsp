<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%--
  Created by IntelliJ IDEA.
  User: hawon
  Date: 2025. 10. 23.
  Time: 12:15
  To change this template use File | Settings | File Templates.
--%>
<html>
<head>
    <title>Todo List Page</title>
</head>
<body>
<h1>List Page</h1>
<%-- EL(Expression Language)
${list}
<h3>${1+2+3}</h3>
<h3>${"AAA" += "BBB"}</h3>
<h3>${"AAA".equals("AAA")}</h3>
<h4>${list[0].tno}</h4>
<h4>${list[0].title}</h4>
<h4>${list[0].dueDate}</h4>
--%>
<ul>
    <c:forEach var="dto" items="${list}">
        <li>${dto}</li>
    </c:forEach>
</ul>

<c:if test="${list.size() % 2 == 0}">
    짝수
</c:if>
<c:if test="${list.size() % 2 != 0}">
    홀수
</c:if>
</body>
</html>
