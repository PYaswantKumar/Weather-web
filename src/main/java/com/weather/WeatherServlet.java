package com.weather;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class WeatherServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Read the "city" parameter sent from the frontend HTML
        String city = request.getParameter("city");
        if (city == null || city.trim().isEmpty()) {
            city = "Unknown";
        }

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();

        // Simple conditional logic to make the app feel dynamic
        String temp;
        String humidity;

        if (city.equalsIgnoreCase("Hyderabad")) {
            temp = "32°C";
            humidity = "65%";
        } else if (city.equalsIgnoreCase("Delhi")) {
            temp = "38°C";
            humidity = "40%";
        } else if (city.equalsIgnoreCase("Mumbai")) {
            temp = "30°C";
            humidity = "85%";
        } else {
            // Default simulated data for any other city typed in
            temp = "25°C";
            humidity = "50%";
        }

        // Build a dynamic JSON string
        String jsonResponse = String.format("""
            {
                "city": "%s",
                "temp": "%s",
                "humidity": "%s"
            }
            """, city, temp, humidity);

        out.print(jsonResponse);
        out.flush();
    }
}