package com.novastack.promptpulse.service;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class AiAssistantService {

    private final ChatClient chatClient;
    private final SyncMcpToolCallbackProvider mcpTools;

    public AiAssistantService(ChatClient.Builder builder,
                              SessionService sessionService,
                              SyncMcpToolCallbackProvider mcpTools) {
        this.mcpTools = mcpTools;
        this.chatClient = builder
        		.defaultSystem("""
        			    You are the PromptPulse assistant.
        			    Only call the getMonthlyUsage tool when the user explicitly asks about
        			    token usage, quota, consumption, or remaining quota for a specific engineer.
        			    For any other question (greetings, jokes, general chat), answer normally
        			    WITHOUT calling any tool.
        			    After the tool returns, copy the numbers exactly as given and never invent values.
        			    """)
            .defaultAdvisors(SessionAdvisors.builder(sessionService).build())
            .defaultTools(mcpTools)
            .build();
    }

    @PostConstruct
    void checkTools() {
        var callbacks = mcpTools.getToolCallbacks();
        System.out.println("MCP tool callbacks count = " + callbacks.length);
        for (var cb : callbacks) {
            System.out.println("Tool: " + cb.getToolDefinition().name());
        }
    }

    public String ask(String conversationId, String question) {
        return chatClient.prompt()
            .user(question)
            .advisors(SessionAdvisors.session(conversationId))
            .call()
            .content();
    }

    public Flux<String> stream(String conversationId, String question) {
        return chatClient.prompt()
            .user(question)
            .advisors(SessionAdvisors.session(conversationId))
            .stream()
            .content();
    }
}