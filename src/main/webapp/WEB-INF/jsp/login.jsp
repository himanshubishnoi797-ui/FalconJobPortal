<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Falcon Job Portal</title>
    <jsp:include page="fragments/head.jsp"/>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="fragments/header.jsp"/>
    <jsp:include page="fragments/menubar.jsp"/>

    <c:if test="${loginError}">
        <div class="alert alert-danger alert-dismissible fade show" style="text-align: center" role="alert">
            <strong>Login Error :: </strong> Invalid email id &amp; Password.
            <button type="button" class="close" data-dismiss="alert" aria-label="Close">
                <span aria-hidden="true">&times;</span>
            </button>
        </div>
    </c:if>

    <c:if test="${registeredSuccess}">
        <div class="alert alert-success alert-dismissible fade show" style="text-align: center" role="alert">
            <strong>Success :: </strong> Registration completed. Please login.
            <button type="button" class="close" data-dismiss="alert" aria-label="Close">
                <span aria-hidden="true">&times;</span>
            </button>
        </div>
    </c:if>

    <div class="row">
        <div class="col-md-3"></div>
        <div class="col-md-6">
            <div class="reg_div_design">
                <form method="POST" action="/login">
                    <br><h2>Login Here</h2><br>
                    <input type="text" placeholder="Enter Email" name="email1" class="reglog_tf_design" required/><br><br>
                    <input type="password" placeholder="Enter Password" name="pass1" class="reglog_tf_design" required/><br><br>
                    <input type="checkbox" name="rememberme1" value="remember-me"/> Remember Me<br><br>
                    <input type="submit" value="Login" class="btn btn-primary"/><br><br><br>
                </form>
            </div>
        </div>
        <div class="col-md-3"></div>
    </div>

    <jsp:include page="fragments/footer.jsp"/>
</div>
</body>
</html>
