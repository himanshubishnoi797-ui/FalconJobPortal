<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:choose>
    <c:when test="${empty sessionScope.session_email}">
        <div class="row header_bg align-items-center">
            <div class="col-md-9">
                <a href="/" style="text-decoration: none;">
                    <img src="/images/falcon.png" height="50" alt="Falcon"/>
                    <span class="logo_text_design"> Job Portal </span>
                </a>
            </div>
            <div class="col-md-3">
                <a href="/login" class="hyperlinks_design">Login</a>
                <span style="color: yellow"> / </span>
                <a href="/register" class="hyperlinks_design">Register</a>
            </div>
        </div>
    </c:when>
    <c:otherwise>
        <div class="row header_bg align-items-center">
            <div class="col-md-4">
                <a href="/" style="text-decoration: none;">
                    <img src="/images/falcon.png" height="50" alt="Falcon"/>
                    <span class="logo_text_design"> Job Portal </span>
                </a>
            </div>
            <div class="col-md-6">
                <a href="/profile" style="color: white; font-size: 15px; text-decoration: none;">
                    <img src="/images/<c:out value='${empty sessionScope.session_pic ? "defaultprofile.png" : sessionScope.session_pic}'/>"
                         height="60" style="border-radius: 50%" alt="Profile"/>
                    &nbsp;&nbsp;<c:out value="${sessionScope.session_name}"/>
                </a>
            </div>
            <div class="col-md-2">
                <span style="color: yellow"> / </span>
                <a href="/logout" class="hyperlinks_design">Logout</a>
            </div>
        </div>
    </c:otherwise>
</c:choose>
