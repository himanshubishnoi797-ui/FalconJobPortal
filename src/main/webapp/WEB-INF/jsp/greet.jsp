<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Greeting Page</title>
    <jsp:include page="fragments/head.jsp"/>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="fragments/header.jsp"/>
    <jsp:include page="fragments/menubar.jsp"/>
    <div class="p-4">
        <h1>Greeting Page</h1>
        <form action="/greet" method="post">
            Enter your name: <input type="text" name="name" class="textfield_design"/>
            <input type="submit" value="Submit" class="btn btn-primary"/>
        </form>
        <c:if test="${not empty greeting}">
            <p class="mt-3"><strong><c:out value="${greeting}"/></strong></p>
        </c:if>
    </div>
    <jsp:include page="fragments/footer.jsp"/>
</div>
</body>
</html>
