<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>About Us - Falcon Job Portal</title>
    <jsp:include page="fragments/head.jsp"/>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="fragments/header.jsp"/>
    <jsp:include page="fragments/menubar.jsp"/>

    <div class="row">
        <div class="col-md-2"></div>
        <div class="col-md-8 job_search_div">
            <h3>About Job Portal</h3>
        </div>
        <div class="col-md-2"></div>
    </div>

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
            <p>Falcon Job Portal connects job seekers with leading technology and enterprise employers.</p><br>
            <h2>Our Mission</h2>
            <ul>
                <li>Empower candidates with rich profiles and resume building tools.</li>
                <li>Simplify job discovery across technologies and locations.</li>
                <li>Connect hiring companies with qualified talent.</li>
            </ul><br>
            <h2>Our Core Values</h2>
            <p>Transparency, reliability, and equal opportunity for every applicant.</p><br>
            <h2>Our Team</h2>
            <p>Built with Spring Boot, Hibernate ORM, and Jakarta EE.</p>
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
