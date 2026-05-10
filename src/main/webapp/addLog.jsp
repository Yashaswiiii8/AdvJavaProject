<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Add New Intrusion Log</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .header { background-color: #4682B4; color: white; padding: 20px; text-align: center; }
        .nav { margin: 20px 0; }
        .nav a { margin: 0 10px; padding: 10px 20px; background-color: #4CAF50; color: white; text-decoration: none; border-radius: 5px; }
        .nav a:hover { background-color: #45a049; }
        form { max-width: 600px; margin: 0 auto; }
        label { display: block; margin-top: 10px; }
        input, select, textarea { width: 100%; padding: 8px; margin-top: 5px; }
        button { padding: 10px 20px; background-color: #4CAF50; color: white; border: none; border-radius: 5px; cursor: pointer; margin-top: 20px; }
        button:hover { background-color: #45a049; }
        .error { color: red; margin-top: 10px; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Add New Intrusion Log</h1>
        <p>Data Structure: Database | Technology: JDBC</p>
    </div>

    <div class="nav">
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/logs">View Logs</a>
    </div>

    <form action="${pageContext.request.contextPath}/addLog" method="post">
        <label for="logId">Log ID:</label>
        <input type="text" id="logId" name="logId" value="${nextLogId}" required>

        <label for="intrusionType">Intrusion Type:</label>
        <select id="intrusionType" name="intrusionType" required>
            <option value="">Select Type</option>
            <option value="Multiple failed login attempts">Multiple failed login attempts</option>
            <option value="Port scanning detected">Port scanning detected</option>
            <option value="SQL injection attempt">SQL injection attempt</option>
            <option value="Brute force attack">Brute force attack</option>
            <option value="XSS attack detected">XSS attack detected</option>
            <option value="Unauthorized file access">Unauthorized file access</option>
            <option value="Malware detected">Malware detected</option>
            <option value="DDoS attack detected">DDoS attack detected</option>
            <option value="Privilege escalation attempt">Privilege escalation attempt</option>
            <option value="Buffer overflow attempt">Buffer overflow attempt</option>
            <option value="DNS spoofing detected">DNS spoofing detected</option>
            <option value="Man-in-the-middle attack">Man-in-the-middle attack</option>
            <option value="Unauthorized SSH access">Unauthorized SSH access</option>
            <option value="Rootkit installation attempt">Rootkit installation attempt</option>
            <option value="Phishing email detected">Phishing email detected</option>
            <option value="Zero-day exploit attempt">Zero-day exploit attempt</option>
            <option value="Crypto-mining malware">Crypto-mining malware</option>
            <option value="Command injection detected">Command injection detected</option>
            <option value="Unauthorized API access">Unauthorized API access</option>
            <option value="Ransomware activity">Ransomware activity</option>
            <option value="Backdoor access detected">Backdoor access detected</option>
        </select>

        <label for="details">Details:</label>
        <textarea id="details" name="details" rows="4"></textarea>

        <button type="submit">Add Log</button>
    </form>

    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>
</body>
</html>