package com.example.advjava;

/**
 * IntrusionLog class to store intrusion detection log entries
 */
public class IntrusionLog {
    private String logId;
    private String intrusionType;
    private String details;
    private String rawLog;

    // Constructor
    public IntrusionLog(String logId, String intrusionType, String details) {
        this.logId = logId;
        this.intrusionType = intrusionType;
        this.details = details;
    }

    // Constructor with raw log for extraction
    public IntrusionLog(String logId, String rawLog) {
        this.logId = logId;
        this.rawLog = rawLog;
        extractIntrusionType(rawLog);
    }

    // Extract intrusion type using substring()
    private void extractIntrusionType(String rawLog) {
        int startIndex = rawLog.indexOf("INTRUSION: ");
        if (startIndex != -1) {
            startIndex += "INTRUSION: ".length();
            int endIndex = rawLog.indexOf(" - ", startIndex);
            if (endIndex == -1) {
                this.intrusionType = rawLog.substring(startIndex).trim();
            } else {
                this.intrusionType = rawLog.substring(startIndex, endIndex).trim();
            }
        } else {
            this.intrusionType = "Unknown";
        }

        int detailsStart = rawLog.indexOf(" - ");
        if (detailsStart != -1) {
            this.details = rawLog.substring(detailsStart + 3).trim();
        } else {
            this.details = "";
        }
    }

    // Getters
    public String getLogId() { return logId; }
    public String getIntrusionType() { return intrusionType; }
    public String getDetails() { return details; }

    // Use StringBuffer to format the log message
    public String formatLogMessage() {
        StringBuffer sb = new StringBuffer();
        sb.append("Log ID: ").append(logId).append("\n");
        sb.append("Type: ").append(intrusionType).append("\n");
        sb.append("Details: ").append(details);
        return sb.toString();
    }

    @Override
    public String toString() {
        return "IntrusionLog{logId='" + logId + "', intrusionType='" + intrusionType + "', details='" + details + "'}";
    }
}