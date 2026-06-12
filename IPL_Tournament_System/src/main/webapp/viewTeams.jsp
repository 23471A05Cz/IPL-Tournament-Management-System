<%@ page import="java.util.*" %>
<%@ page import="dao.TeamDAO" %>
<%@ page import="model.Team" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Teams</title>
</head>
<body>

<h2>Teams List</h2>

<table border="1">

<tr>
<th>ID</th>
<th>Team Name</th>
<th>Captain</th>
<th>Home City</th>
</tr>

<%
TeamDAO dao = new TeamDAO();
ArrayList<Team> teams = dao.getAllTeams();

for(Team t : teams){
%>

<tr>
<td><%= t.getTeamId() %></td>
<td><%= t.getTeamName() %></td>
<td><%= t.getCaptain() %></td>
<td><%= t.getHomeCity() %></td>
</tr>

<%
}
%>

</table>

<br><br>

<a href="addTeam.jsp">Add New Team</a>

</body>
</html>