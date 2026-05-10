package com.example.advjava;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for IntrusionLog database operations
 */
public class IntrusionLogDAO {
    private static final String DB_URL = "jdbc:h2:~/intrusion_logs";
    private static final String USER = "sa";
    private static final String PASS = "";

    static {
        try {
            Class.forName("org.h2.Driver");
            createTableIfNotExists();
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
    }

    private static void createTableIfNotExists() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS intrusion_logs (" +
                     "log_id VARCHAR(10) PRIMARY KEY, " +
                     "intrusion_type VARCHAR(100), " +
                     "details VARCHAR(500))";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    public void insertLog(IntrusionLog log) throws SQLException {
        String sql = "INSERT INTO intrusion_logs (log_id, intrusion_type, details) VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, log.getLogId());
            pstmt.setString(2, log.getIntrusionType());
            pstmt.setString(3, log.getDetails());
            pstmt.executeUpdate();
        }
    }

    public List<IntrusionLog> getAllLogs() throws SQLException {
        List<IntrusionLog> logs = new ArrayList<>();
        String sql = "SELECT * FROM intrusion_logs ORDER BY log_id";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                IntrusionLog log = new IntrusionLog(
                    rs.getString("log_id"),
                    rs.getString("intrusion_type"),
                    rs.getString("details")
                );
                logs.add(log);
            }
        }
        return logs;
    }

    public List<IntrusionLog> getLogsByType(String type) throws SQLException {
        List<IntrusionLog> logs = new ArrayList<>();
        String sql = "SELECT * FROM intrusion_logs WHERE intrusion_type = ? ORDER BY log_id";
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, type);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    IntrusionLog log = new IntrusionLog(
                        rs.getString("log_id"),
                        rs.getString("intrusion_type"),
                        rs.getString("details")
                    );
                    logs.add(log);
                }
            }
        }
        return logs;
    }

    // Initialize with sample data if table is empty
    public void initializeSampleData() throws SQLException {
        if (getAllLogs().isEmpty()) {
            String[] rawLogs = {
                "INTRUSION: Multiple failed login attempts - IP: 192.168.1.100, User: admin",
                "INTRUSION: Port scanning detected - IP: 10.0.0.55, Ports: 1-1024",
                "INTRUSION: Multiple failed login attempts - IP: 192.168.1.105, User: root",
                "INTRUSION: SQL injection attempt - URL: /login.php?id=1' OR '1'='1",
                "INTRUSION: Multiple failed login attempts - IP: 192.168.1.110, User: admin",
                "INTRUSION: Brute force attack - IP: 172.16.0.50, Attempts: 500",
                "INTRUSION: Multiple failed login attempts - IP: 192.168.1.120, User: guest",
                "INTRUSION: XSS attack detected - Script: <script>alert('xss')</script>",
                "INTRUSION: Multiple failed login attempts - IP: 192.168.1.115, User: admin",
                "INTRUSION: Unauthorized file access - File: /etc/passwd",
                "INTRUSION: Malware detected - File: C:\\Windows\\System32\\suspicious.exe, Signature: Trojan.Generic",
                "INTRUSION: DDoS attack detected - Target: 203.0.113.5, Packets: 1000000/sec",
                "INTRUSION: Privilege escalation attempt - User: guest, Target: root access",
                "INTRUSION: Buffer overflow attempt - Application: Apache, Memory: 0x7fff0000",
                "INTRUSION: DNS spoofing detected - Query: google.com, Response IP: 192.168.1.1",
                "INTRUSION: Man-in-the-middle attack - Protocol: HTTPS, Certificate mismatch detected",
                "INTRUSION: Unauthorized SSH access - IP: 203.0.113.100, Port: 22, Failed key authentication",
                "INTRUSION: Rootkit installation attempt - Process: svchost.exe, Suspicious module detected",
                "INTRUSION: Phishing email detected - Sender: noreply@paypa1.com, Subject: Verify Account",
                "INTRUSION: Zero-day exploit attempt - Vulnerability: CVE-Unknown, Payload: shellcode injection",
                "INTRUSION: Crypto-mining malware - IP: 192.168.1.77, CPU Usage: 95%, Process: miner.exe",
                "INTRUSION: Command injection detected - Input: ../../../etc/passwd, Attempted directory traversal",
                "INTRUSION: Unauthorized API access - Token: stolen_bearer_token_xyz123, Multiple requests detected",
                "INTRUSION: Ransomware activity - Files encrypted: 5000, Extension: .locked, Ransom note: decrypt.txt",
                "INTRUSION: Backdoor access detected - Port: 4444, Reverse shell connection from 10.20.30.40",
                "INTRUSION: Backdoor access detected - Port: 4444, Reverse shell connection from 10.20.30.40"
            };

            for (int i = 0; i < rawLogs.length; i++) {
                String logId = "LOG" + String.format("%03d", i + 1);
                IntrusionLog log = new IntrusionLog(logId, rawLogs[i]);
                insertLog(log);
            }
        }
    }
}