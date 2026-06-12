<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Team</title>
</head>
<body>

<h2>Add Team</h2>

<form action="AddTeamServlet" method="post">

Team Name:
<input type="text" name="teamName" required>

<br><br>

Captain:
<input type="text" name="captain" required>

<br><br>

Home City:
<input type="text" name="homeCity" required>

<br><br>

<input type="submit" value="Save Team">

</form>

</body>
</html>