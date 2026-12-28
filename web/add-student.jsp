<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add New Student</title>
</head>
<body>

    <h2>Add New Student</h2>

    <form action="students" method="post">

        <p>
            <label>Matric No:</label><br>
            <input type="text" name="matricNo" required>
        </p>

        <p>
            <label>Full Name:</label><br>
            <input type="text" name="name" required>
        </p>

        <p>
            <label>Email:</label><br>
            <input type="email" name="email" required>
        </p>

        <p>
            <label>Program:</label><br>
            <input type="text" name="program" required>
        </p>

        <p>
            <button type="submit">Save Student</button>
            <a href="students">Cancel / Back</a>
        </p>

    </form>

</body>
</html>