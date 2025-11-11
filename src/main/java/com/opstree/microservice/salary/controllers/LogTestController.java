package com.opstree.microservice.salary.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LogTestController {
    private static final Logger log = LoggerFactory.getLogger(LogTestController.class);

    @GetMapping("/test-logs")
    public String testLogs() {
        log.debug("Debug log example 🧠");
        log.info("Info log example ℹ️");
        log.warn("Warning log example ⚠️");
        log.error("Error log example ❌");
        log.error("Critical issue detected! 🔥🔥🔥");
        return "Logs generated successfully!";
    }
}
