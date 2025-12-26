<%@ page import="java.util.*" %>
<html>
<body style="text-align:center;">
<h2>Registered Students</h2>
<table border="1" align="center">
<tr><th>Name</th><th>Email</th><th>Year</th></tr>
<%
List<String[]> students = (List<String[]>) request.getAttribute("students");
for(String[] s : students){
%>
<tr><td><%=s[0]%></td><td><%=s[1]%></td><td><%=s[2]%></td></tr>
<% } %>
</table>
</body>
</html>