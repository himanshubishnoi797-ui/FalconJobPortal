<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register - Falcon Job Portal</title>
    <jsp:include page="fragments/head.jsp"/>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="fragments/header.jsp"/>
    <jsp:include page="fragments/menubar.jsp"/>

    <div class="row">
        <div class="col-md-3"></div>
        <div class="col-md-6">
            <div class="reg_div_design">
                <form:form method="POST" action="/register" modelAttribute="registerForm">
                    <br><h2>Register Here</h2><br>

                    <c:if test="${not empty registerError}">
                        <div class="alert alert-danger mx-4"><c:out value="${registerError}"/></div>
                    </c:if>

                    <form:input path="name" placeholder="Enter Name" cssClass="reglog_tf_design"/><br>
                    <form:errors path="name" cssStyle="color: red"/><br><br>

                    <form:input path="email" placeholder="Enter Email" cssClass="reglog_tf_design"/><br>
                    <form:errors path="email" cssStyle="color: red"/><br><br>

                    <form:password path="password" placeholder="Enter Password" cssClass="reglog_tf_design"/><br>
                    <form:errors path="password" cssStyle="color: red"/><br><br>

                    <b>Select Gender :</b>
                    <form:radiobutton path="gender" value="Male"/> Male
                    <form:radiobutton path="gender" value="Female"/> Female<br>
                    <form:errors path="gender" cssStyle="color: red"/><br><br>

                    <b>Select Fields :</b>
                    <form:checkbox path="fields" value="Information Technology"/> Information Technology<br>
                    <form:checkbox path="fields" value="Marketing"/> Marketing
                    <form:checkbox path="fields" value="Finance"/> Finance<br><br>

                    <form:select path="city" cssClass="reglog_tf_design">
                        <form:option value="" label="Select City"/>
                        <form:option value="Jaipur" label="Jaipur"/>
                        <form:option value="Delhi" label="Delhi"/>
                        <form:option value="Kota" label="Kota"/>
                        <form:option value="Udaipur" label="Udaipur"/>
                    </form:select><br>
                    <form:errors path="city" cssStyle="color: red"/><br><br>

                    <input type="submit" value="Register" class="btn btn-primary"/><br><br>
                </form:form>
            </div>
        </div>
        <div class="col-md-3"></div>
    </div>

    <jsp:include page="fragments/footer.jsp"/>
</div>
</body>
</html>
