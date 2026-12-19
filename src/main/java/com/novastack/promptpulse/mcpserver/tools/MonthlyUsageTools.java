package com.novastack.promptpulse.mcpserver.tools;

import com.novastack.promptpulse.mcpserver.model.Engineer;
import com.novastack.promptpulse.mcpserver.repository.EngineerRepository;
import com.novastack.promptpulse.mcpserver.repository.UsageLogRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class MonthlyUsageTools {

    private final EngineerRepository engineerRepo;
    private final UsageLogRepository usageRepo;

    public MonthlyUsageTools(EngineerRepository engineerRepo,
                             UsageLogRepository usageRepo) {
        this.engineerRepo = engineerRepo;
        this.usageRepo = usageRepo;
    }

    @McpTool(name = "getMonthlyUsage",
             description = "Returns the current month's consumed tokens, monthly quota, " +
                           "remaining tokens and status for an engineer given their full name.")
    public Map<String, Object> getMonthlyUsage(
            @McpToolParam(description = "Engineer full name, e.g. 'Nour Ben Salem'")
            String fullName) {

        Engineer e = engineerRepo.findByFullNameIgnoreCase(fullName)
            .orElseThrow(() -> new IllegalArgumentException("Engineer not found: " + fullName));

        long consumed = usageRepo.totalTokensThisMonth(e.getId());
        int limit = e.getMonthlyTokenLimit();
        long remaining = Math.max(0, limit - consumed);
        double pct = limit == 0 ? 0 : (consumed * 100.0) / limit;

        String status;
        if (pct >= 100) status = "Quota reached";
        else if (pct >= 80) status = "Near limit";
        else status = "Normal";

        Map<String, Object> r = new HashMap<>();
        r.put("engineer", e.getFullName());
        r.put("consumedTokens", consumed);
        r.put("monthlyLimit", limit);
        r.put("remainingTokens", remaining);
        r.put("usagePercentage", pct);
        r.put("status", status);
        
        System.out.println("getMonthlyUsage(" + fullName + ") = " + r);
        return r;
    }
}