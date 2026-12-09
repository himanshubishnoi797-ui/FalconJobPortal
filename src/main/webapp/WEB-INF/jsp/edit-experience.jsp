<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Experience</title>
    <jsp:include page="fragments/head.jsp"/>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="fragments/header.jsp"/>
    <jsp:include page="fragments/menubar.jsp"/>

    <div class="row">
        <div class="col-md-2"></div>
        <div class="col-md-8">
            <div class="row" style="border: 1px solid gray; box-shadow: 0px 0px 2px gray; border-radius: 3px">
                <div class="col-md-2">
                    <img src="/images/<c:out value='${empty sessionScope.session_pic ? "defaultprofile.png" : sessionScope.session_pic}'/>"
                         height="100" alt="Profile"/>
                </div>
                <div class="col-md-10">
                    <h2>Edit Experience Details</h2><br>
                    <b><c:out value="${sessionScope.session_name}"/></b>
                    (<c:out value="${sessionScope.session_email}"/>)<br><br>

                    <form:form action="/profile/experience/edit" method="POST" modelAttribute="experienceForm">
                        <form:hidden path="id"/>
                        Company :<br>
                        <form:input path="company" cssClass="textfield_design"/><br>
                        <form:errors path="company" cssStyle="color:red"/><br>
                        Location :<br>
                        <form:input path="location" cssClass="textfield_design"/><br><br>
                        Year :<br>
                        <form:input path="year" cssClass="textfield_design"/><br><br>
                        Job Title :<br>
                        <form:input path="jobTitle" cssClass="textfield_design"/><br>
                        <form:errors path="jobTitle" cssStyle="color:red"/><br>
                        Description :<br>
                        <form:textarea path="description"
                                       cssStyle="padding: 5px 10px; width: 300px; height: 100px; border-radius: 5px; border: 1px solid gray;"/><br><br>
                        <input type="submit" value="Update Experience" class="btn btn-danger"/>
                    </form:form>
                    <form action="/profile/experience/delete" method="POST" class="mt-2">
                        <input type="hidden" name="id" value="${experienceForm.id}"/>
                        <input type="submit" value="Delete Experience" class="btn btn-outline-danger"/>
                    </form>
                </div>
            </div>
        </div>
        <div class="col-md-2"></div>
    </div>

    <jsp:include page="fragments/footer.jsp"/>
</div>
</body>
</html>
