<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Falcon Job Portal</title>
    <jsp:include page="fragments/head.jsp"/>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="fragments/header.jsp"/>
    <jsp:include page="fragments/menubar.jsp"/>

    <div class="row" style="border: 2px solid black;">
        <img src="/images/jobbanner.jpg" style="width: 100%; max-height: 360px; object-fit: cover;" alt="Job Banner"/>
    </div>

    <div class="row">
        <div class="col-md-2"></div>
        <div class="col-md-8 job_search_div">
            <h3>Find A Job at India's No.1 Job Site</h3>
            <form action="/jobs/simple-search" method="GET">
                <input type="text" name="technology1" placeholder="Technology..." class="textfield_design"/>
                <input type="text" name="location1" placeholder="Location..." class="textfield_design"/>
                <input type="submit" value="Search" class="btn btn-primary"/>
            </form>
        </div>
        <div class="col-md-2"></div>
    </div>

    <div class="row">
        <div class="col-md-3">
            <ul>
                <li><a href="/greet">Falcon Programmers</a></li>
                <li><a href="/companies">Infosys</a></li>
                <li><a href="/companies">Wipro</a></li>
                <li><a href="/companies">IBM</a></li>
                <li><a href="/companies">Google</a></li>
            </ul>
        </div>
        <div class="col-md-6" style="background-color: #f9f8f9; margin-top: 10px">
            <div class="row">
                <c:forEach var="job" items="${jobs}">
                    <div class="col-md-12 display_job_div">
                        <b><c:out value="${job.jobProfile}"/></b>
                        <span style="font-size: 12px; color: #9f9d9d; float: right">
                            (<c:out value="${job.date1}"/> &amp; <c:out value="${job.time1}"/>)
                        </span><br>
                        <span class="fa fa-home"></span>
                        <span style="color: #9f9d9d"> Company : </span>
                        <c:out value="${job.company}"/><br>
                        <span>
                            <span class="fa fa-book"></span>
                            <span style="color: #9f9d9d"> Experience : </span>
                            <c:out value="${job.experience}"/> yrs
                        </span><br>
                        <span>
                            <span class="fa fa-file"></span>
                            <span style="color: #9f9d9d"> Job Description : </span>
                            <c:out value="${job.description}"/>
                        </span><br>
                        <br><a href="/jobs/${job.id}">See Full Details</a>
                    </div>
                </c:forEach>
                <c:if test="${empty jobs}">
                    <div class="col-md-12 display_job_div">
                        <p>No jobs available at the moment.</p>
                    </div>
                </c:if>
            </div>
        </div>
        <div class="col-md-3">
            <ul>
                <li><a href="/companies">Falcon Programmers</a></li>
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
