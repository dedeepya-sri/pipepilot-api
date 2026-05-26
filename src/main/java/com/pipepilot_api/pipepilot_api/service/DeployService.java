package com.pipepilot.service;

import com.pipepilot.util.LoggerUtil;
import org.springframework.stereotype.Service;

@Service
public class DeployService {

    private final LoggerUtil logger;

    public DeployService(LoggerUtil logger) {
        this.logger = logger;
    }

    public void deploy(String project) {
        logger.log("DEPLOY started: " + project);

        logger.log("DEPLOY SUCCESS 🚀");
    }
}