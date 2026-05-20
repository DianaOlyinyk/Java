package org.example.myapp;

import java.io.*;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/system-info")
public class InfoServlet extends HttpServlet {


    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        Runtime runtime = Runtime.getRuntime();
        long totalMemory = runtime.totalMemory() / (1024 * 1024);
        long freeMemory = runtime.freeMemory() / (1024 * 1024);
        long maxMemory = runtime.maxMemory() / (1024 * 1024);
        int processors = runtime.availableProcessors();

        String osName = System.getProperty("os.name");
        String osVersion = System.getProperty("os.version");
        String architecture = System.getProperty("os.arch");

        String javaVersion = System.getProperty("java.version");

        PrintWriter out = response.getWriter();

        out.println("""
                <html>
                <head>
                    <title>System Info</title>
                </head>
                <body>
                """);

        out.println("<h1>Інформація про систему</h1>");

        out.println("<h2>OS</h2>");
        out.println("<p>OS: " + osName + "</p>");
        out.println("<p>Version: " + osVersion + "</p>");
        out.println("<p>Architecture: " + architecture + "</p>");

        out.println("<h2>Java</h2>");
        out.println("<p>Java version: " + javaVersion + "</p>");

        out.println("<h2>CPU</h2>");
        out.println("<p>Available processors: " + processors + "</p>");

        out.println("<h2>RAM</h2>");
        out.println("<p>Total memory: " + totalMemory + " MB</p>");
        out.println("<p>Free memory: " + freeMemory + " MB</p>");
        out.println("<p>Max memory: " + maxMemory + " MB</p>");

        out.println("</body></html>");
    }

    public void destroy() {
    }
}