package com.council.invoice.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HomeController {

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String home() {
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <title>AI Invoice Verification</title>
            </head>
            <body>
                <h1>AI Invoice Verification System</h1>
                <p>Welcome to the City Council Invoice Verification Application.</p>
                <p>Application is running successfully!</p>
                <a href="/api/health">Check Application Health</a>
            </body>
            </html>
            """;
    }

    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of(
            "status", "UP",
            "application", "AI Invoice Verification"
        );
    }
}
