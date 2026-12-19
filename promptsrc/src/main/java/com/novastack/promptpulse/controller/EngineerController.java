package com.novastack.promptpulse.controller;

import com.novastack.promptpulse.dto.EngineerResponse;
import com.novastack.promptpulse.dto.QuotaResponse;
import com.novastack.promptpulse.service.EngineerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/engineers")
public class EngineerController {

    private final EngineerService service;

    public EngineerController(EngineerService service) {
        this.service = service;
    }

    @GetMapping
    public List<EngineerResponse> all() {
        return service.findAll();
    }

    @GetMapping("/{id}/quota")
    public QuotaResponse quota(@PathVariable Long id) {
        return service.quota(id);
    }
}