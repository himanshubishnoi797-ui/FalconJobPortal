<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>My Applied Jobs - Falcon Job Portal</title>
    <jsp:include page="fragments/head.jsp"/>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="fragments/header.jsp"/>
    <jsp:include page="fragments/menubar.jsp"/>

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
            <h2>My Applied Jobs</h2>
            <div class="row">
                <c:forEach var="app" items="${appliedJobs}">
                    <div class="col-md-12 display_job_div">
                        <b><c:out value="${app.job.jobProfile}"/></b>
                        <span style="font-size: 12px; color: #9f9d9d; float: right">
                            (<c:out value="${app.job.date1}"/> &amp; <c:out value="${app.job.time1}"/>)
                        </span><br>
                        <span class="fa fa-home"></span>
                        <span style="color: #9f9d9d"> Company : </span> <c:out value="${app.job.company}"/><br>
                        <span><span class="fa fa-book"></span> <span style="color: #9f9d9d"> Experience : </span> <c:out value="${app.job.experience}"/> yrs</span><br>
                        <span><span class="fa fa-file"></span> <span style="color: #9f9d9d"> Job Description : </span> <c:out value="${app.job.description}"/></span><br>
                        <br><a href="/jobs/${app.job.id}">See Full Details</a>
                    </div>
                </c:forEach>
                <c:if test="${empty appliedJobs}">
                    <div class="col-md-12 display_job_div"><p>You have not applied to any jobs yet.</p></div>
                </c:if>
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
