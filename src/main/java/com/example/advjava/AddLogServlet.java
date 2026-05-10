package com.example.advjava;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

/**
 * Servlet to handle adding new intrusion logs
 */
public class AddLogServlet extends HttpServlet {
    private IntrusionLogDAO dao;

    @Override
    public void init() throws ServletException {
        dao = new IntrusionLogDAO();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String logId = request.getParameter("logId");
        String intrusionType = request.getParameter("intrusionType");
        String details = request.getParameter("details");

        if (logId != null && !logId.trim().isEmpty() &&
            intrusionType != null && !intrusionType.trim().isEmpty()) {

            IntrusionLog log = new IntrusionLog(logId.trim(), intrusionType.trim(), details != null ? details.trim() : "");

            try {
                dao.insertLog(log);
                response.sendRedirect(request.getContextPath() + "/logs");
            } catch (SQLException e) {
                request.setAttribute("error", "Failed to add log: " + e.getMessage());
                RequestDispatcher dispatcher = request.getRequestDispatcher("/addLog.jsp");
                dispatcher.forward(request, response);
            }
        } else {
            request.setAttribute("error", "Log ID and Intrusion Type are required");
            RequestDispatcher dispatcher = request.getRequestDispatcher("/addLog.jsp");
            dispatcher.forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Generate next log ID
        try {
            int nextId = dao.getAllLogs().size() + 1;
            String nextLogId = "LOG" + String.format("%03d", nextId);
            request.setAttribute("nextLogId", nextLogId);
        } catch (SQLException e) {
            request.setAttribute("nextLogId", "LOG001");
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher("/addLog.jsp");
        dispatcher.forward(request, response);
    }
}