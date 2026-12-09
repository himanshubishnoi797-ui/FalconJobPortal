<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Search Jobs - Falcon Job Portal</title>
    <jsp:include page="fragments/head.jsp"/>
    <script>
        function jobSearch(tech) {
            var xhr = new XMLHttpRequest();
            xhr.open("POST", "/JobSearch?technology=" + encodeURIComponent(tech), true);
            xhr.onreadystatechange = function () {
                if (xhr.readyState === 4 && xhr.status === 200) {
                    document.getElementById('respgenerated').innerHTML = xhr.responseText;
                }
            };
            xhr.send();
        }
        function locationSearch(location) {
            var xhr = new XMLHttpRequest();
            xhr.open("POST", "/location-search?location=" + encodeURIComponent(location), true);
            xhr.onreadystatechange = function () {
                if (xhr.readyState === 4 && xhr.status === 200) {
                    document.getElementById('respgenerated').innerHTML = xhr.responseText;
                }
            };
            xhr.send();
        }
    </script>
</head>
<body>
<div class="container-fluid">
    <jsp:include page="fragments/header.jsp"/>
    <jsp:include page="fragments/menubar.jsp"/>

    <div class="row">
        <div class="col-md-2"></div>
        <div class="col-md-8 job_search_div">
            <h3>Find A Job at India's No.1 Job Site</h3>
            <form action="/jobs/simple-search" method="GET">
                <input type="text" name="technology1" placeholder="Technology..." class="textfield_design" onkeyup="jobSearch(this.value)"/>
                <input type="text" name="location1" placeholder="Location..." class="textfield_design" onkeyup="locationSearch(this.value)"/>
                <input type="submit" value="Search" class="btn btn-primary"/>
            </form>
        </div>
        <div class="col-md-2"></div>
    </div>

    <div class="row">
        <div class="col-md-3">
            <ul>
                <li><a href="/companies">Falcon Programmers</a></li>
                <li><a href="/companies">Infosys</a></li>
                <li><a href="/companies">Wipro</a></li>
                <li><a href="/companies">IBM</a></li>
                <li><a href="/companies">Google</a></li>
            </ul>
        </div>
        <div class="col-md-6" style="background-color: #f9f8f9; margin-top: 10px">
            <div class="row" id="respgenerated">
                <div class="col-md-12"><span>Type a technology or location above to search jobs...</span></div>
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
