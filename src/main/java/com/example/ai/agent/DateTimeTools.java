package com.example.ai.agent;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

@Component
public class DateTimeTools {

    @Tool(description = "Get the current date and time in the user's timezone (ISO-8601).")
    public String getCurrentDateTime() {
        var zone = LocaleContextHolder.getTimeZone().toZoneId();
        return LocalDateTime.now().atZone(zone).format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);
    }

    @Tool(description = "Add minutes to an ISO-8601 time and return the result in ISO-8601.")
    public String plusMinutes(String isoTime, int minutes) {
        var dt = LocalDateTime.parse(isoTime, DateTimeFormatter.ISO_DATE_TIME);
        return dt.plusMinutes(minutes).format(DateTimeFormatter.ISO_DATE_TIME);
    }
}