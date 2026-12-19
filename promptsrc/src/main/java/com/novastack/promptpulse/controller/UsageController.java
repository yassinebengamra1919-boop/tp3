package com.novastack.promptpulse.controller;

import com.novastack.promptpulse.dto.UsageRequest;
import com.novastack.promptpulse.dto.UsageResponse;
import com.novastack.promptpulse.model.UsageLog;
import com.novastack.promptpulse.service.UsageService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usages")
public class UsageController {

    private final UsageService service;

    public UsageController(UsageService service) {
        this.service = service;
    }

    @GetMapping
    public List<UsageResponse> all() {
        return service.findAllUsages();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsageResponse create(@RequestBody UsageRequest req) {
        UsageLog saved = service.recordUsage(
            req.engineerId(), req.modelId(),
            req.inputTokens(), req.outputTokens(), req.purpose());
        return new UsageResponse(
            saved.getId(),
            saved.getEngineer().getFullName(),
            saved.getModel().getModelName(),
            saved.getInputTokens(),
            saved.getOutputTokens(),
            saved.getPurpose(),
            saved.getUsedAt());
    }
}