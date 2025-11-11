package com.opstree.microservice.salary;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class LogTestRunner implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(LogTestRunner.class);

    @Override
    public void run(String... args) {
        log.debug("🧠 DEBUG: Debug message — app startup");
        log.info("💡 INFO: Application started successfully!");
        log.warn("⚠️ WARNING: Something looks off...");
        log.error("🔥 ERROR: Something went wrong!");
        log.error("💀 CRITICAL: System failure simulation!");
    }
}
