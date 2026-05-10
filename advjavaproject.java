import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Intrusion Detection Log System
 * 
 * Data Structure Used: ArrayList
 * Significance: Dynamic array that allows efficient insertion, deletion, and random access.
 * It automatically grows as needed and is ideal for storing a collection of log entries
 * that can be sorted and filtered.
 * 
 * Further Enhancements for Assignment2:
 * - Add database connectivity for persistent storage
 * - Implement file I/O for importing/exporting logs
 * - Add timestamp-based filtering
 * - Implement user authentication for the system
 * - Add real-time log monitoring
 * - Implement alert system for critical intrusions
 */

public class advjavaproject {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new IntrusionDetectionGUI());
    }
}

/**
 * IntrusionLog class to store intrusion detection log entries
 */
class IntrusionLog {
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

/**
 * GUI class for Intrusion Detection Log System using Java Swings
 */
class IntrusionDetectionGUI extends JFrame {
    private ArrayList<IntrusionLog> intrusionLogs;
    private JTable table;
    private DefaultTableModel tableModel;
    private JTextArea logDetailsArea;
    private JComboBox<String> filterComboBox;
    private JRadioButton sortByIdRadio;
    private JRadioButton sortByTypeRadio;

    public IntrusionDetectionGUI() {
        intrusionLogs = new ArrayList<>();

        setTitle("Intrusion Detection Log System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        initializeSampleData();
        createTopPanel();
        createMainPanel();
        createFooterPanel();
        displayLogs(intrusionLogs);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void initializeSampleData() {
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
            intrusionLogs.add(log);
        }
    }

    private void createTopPanel() {
        JPanel topPanel = new JPanel(new BorderLayout());
        
        // Header Panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(70, 130, 180));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("Intrusion Detection Log System");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);

        JLabel subtitleLabel = new JLabel("Data Structure: ArrayList");
        subtitleLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        subtitleLabel.setForeground(new Color(200, 200, 200));

        JPanel titlePanel = new JPanel(new GridLayout(2, 1));
        titlePanel.setOpaque(false);
        titlePanel.add(titleLabel);
        titlePanel.add(subtitleLabel);

        headerPanel.add(titlePanel, BorderLayout.WEST);

        JButton addButton = new JButton("Add New Log");
        addButton.setFont(new Font("Arial", Font.BOLD, 12));
        addButton.addActionListener(e -> showAddLogDialog());
        headerPanel.add(addButton, BorderLayout.EAST);

        topPanel.add(headerPanel, BorderLayout.NORTH);

        // Filter Panel
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        filterPanel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY), "Filter & Sort Options", 0, 0, new Font("Arial", Font.BOLD, 12)));

        JLabel filterLabel = new JLabel("Filter by Type:");
        filterLabel.setFont(new Font("Arial", Font.BOLD, 12));
        filterComboBox = new JComboBox<>(new String[]{"All", "Multiple failed login attempts", 
            "Port scanning detected", "SQL injection attempt", "Brute force attack", 
            "XSS attack detected", "Unauthorized file access", "Malware detected",
            "DDoS attack detected", "Privilege escalation attempt", "Buffer overflow attempt",
            "DNS spoofing detected", "Man-in-the-middle attack", "Unauthorized SSH access",
            "Rootkit installation attempt", "Phishing email detected", "Zero-day exploit attempt",
            "Crypto-mining malware", "Command injection detected", "Unauthorized API access",
            "Ransomware activity", "Backdoor access detected"});
        filterComboBox.setFont(new Font("Arial", Font.PLAIN, 12));
        filterComboBox.addActionListener(e -> applyFilter());

        JLabel sortLabel = new JLabel("Sort by:");
        sortLabel.setFont(new Font("Arial", Font.BOLD, 12));
        
        sortByIdRadio = new JRadioButton("Log ID", true);
        sortByIdRadio.setFont(new Font("Arial", Font.PLAIN, 12));
        sortByIdRadio.addActionListener(e -> applySort());

        sortByTypeRadio = new JRadioButton("Intrusion Type", false);
        sortByTypeRadio.setFont(new Font("Arial", Font.PLAIN, 12));
        sortByTypeRadio.addActionListener(e -> applySort());

        ButtonGroup sortGroup = new ButtonGroup();
        sortGroup.add(sortByIdRadio);
        sortGroup.add(sortByTypeRadio);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFont(new Font("Arial", Font.BOLD, 12));
        refreshButton.addActionListener(e -> {
            filterComboBox.setSelectedItem("All");
            sortByIdRadio.setSelected(true);
            displayLogs(intrusionLogs);
        });

        filterPanel.add(filterLabel);
        filterPanel.add(filterComboBox);
        filterPanel.add(Box.createHorizontalStrut(20));
        filterPanel.add(sortLabel);
        filterPanel.add(sortByIdRadio);
        filterPanel.add(sortByTypeRadio);
        filterPanel.add(Box.createHorizontalStrut(20));
        filterPanel.add(refreshButton);

        topPanel.add(filterPanel, BorderLayout.SOUTH);
        
