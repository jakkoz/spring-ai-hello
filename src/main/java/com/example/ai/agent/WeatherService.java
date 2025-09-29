package com.example.ai.agent;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

/**
 * W realu: wywołanie zewnętrznego API pogodowego; tu zwracamy mock.
 */
@Component
public class WeatherService {

    @Tool(description = "Get current weather for a city. Returns a short JSON with fields: city, temperatureC, description.")
    public String getWeather(String city) {
        // TODO: podłącz prawdziwe API (np. Open-Meteo) i zwróć JSON.
        // Zostawiamy prosty mock dla demo.
        return """
            { "city": "%s", "temperatureC": 18, "description": "sunny" }
            """.formatted(city);
    }
}