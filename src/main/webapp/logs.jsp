<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Intrusion Logs</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        .header { background-color: #4682B4; color: white; padding: 20px; text-align: center; }
        .nav { margin: 20px 0; }
        .nav a { margin: 0 10px; padding: 10px 20px; background-color: #4CAF50; color: white; text-decoration: none; border-radius: 5px; }
        .nav a:hover { background-color: #45a049; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #f2f2f2; }
        tr:nth-child(even) { background-color: #f9f9f9; }
        .filter-form { margin: 20px 0; }
        select, button { padding: 8px; margin: 5px; }
    </style>
</head>
<body>
    <div class="header">
        <h1>Intrusion Detection Logs</h1>
        <p>Data Structure: Database | Technology: JDBC</p>
    </div>

    <div class="nav">
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/addLog">Add New Log</a>
    </div>

    <div class="filter-form">
        <form action="${pageContext.request.contextPath}/logs" method="get">
            <label for="filter">Filter by Type:</label>
            <select name="filter" id="filter">
                <option value="All" ${currentFilter == 'All' ? 'selected' : ''}>All</option>
                <option value="Multiple failed login attempts" ${currentFilter == 'Multiple failed login attempts' ? 'selected' : ''}>Multiple failed login attempts</option>
                <option value="Port scanning detected" ${currentFilter == 'Port scanning detected' ? 'selected' : ''}>Port scanning detected</option>
                <option value="SQL injection attempt" ${currentFilter == 'SQL injection attempt' ? 'selected' : ''}>SQL injection attempt</option>
                <option value="Brute force attack" ${currentFilter == 'Brute force attack' ? 'selected' : ''}>Brute force attack</option>
                <option value="XSS attack detected" ${currentFilter == 'XSS attack detected' ? 'selected' : ''}>XSS attack detected</option>
                <option value="Unauthorized file access" ${currentFilter == 'Unauthorized file access' ? 'selected' : ''}>Unauthorized file access</option>
                <option value="Malware detected" ${currentFilter == 'Malware detected' ? 'selected' : ''}>Malware detected</option>
                <option value="DDoS attack detected" ${currentFilter == 'DDoS attack detected' ? 'selected' : ''}>DDoS attack detected</option>
                <option value="Privilege escalation attempt" ${currentFilter == 'Privilege escalation attempt' ? 'selected' : ''}>Privilege escalation attempt</option>
                <option value="Buffer overflow attempt" ${currentFilter == 'Buffer overflow attempt' ? 'selected' : ''}>Buffer overflow attempt</option>
                <option value="DNS spoofing detected" ${currentFilter == 'DNS spoofing detected' ? 'selected' : ''}>DNS spoofing detected</option>
                <option value="Man-in-the-middle attack" ${currentFilter == 'Man-in-the-middle attack' ? 'selected' : ''}>Man-in-the-middle attack</option>
                <option value="Unauthorized SSH access" ${currentFilter == 'Unauthorized SSH access' ? 'selected' : ''}>Unauthorized SSH access</option>
                <option value="Rootkit installation attempt" ${currentFilter == 'Rootkit installation attempt' ? 'selected' : ''}>Rootkit installation attempt</option>
                <option value="Phishing email detected" ${currentFilter == 'Phishing email detected' ? 'selected' : ''}>Phishing email detected</option>
                <option value="Zero-day exploit attempt" ${currentFilter == 'Zero-day exploit attempt' ? 'selected' : ''}>Zero-day exploit attempt</option>
                <option value="Crypto-mining malware" ${currentFilter == 'Crypto-mining malware' ? 'selected' : ''}>Crypto-mining malware</option>
                <option value="Command injection detected" ${currentFilter == 'Command injection detected' ? 'selected' : ''}>Command injection detected</option>
                <option value="Unauthorized API access" ${currentFilter == 'Unauthorized API access' ? 'selected' : ''}>Unauthorized API access</option>
                <option value="Ransomware activity" ${currentFilter == 'Ransomware activity' ? 'selected' : ''}>Ransomware activity</option>
                <option value="Backdoor access detected" ${currentFilter == 'Backdoor access detected' ? 'selected' : ''}>Backdoor access detected</option>
            </select>
            <button type="submit">Apply Filter</button>
        </form>
    </div>

    <table>
        <thead>
            <tr>
                <th>Log ID</th>
                <th>Intrusion Type</th>
                <th>Details</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="log" items="${logs}">
                <tr>
                    <td>${log.logId}</td>
                    <td>${log.intrusionType}</td>
                    <td>${log.details}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <c:if test="${empty logs}">
        <p>No logs found.</p>
    </c:if>
</body>
</html>