package com.novastack.promptpulse.service;

import com.novastack.promptpulse.dto.EngineerResponse;
import com.novastack.promptpulse.dto.QuotaResponse;
import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.repository.EngineerRepository;
import com.novastack.promptpulse.repository.UsageLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class EngineerService {

    private final EngineerRepository repo;
    private final UsageLogRepository usageRepo;

    public EngineerService(EngineerRepository repo,UsageLogRepository usageRepo) {
        this.repo = repo;
        this.usageRepo = usageRepo;
    }

    public List<EngineerResponse> findAll() {
        return repo.findAll().stream()
            .map(e -> new EngineerResponse(
                e.getId(),
                e.getFullName(),
                e.getTeam(),
                e.getMonthlyTokenLimit(),
                e.getActive()))
            .toList();
    }
    
    public QuotaResponse quota(Long id) {
        Engineer e = repo.findById(id)
            .orElseThrow(() -> new NoSuchElementException("Engineer not found"));
        long consumed = usageRepo.totalTokensThisMonth(id);
        int limit = e.getMonthlyTokenLimit();
        long remaining = Math.max(0, limit - consumed);
        double pct = limit == 0 ? 0 : (consumed * 100.0) / limit;
        String status;
        if (pct >= 100) status = "Quota reached";
        else if (pct >= 80) status = "Near limit";
        else status = "Normal";
        return new QuotaResponse(e.getId(), e.getFullName(),
            consumed, limit, remaining, pct, status);
    }
}