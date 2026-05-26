package com.pipepilot.service;

import com.pipepilot.util.LoggerUtil;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PipelineService {

    private final BuildService buildService;
    private final TestService testService;
    private final DeployService deployService;
    private final LoggerUtil logger;

    public PipelineService(BuildService buildService,
                           TestService testService,
                           DeployService deployService,
                           LoggerUtil logger) {
        this.buildService = buildService;
        this.testService = testService;
        this.deployService = deployService;
        this.logger = logger;
    }

    public String runPipeline(String project) {

        logger.log("PIPELINE START: " + project);

        if (!buildService.build(project)) {
            return "BUILD FAILED";
        }

        if (!testService.test(project)) {
            return "TEST FAILED";
        }

        deployService.deploy(project);

        logger.log("PIPELINE SUCCESS: " + project);

        return "PIPELINE SUCCESS 🚀 for " + project;
    }

    public List<String> readLogs() {
        return logger.readLogs();
    }
}