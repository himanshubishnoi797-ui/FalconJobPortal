<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Upload Profile Pic</title>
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
                <div class="col-md-3">
                    <img src="/images/<c:out value='${empty profilePic ? "defaultprofile.png" : profilePic}'/>"
                         height="150" style="border-radius: 75px" alt="Profile"/>
                </div>
                <div class="col-md-9">
                    <h2>Edit Profile Pic</h2><br>
                    <c:if test="${not empty errorMessage}">
                        <div class="alert alert-danger"><c:out value="${errorMessage}"/></div>
                    </c:if>
                    <form action="/profile/picture/upload" method="POST" enctype="multipart/form-data">
                        <b><c:out value="${sessionScope.session_name}"/></b>
                        (<c:out value="${sessionScope.session_email}"/>)<br><br>
                        <input type="file" name="files" accept="image/*" required/><br><br>
                        <input type="submit" value="Update Profile Pic" class="btn btn-danger"/>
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
