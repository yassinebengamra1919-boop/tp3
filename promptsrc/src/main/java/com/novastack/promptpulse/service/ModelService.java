package com.novastack.promptpulse.service;

import com.novastack.promptpulse.dto.ModelResponse;
import com.novastack.promptpulse.repository.LlmModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModelService {

    private final LlmModelRepository repo;

    public ModelService(LlmModelRepository repo) {
        this.repo = repo;
    }

    public List<ModelResponse> findAll() {
        return repo.findAll().stream()
            .map(m -> new ModelResponse(
                m.getId(),
                m.getProvider(),
                m.getModelName(),
                m.getActive()))
            .toList();
    }
}