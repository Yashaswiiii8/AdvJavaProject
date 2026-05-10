<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Intrusion Detection Log System</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .header { background-color: #4682B4; color: white; padding: 20px; text-align: center; }
        .nav { margin: 20px 0; }
        .nav a { margin: 0 10px; padding: 10px 20px; background-color: #4CAF50; color: white; text-decoration: none; border-radius: 5px; }
        .nav a:hover { background-color: #45a049; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Intrusion Detection Log System</h1>
        <p>Data Structure: Database (JDBC) | Technology: Servlet/JSP</p>
    </div>

    <div class="nav">
        <a href="${pageContext.request.contextPath}/logs">View Logs</a>
        <a href="${pageContext.request.contextPath}/addLog">Add New Log</a>
    </div>

    <div style="text-align: center; margin-top: 50px;">
        <h2>Welcome to the Intrusion Detection Log System</h2>
        <p>This web application allows you to view and manage intrusion detection logs stored in a database.</p>
        <p>Assignment 2: Servlet/JSP with JDBC integration</p>
    </div>
</body>
</html>