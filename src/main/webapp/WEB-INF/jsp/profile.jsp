<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Welcome : <c:out value="${sessionScope.session_name}"/></title>
    <jsp:include page="fragments/head.jsp"/>
    <link href="https://fonts.googleapis.com/icon?family=Material+Icons" rel="stylesheet">
</head>
<body>
<div class="container-fluid">
    <jsp:include page="fragments/header.jsp"/>
    <jsp:include page="fragments/menubar.jsp"/>

    <c:if test="${pdfError}">
        <div class="alert alert-danger alert-dismissible fade show" style="text-align: center" role="alert">
            <strong>Error :: </strong> Resume PDF has not been generated yet. Click Resume Builder to generate it!
            <button type="button" class="close" data-dismiss="alert" aria-label="Close">
                <span aria-hidden="true">&times;</span>
            </button>
        </div>
    </c:if>

    <div class="row">
        <div class="col-md-2"></div>
        <div class="col-md-8">
            <div class="row" style="border: 1px solid gray; box-shadow: 0px 0px 2px gray; border-radius: 3px">
                <div class="col-md-2" style="background-color:#89ccc2">
                    <a href="/profile/picture/edit" style="font-size: 15px; float: right">
                        <span class="fa fa-pencil"></span>
                    </a><br><br>
                    <img src="/images/<c:out value='${empty profilePic ? "defaultprofile.png" : profilePic}'/>"
                         height="100" style="border-radius:15px" alt="Profile"/>
                </div>
                <div class="col-md-10" style="background-color:#89ccc2">
                    <h3 style="color: blue; text-transform: uppercase;">
                        <c:out value="${sessionScope.session_name}"/>
                        <a href="/profile/about/edit" style="font-size: 14px; float: right"><i class="fa fa-pencil"></i></a>
                    </h3>
                    <b><c:out value="${sessionScope.session_title}"/></b><br><br>
                    <span style="color: #f2faf9">Skills : </span> <c:out value="${sessionScope.session_skills}"/><br><br>
                    <span style="color: #f2faf9">Gender : </span> <c:out value="${sessionScope.session_gender}"/><br>
                    <span style="color: #f2faf9">City : </span> <c:out value="${sessionScope.session_city}"/><br>
                    <span style="color: #f2faf9">Fields : </span>
                    <c:out value="${empty sessionScope.session_field ? '--- Not Available ---' : sessionScope.session_field}"/><br>
                </div>
            </div>
            <br><br>

            <div class="row" style="border: 1px solid gray; box-shadow: 0px 0px 2px gray; border-radius: 3px">
                <div class="col-md-12">
                    <h4>
                        Education Details
                        <a href="/profile/education/add" style="font-size: 14px; float: right"><i class="fa fa-plus"></i></a>
                    </h4>
                    <c:forEach var="edu" items="${educations}">
                        <div class="row mb-3" style="background-color: #eeecec">
                            <div class="col-md-2"><img src="/images/school.png" height="70" alt="School"/></div>
                            <div class="col-md-10">
                                <a href="/profile/education/edit?id=${edu.id}" style="font-size: 14px; float: right">
                                    <span class="fa fa-pencil"></span>
                                </a>
                                <b><span class="fa fa-home">&nbsp;</span> <c:out value="${edu.school}"/></b><br>
                                <span class="fa fa-book"></span> &nbsp; <c:out value="${edu.degree}"/>
                                <span style="color: #858585">(<c:out value="${edu.year}"/>)</span><br>
                                <span class="fa fa-file"></span> &nbsp; <c:out value="${edu.grade}"/>%<br>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </div>
            <br><br>

            <div class="row" style="border: 1px solid gray; box-shadow: 0px 0px 2px gray; border-radius: 3px">
                <div class="col-md-12">
                    <h4>
                        Experience Details
                        <a href="/profile/experience/add" style="font-size: 14px; float: right"><span class="fa fa-plus"></span></a>
                    </h4>
                    <c:forEach var="exp" items="${experiences}">
                        <div class="row mb-3" style="background-color: #eeecec">
                            <div class="col-md-2"><img src="/images/school.png" height="70" alt="Company"/></div>
                            <div class="col-md-10">
                                <a href="/profile/experience/edit?id=${exp.id}" style="font-size: 14px; float: right">
                                    <span class="fa fa-pencil"></span>
                                </a>
                                <b><i class="material-icons" style="font-size:20px; vertical-align:middle;">business_center</i>
                                    <c:out value="${exp.company}"/></b><br>
                                <i class="material-icons" style="font-size:20px; vertical-align:middle;">place</i>
                                <c:out value="${exp.location}"/>
                                <span style="color: #858585">(<c:out value="${exp.year}"/>)</span><br>
                                <span class="fa fa-book"></span> &nbsp; <c:out value="${exp.jobTitle}"/><br>
                            </div>
                        </div>
                    </c:forEach>
                </div>
            </div>
            <br><br>

            <div class="row" style="border: 1px solid gray; box-shadow: 0px 0px 2px gray; border-radius: 3px">
                <div class="col-md-12">
                    <h4>Resume Details</h4>
                    <div class="row" style="background-color: #ececec">
                        <div class="col-md-12">
                            <a href="/resume/upload"><span class="fa fa-pencil"></span> Upload Resume</a>
                            <c:if test="${not empty resumeFilename}">
                                &nbsp;&nbsp;&nbsp;&nbsp;
                                <a href="/resume/download" class="btn btn-success">Download Resume</a>
                                <span class="ml-2"><c:out value="${resumeFilename}"/></span>
                            </c:if>
                        </div>
                    </div>
                    <div class="row">
                        <div class="col-md-12">
                            <a href="/resume/builder"><span class="fa fa-plus"></span> Resume Builder</a>
                            &nbsp;&nbsp;&nbsp;&nbsp;
                            <a href="/resume/pdf" class="btn btn-success">Download Resume Pdf</a>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <div class="col-md-2"></div>
    </div>

    <jsp:include page="fragments/footer.jsp"/>
</div>
</body>
</html>
