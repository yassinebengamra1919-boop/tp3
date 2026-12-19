package com.novastack.promptpulse.service;

import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.model.LlmModel;
import com.novastack.promptpulse.model.UsageLog;
import com.novastack.promptpulse.repository.EngineerRepository;
import com.novastack.promptpulse.repository.LlmModelRepository;
import com.novastack.promptpulse.repository.UsageLogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.novastack.promptpulse.dto.UsageResponse;
import java.util.List;

import java.time.LocalDateTime;
import java.util.NoSuchElementException;

@Service
public class UsageService {
	private final EngineerRepository engineerRepo;
	private final LlmModelRepository modelRepo;
	private final UsageLogRepository usageRepo;
	
	public UsageService(EngineerRepository engineerRepo,
            LlmModelRepository modelRepo,
            UsageLogRepository usageRepo) {
		this.engineerRepo = engineerRepo;
		this.modelRepo = modelRepo;
		this.usageRepo = usageRepo;
	}
	
	@Transactional
	public UsageLog recordUsage(Long engineerId,
			Long modelId,Integer inputTokens,
			Integer outputTokens,String purpose) {
		Engineer engineer = engineerRepo.findById(engineerId)
				.orElseThrow(()->new NoSuchElementException("Engineer not found"));
		LlmModel model = modelRepo.findById(modelId)
				.orElseThrow(()->new NoSuchElementException("Model not found"));
		if (!Boolean.TRUE.equals(engineer.getActive()))
            throw new IllegalArgumentException("Engineer is inactive");
        if (!Boolean.TRUE.equals(model.getActive()))
            throw new IllegalArgumentException("Model is inactive");
        if (inputTokens == null || outputTokens == null || inputTokens < 0 || outputTokens < 0)
            throw new IllegalArgumentException("Tokens must be non-negative");
        if (purpose == null || purpose.isBlank())
            throw new IllegalArgumentException("Purpose is required");
        UsageLog log = new UsageLog();
        log.setEngineer(engineer);
        log.setModel(model);
        log.setInputTokens(inputTokens);
        log.setOutputTokens(outputTokens);
        log.setPurpose(purpose);
        log.setUsedAt(LocalDateTime.now());
        return usageRepo.save(log);
	}
	
	public List<UsageResponse> findAllUsages() {
	    return usageRepo.findAll().stream()
	        .map(u -> new UsageResponse(
	            u.getId(),
	            u.getEngineer().getFullName(),
	            u.getModel().getModelName(),
	            u.getInputTokens(),
	            u.getOutputTokens(),
	            u.getPurpose(),
	            u.getUsedAt()))
	        .toList();
	}
}
