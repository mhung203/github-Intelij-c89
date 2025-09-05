<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="mhung.week1.Survey" %>
<html>
<head>
    <title>Thank You</title>
    <link rel="stylesheet" href="main.css" type="text/css"/>
</head>
<body>
<div class="container">
    <h1>Thank you for your submission!</h1>
    <%
        Survey survey = (Survey) request.getAttribute("survey");
        if(survey != null) {
    %>
    <p>First Name: <%= survey.getFirstName() %></p>
    <p>Last Name: <%= survey.getLastName() %></p>
    <p>Email: <%= survey.getEmail() %></p>
    <p>Date of Birth: <%= survey.getDob() %></p>
    <p>Heard about us: <%= survey.getHear() %></p>
    <p>Announcements 1: <%= survey.getAnnounce1() %></p>
    <p>Announcements 2: <%= survey.getAnnounce2() %></p>
    <p>Contact method: <%= survey.getContact() %></p>
    <a href="index.html" class="btn btn-secondary">Back to survey</a>
    <%
        }
    %>
</div>
</body>
</html>