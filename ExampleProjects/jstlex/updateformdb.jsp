<!DOCTYPE html>
<html>
<head>
    <title>Update Name</title>
</head>
<body>
    <h2>Update Name by ID</h2>
    <form action="updatedb.jsp" method="post">
        <label for="id">ID:</label>
        <input type="text" id="id" name="id" required>
        <br><br>
        <label for="name">New Name:</label>
        <input type="text" id="name" name="name" required>
        <br><br>
        <input type="submit" value="Update">
    </form>
</body>
</html>