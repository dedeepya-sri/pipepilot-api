package com.pipepilot.controller;

import com.pipepilot.service.PipelineService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pipeline")
public class PipelineController {

    private final PipelineService service;

    public PipelineController(PipelineService service) {
        this.service = service;
    }

    @PostMapping("/run")
    public String runPipeline(@RequestParam String project) {
        return service.runPipeline(project);
    }

    @GetMapping("/logs")
    public List<String> getLogs() {
        return service.readLogs();
    }
}