<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<div class="row menubardiv">
    <div class="col-md-5" id="mynavbar">
        <ul>
            <li><a href="/">Home</a></li>
            <li><a href="/jobs/search">Search Jobs</a></li>
            <li><a href="/companies">Companies</a></li>
        </ul>
    </div>
    <div class="col-md-7" id="mynavbar">
        <ul>
            <c:if test="${not empty sessionScope.session_email}">
                <li><a href="/applied-jobs">My Applied Jobs</a></li>
            </c:if>
            <li><a href="/about">About Us</a></li>
            <li><a href="/contact">Contact Us</a></li>
        </ul>
    </div>
</div>
