package com.example.advjava;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Servlet to display the list of intrusion logs
 */
public class LogListServlet extends HttpServlet {
    private IntrusionLogDAO dao;

    @Override
    public void init() throws ServletException {
        dao = new IntrusionLogDAO();
        try {
            dao.initializeSampleData();
        } catch (SQLException e) {
            throw new ServletException("Database initialization failed", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String filter = request.getParameter("filter");
            List<IntrusionLog> logs;

            if (filter != null && !filter.equals("All") && !filter.isEmpty()) {
                logs = dao.getLogsByType(filter);
            } else {
                logs = dao.getAllLogs();
            }

            request.setAttribute("logs", logs);
            request.setAttribute("currentFilter", filter != null ? filter : "All");

            RequestDispatcher dispatcher = request.getRequestDispatcher("/logs.jsp");
            dispatcher.forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Database access error", e);
        }
    }
}