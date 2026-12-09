<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Contact Us - Falcon Job Portal</title>
    <jsp:include page="fragments/head.jsp"/>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="fragments/header.jsp"/>
    <jsp:include page="fragments/menubar.jsp"/>

    <c:if test="${contactSent}">
        <div class="alert alert-success alert-dismissible fade show" style="text-align: center" role="alert">
            <strong>Success :: </strong> Your message has been sent. We will get back to you soon.
            <button type="button" class="close" data-dismiss="alert" aria-label="Close">
                <span aria-hidden="true">&times;</span>
            </button>
        </div>
    </c:if>

    <div class="row">
        <div class="col-md-3">
            <ul>
                <li><a href="/companies">Falcon</a></li>
                <li><a href="/companies">Infosys</a></li>
                <li><a href="/companies">Wipro</a></li>
                <li><a href="/companies">IBM</a></li>
                <li><a href="/companies">Google</a></li>
            </ul>
        </div>
        <div class="col-md-6" style="background-color: #f9f8f9; margin-top: 10px">
            <div class="reg_div_design">
                <form:form method="POST" action="/contact" modelAttribute="contactForm">
                    <br><h2>Contact Us</h2><br>
                    <form:input path="name" placeholder="Enter Name" cssClass="reglog_tf_design"
                                readonly="${not empty sessionScope.session_email}"/><br>
                    <form:errors path="name" cssStyle="color: red"/><br><br>

                    <form:input path="email" placeholder="Enter Email" cssClass="reglog_tf_design"
                                readonly="${not empty sessionScope.session_email}"/><br>
                    <form:errors path="email" cssStyle="color: red"/><br><br>

                    <form:input path="subject" placeholder="Enter Subject" cssClass="reglog_tf_design"/><br>
                    <form:errors path="subject" cssStyle="color: red"/><br><br>

                    <form:textarea path="message" placeholder="Enter Message"
                                   cssStyle="padding: 5px 10px; width: 350px; height: 100px; border-radius: 5px; border: 1px solid gray;"/><br>
                    <form:errors path="message" cssStyle="color: red"/><br><br>

                    <input type="submit" value="Send" class="btn btn-primary"/><br><br><br>
                </form:form>
            </div>
        </div>
        <div class="col-md-3">
            <ul>
                <li><a href="/companies">Falcon</a></li>
                <li><a href="/companies">Infosys</a></li>
                <li><a href="/companies">Wipro</a></li>
                <li><a href="/companies">IBM</a></li>
                <li><a href="/companies">Google</a></li>
            </ul>
        </div>
    </div>

    <jsp:include page="fragments/footer.jsp"/>
</div>
</body>
</html>
