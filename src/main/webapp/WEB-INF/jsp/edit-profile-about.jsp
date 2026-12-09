<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Profile</title>
    <jsp:include page="fragments/head.jsp"/>
    <script>
        function changeCity() {
            document.getElementById('input_city').value = document.getElementById('change_city').value;
        }
        function changeGender() {
            document.getElementById('input_gen').value = document.getElementById('change_gen').value;
        }
    </script>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="fragments/header.jsp"/>
    <jsp:include page="fragments/menubar.jsp"/>

    <c:if test="${errorBanner}">
        <div class="alert alert-danger text-center">Please fill all required fields.</div>
    </c:if>

    <div class="row">
        <div class="col-md-2"></div>
        <div class="col-md-8">
            <div class="row" style="border: 1px solid gray; box-shadow: 0px 0px 2px gray; border-radius: 3px">
                <div class="col-md-2">
                    <img src="/images/pimages.png" height="100" alt="Profile"/>
                </div>
                <div class="col-md-10">
                    <form:form action="/profile/about/edit" method="POST" modelAttribute="aboutForm">
                        <b><c:out value="${sessionScope.session_email}"/></b><br><br>
                        <form:input path="name" cssClass="textfield_design"/><br>
                        <form:errors path="name" cssStyle="color:red"/><br>

                        <form:input id="input_gen" path="gender" cssClass="textfield_design" readonly="true"/>
                        <select id="change_gen" onchange="changeGender()">
                            <option disabled selected>Select Gender</option>
                            <option value="Male">Male</option>
                            <option value="Female">Female</option>
                        </select><br><br>

                        <form:input id="input_city" path="city" cssClass="textfield_design" readonly="true"/>
                        <select id="change_city" onchange="changeCity()">
                            <option value="Jaipur">Jaipur</option>
                            <option value="Delhi">Delhi</option>
                            <option value="Udaipur">Udaipur</option>
                            <option value="Ajmer">Ajmer</option>
                        </select><br><br>

                        <form:input path="title" cssClass="textfield_design" placeholder="Profile Title"/><br><br>
                        <h4>Enter Skills</h4>
                        <form:textarea path="skills" placeholder="Enter Skills"
                                       cssStyle="padding: 5px 10px; width: 300px; height: 100px; border-radius: 5px; border: 1px solid gray;"/><br><br>

                        <input type="submit" value="Update" class="btn btn-danger"/>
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
