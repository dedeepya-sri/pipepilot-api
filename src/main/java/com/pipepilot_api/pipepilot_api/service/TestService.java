package com.pipepilot.service;

import com.pipepilot.util.LoggerUtil;
import org.springframework.stereotype.Service;

@Service
public class TestService {

    private final LoggerUtil logger;

    public TestService(LoggerUtil logger) {
        this.logger = logger;
    }

    public boolean test(String project) {
        logger.log("TEST started: " + project);

        boolean success = Math.random() > 0.3;

        logger.log(success ? "TEST PASSED" : "TEST FAILED");

        return success;
    }
}