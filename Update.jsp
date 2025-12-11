<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    String cid = request.getParameter("cid");
%>

<!DOCTYPE html>
<html>
<head>
<title>Update Candidate</title>
</head>
<body>

<h2 align="center">Update Candidate</h2>

<form action="candidateupdate" method="post" align="center">

    <!-- Hidden Field (VERY IMPORTANT) -->
    <input type="hidden" name="cid" value="<%= cid %>">

    <label>Name:</label>
    <input type="text" name="name" required><br><br>

    <label>Party:</label>
    <input type="text" name="party" required><br><br>

    <input type="submit" value="Update">

</form>

</body>
</html>
