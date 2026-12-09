<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <title><c:out value="${job.jobProfile}"/> - Job Details</title>
    <jsp:include page="fragments/head.jsp"/>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="fragments/header.jsp"/>
    <jsp:include page="fragments/menubar.jsp"/>

    <c:if test="${appliedSuccess}">
        <div class="alert alert-success alert-dismissible fade show" style="text-align: center" role="alert">
            <strong>Success :: </strong> Job Applied Successfully...
            <button type="button" class="close" data-dismiss="alert" aria-label="Close">
                <span aria-hidden="true">&times;</span>
            </button>
        </div>
    </c:if>

    <div class="row">
        <div class="col-md-3">
            <ul>
                <li><a href="/jobs/${job.id}">Job #<c:out value="${job.id}"/></a></li>
                <li><a href="/companies">Infosys</a></li>
                <li><a href="/companies">Wipro</a></li>
                <li><a href="/companies">IBM</a></li>
                <li><a href="/companies">Google</a></li>
            </ul>
        </div>
        <div class="col-md-6" style="background-color: #f9f8f9; margin-top: 10px">
            <div class="row">
                <table class="table">
                    <tr>
                        <td></td>
                        <td></td>
                        <td>
                            <b><c:out value="${job.jobProfile}"/></b>
                            <span style="font-size: 12px; color: #9f9d9d; float: right">
                                (<c:out value="${job.date1}"/> &amp; <c:out value="${job.time1}"/>)
                            </span>
                        </td>
                    </tr>
                    <tr>
                        <td><span class="fa fa-home"></span></td>
                        <td><span style="color: #9f9d9d">Company : </span></td>
                        <td><c:out value="${job.company}"/></td>
                    </tr>
                    <tr>
                        <td><span class="fa fa-briefcase"></span></td>
                        <td><span style="color: #9f9d9d">Experience : </span></td>
                        <td><c:out value="${job.experience}"/> years</td>
                    </tr>
                    <tr>
                        <td><span class="fa fa-list-alt"></span></td>
                        <td><span style="color: #9f9d9d">Job Description : </span></td>
                        <td><c:out value="${job.description}"/></td>
                    </tr>
                    <tr>
                        <td><span class="fa fa-usd"></span></td>
                        <td><span style="color: #9f9d9d">Salary : </span></td>
                        <td><c:out value="${job.salary}"/></td>
                    </tr>
                    <tr>
                        <td><span class="fa fa-th"></span></td>
                        <td><span style="color: #9f9d9d">No. Of Openings : </span></td>
                        <td><c:out value="${job.noOpening}"/></td>
                    </tr>
                    <tr>
                        <td><span class="fa fa-map-marker"></span></td>
                        <td><span style="color: #9f9d9d">Job Location : </span></td>
                        <td><c:out value="${job.location}"/></td>
                    </tr>
                    <tr>
                        <td><span class="fa fa-send"></span></td>
                        <td><span style="color: #9f9d9d">Time / Venue : </span></td>
                        <td><c:out value="${job.timeVenue}"/></td>
                    </tr>
                    <tr><td colspan="3"><strong>Company Details</strong></td></tr>
                    <tr>
                        <td><span class="fa fa-file"></span></td>
                        <td><span style="color: #9f9d9d">Company Name : </span></td>
                        <td><c:out value="${job.company}"/></td>
                    </tr>
                    <tr>
                        <td><span class="fa fa-user"></span></td>
                        <td><span style="color: #9f9d9d">Person Name : </span></td>
                        <td><c:out value="${job.contactPersonName}"/> (<c:out value="${job.contactPersonProfile}"/>)</td>
                    </tr>
                    <tr>
                        <td><span class="fa fa-phone"></span></td>
                        <td><span style="color: #9f9d9d">Phone No. : </span></td>
                        <td><c:out value="${job.contactPersonPhone}"/></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td></td>
                        <td>
                            <c:choose>
                                <c:when test="${empty sessionScope.session_email}">
                                    <a href="/login" class="btn btn-primary">Login to Apply</a>
                                </c:when>
                                <c:when test="${alreadyApplied}">
                                    <span style="color: red; padding: 3px;">Already applied to this job</span><br><br>
                                    <form action="/jobs/withdraw" method="post">
                                        <input type="hidden" value="${job.id}" name="jobid"/>
                                        <input type="submit" value="Delete this Application" class="btn btn-danger"/>
                                    </form>
                                </c:when>
                                <c:otherwise>
                                    <form action="/jobs/apply" method="post">
                                        <input type="hidden" value="${job.id}" name="jobid"/>
                                        <input type="submit" value="Apply" class="btn btn-primary"/>
                                    </form>
                                </c:otherwise>
                            </c:choose>
                        </td>
                    </tr>
                </table>
            </div>
        </div>
        <div class="col-md-3">
            <ul>
                <li><a href="#"><c:out value="${job.timeVenue}"/></a></li>
                <li><a href="#"><c:out value="${job.companyEmail}"/></a></li>
                <li><a href="#"><c:out value="${job.contactPersonName}"/></a></li>
                <li><a href="#"><c:out value="${job.contactPersonProfile}"/></a></li>
                <li><a href="#"><c:out value="${job.contactPersonPhone}"/></a></li>
            </ul>
        </div>
    </div>

    <jsp:include page="fragments/footer.jsp"/>
</div>
</body>
</html>