        add(topPanel, BorderLayout.NORTH);
    }

    private void createMainPanel() {
        JPanel mainPanel = new JPanel(new BorderLayout(5, 5));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columnNames = {"Log ID", "Intrusion Type", "Details"};
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(100, 149, 237));
        table.getTableHeader().setForeground(Color.WHITE);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow != -1) {
                    displayLogDetails(selectedRow);
                }
            }
        });

        JScrollPane tableScrollPane = new JScrollPane(table);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY), "Intrusion Logs", 0, 0, new Font("Arial", Font.BOLD, 12)));

        logDetailsArea = new JTextArea(8, 30);
        logDetailsArea.setFont(new Font("Courier New", Font.PLAIN, 12));
        logDetailsArea.setEditable(false);
        logDetailsArea.setBackground(new Color(245, 245, 245));
        logDetailsArea.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY), "Log Details (Formatted with StringBuffer)", 0, 0, new Font("Arial", Font.BOLD, 12)));

        JScrollPane detailsScrollPane = new JScrollPane(logDetailsArea);
        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, tableScrollPane, detailsScrollPane);
        splitPane.setDividerLocation(350);

        mainPanel.add(splitPane, BorderLayout.CENTER);
        add(mainPanel, BorderLayout.CENTER);
    }

    private void createFooterPanel() {
        JPanel footerPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        footerPanel.setBackground(new Color(240, 240, 240));
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel infoLabel = new JLabel("Data Structure: ArrayList | Significance: Dynamic storage with O(1) access and automatic growth");
        infoLabel.setFont(new Font("Arial", Font.ITALIC, 11));
        infoLabel.setForeground(new Color(100, 100, 100));

        footerPanel.add(infoLabel);
        add(footerPanel, BorderLayout.SOUTH);
    }

    private void displayLogs(ArrayList<IntrusionLog> logs) {
        tableModel.setRowCount(0);
        for (IntrusionLog log : logs) {
            Object[] row = {log.getLogId(), log.getIntrusionType(), log.getDetails()};
            tableModel.addRow(row);
        }
    }

    private void displayLogDetails(int row) {
        ArrayList<IntrusionLog> currentLogs = getCurrentFilteredList();
        if (row < currentLogs.size()) {
            IntrusionLog log = currentLogs.get(row);
            StringBuffer sb = new StringBuffer();
            sb.append("═══════════════════════════════════════\n");
            sb.append("         INTRUSION LOG DETAILS         \n");
            sb.append("═══════════════════════════════════════\n\n");
            sb.append(String.format("%-15s: %s\n", "Log ID", log.getLogId()));
            sb.append(String.format("%-15s: %s\n", "Intrusion Type", log.getIntrusionType()));
            sb.append(String.format("%-15s: %s\n", "Details", log.getDetails()));
            sb.append("\n───────────────────────────────────────\n");
            sb.append("Formatted using StringBuffer for\n");
            sb.append("efficient string manipulation.\n");
            sb.append("═══════════════════════════════════════");
            logDetailsArea.setText(sb.toString());
        }
    }

    private ArrayList<IntrusionLog> getCurrentFilteredList() {
        String selectedFilter = (String) filterComboBox.getSelectedItem();
        ArrayList<IntrusionLog> filtered = new ArrayList<>();
        for (IntrusionLog log : intrusionLogs) {
            if ("All".equals(selectedFilter) || log.getIntrusionType().equals(selectedFilter)) {
                filtered.add(log);
            }
        }
        return filtered;
    }

    private void applyFilter() {
        String selectedFilter = (String) filterComboBox.getSelectedItem();
        ArrayList<IntrusionLog> filtered = new ArrayList<>();
        for (IntrusionLog log : intrusionLogs) {
            if ("All".equals(selectedFilter) || log.getIntrusionType().equals(selectedFilter)) {
                filtered.add(log);
            }
        }
        applySortToList(filtered);
        displayLogs(filtered);
    }

    private void applySort() {
        applyFilter();
    }

    private void applySortToList(ArrayList<IntrusionLog> logs) {
        if (sortByIdRadio.isSelected()) {
            Collections.sort(logs, new Comparator<IntrusionLog>() {
                @Override
                public int compare(IntrusionLog o1, IntrusionLog o2) {
                    return o1.getLogId().compareTo(o2.getLogId());
                }
            });
        } else if (sortByTypeRadio.isSelected()) {
            Collections.sort(logs, new Comparator<IntrusionLog>() {
                @Override
                public int compare(IntrusionLog o1, IntrusionLog o2) {
                    return o1.getIntrusionType().compareTo(o2.getIntrusionType());
                }
            });
        }
    }

    private void showAddLogDialog() {
        JDialog dialog = new JDialog(this, "Add New Intrusion Log", true);
        dialog.setSize(500, 300);
        dialog.setLayout(new GridLayout(5, 2, 10, 10));
        dialog.setLocationRelativeTo(this);

        JLabel logIdLabel = new JLabel("Log ID:");
        JTextField logIdField = new JTextField("LOG" + String.format("%03d", intrusionLogs.size() + 1));
        
        JLabel typeLabel = new JLabel("Intrusion Type:");
        JTextField typeField = new JTextField();
        
        JLabel detailsLabel = new JLabel("Details:");
        JTextField detailsField = new JTextField();

        JButton addButton = new JButton("Add Log");
        JButton cancelButton = new JButton("Cancel");

        addButton.addActionListener(e -> {
            String logId = logIdField.getText().trim();
            String type = typeField.getText().trim();
            String details = detailsField.getText().trim();
            
            if (!logId.isEmpty() && !type.isEmpty()) {
                IntrusionLog newLog = new IntrusionLog(logId, type, details);
                intrusionLogs.add(newLog);
                applyFilter();
                dialog.dispose();
                JOptionPane.showMessageDialog(this, "Log added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(dialog, "Please fill in Log ID and Intrusion Type", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        dialog.add(logIdLabel);
        dialog.add(logIdField);
        dialog.add(typeLabel);
        dialog.add(typeField);
        dialog.add(detailsLabel);
        dialog.add(detailsField);
        dialog.add(addButton);
        dialog.add(cancelButton);

        dialog.setVisible(true);
    }
}