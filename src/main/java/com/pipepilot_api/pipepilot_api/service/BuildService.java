package com.pipepilot.service;

import com.pipepilot.util.LoggerUtil;
import org.springframework.stereotype.Service;

@Service
public class BuildService {

    private final LoggerUtil logger;

    public BuildService(LoggerUtil logger) {
        this.logger = logger;
    }

    public boolean build(String project) {
        logger.log("BUILD started: " + project);

        boolean success = Math.random() > 0.2;

        logger.log(success ? "BUILD SUCCESS" : "BUILD FAILED");

        return success;
    }
}