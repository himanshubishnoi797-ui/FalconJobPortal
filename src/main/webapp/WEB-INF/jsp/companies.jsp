<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Companies - Falcon Job Portal</title>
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
            <h2>Our Partners</h2>
            <div class="row">
                <c:forEach var="c" items="${companies}">
                    <div class="col-md-12 display_job_div">
                        <div class="row">
                            <div class="col-md-2">
                                <img src="/images/pimages.png" height="50" alt="Partner"/>
                            </div>
                            <div class="col-md-10">
                                <b><c:out value="${c.name}"/></b>
                                <span style="font-size: 12px; color: #9f9d9d;"> (<c:out value="${c.email}"/>)</span><br><br>
                                <span class="fa fa-phone"></span> &nbsp;
                                <span style="color: #9f9d9d"> Phone No : </span>
                                <c:out value="${c.phoneNo}"/><br>
                                <br><a href="/companies/jobs?c_email=<c:out value='${c.email}'/>">See All Jobs of this company</a>
                            </div>
                        </div>
                    </div>
                </c:forEach>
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
