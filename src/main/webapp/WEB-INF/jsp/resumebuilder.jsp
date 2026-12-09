<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Resume Builder Details</title>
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
                         height="100" style="border-radius: 50px" alt="Profile"/>
                </div>
                <div class="col-md-10">
                    <h2>Resume Builder Details</h2><br>
                    <c:if test="${not empty errorMessage}">
                        <div class="alert alert-danger"><c:out value="${errorMessage}"/></div>
                    </c:if>
                    <form:form action="/resume/builder" method="POST" modelAttribute="resumeForm">
                        <input type="text" value="<c:out value='${sessionScope.session_name}'/>" class="textfield_design" readonly/>
                        &nbsp;<a href="/profile/about/edit" style="font-size: 12px;"><span class="fa fa-pencil"></span></a><br><br>
                        <input type="text" value="<c:out value='${sessionScope.session_email}'/>" class="textfield_design" readonly/><br><br>
                        <form:textarea path="address" placeholder="Address" cssClass="textarea_design"/><br><br>
                        <form:textarea path="career" placeholder="Career Objective" cssClass="textarea_design"/><br><br>

                        <strong>Education Details :</strong><br>
                        <table class="table table-bordered table-hover">
                            <tr>
                                <th>School/College</th>
                                <th>Year</th>
                                <th>Degree</th>
                                <th>Marks</th>
                                <th></th>
                            </tr>
                            <c:forEach var="edu" items="${educations}">
                                <tr>
                                    <td><c:out value="${edu.school}"/></td>
                                    <td><c:out value="${edu.year}"/></td>
                                    <td><c:out value="${edu.degree}"/></td>
                                    <td><c:out value="${edu.grade}"/></td>
                                    <td><a href="/profile/education/edit?id=${edu.id}" style="font-size: 12px;"><span class="fa fa-pencil"></span></a></td>
                                </tr>
                            </c:forEach>
                        </table><br>

                        <strong>Experience Details :</strong><br>
                        <table class="table table-bordered table-hover">
                            <tr>
                                <th>Company</th>
                                <th>Location</th>
                                <th>Year</th>
                                <th>Job Title</th>
                                <th></th>
                            </tr>
                            <c:forEach var="exp" items="${experiences}">
                                <tr>
                                    <td><c:out value="${exp.company}"/></td>
                                    <td><c:out value="${exp.location}"/></td>
                                    <td><c:out value="${exp.year}"/></td>
                                    <td><c:out value="${exp.jobTitle}"/></td>
                                    <td><a href="/profile/experience/edit?id=${exp.id}" style="font-size: 12px;"><span class="fa fa-pencil"></span></a></td>
                                </tr>
                            </c:forEach>
                        </table><br>

                        <form:textarea path="hobbies" placeholder="Hobbies" cssClass="textarea_design"/><br><br>
                        <strong>Personal Information :</strong><br>
                        <form:input type="date" path="dob" placeholder="Date Of Birth" cssClass="textfield_design"/><br><br>
                        <form:input path="gender" placeholder="Gender / Marital Status" cssClass="textfield_design"/><br><br>
                        <form:input path="language" placeholder="Language Proficiency" cssClass="textfield_design"/><br><br>
                        <input type="submit" value="Build My Resume" class="btn btn-success"/>
                    </form:form>
                </div>
            </div>
        </div>
        <div class="col-md-2"></div>
    </div>

    <jsp:include page="fragments/footer.jsp"/>
</div>
</body>
</html>
