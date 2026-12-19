package com.novastack.promptpulse.controller;

import com.novastack.promptpulse.dto.AiAskRequest;
import com.novastack.promptpulse.dto.AiAskResponse;
import com.novastack.promptpulse.service.AiAssistantService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiAssistantService ai;

    public AiController(AiAssistantService ai) {
        this.ai = ai;
    }

    @PostMapping("/ask")
    public AiAskResponse ask(@RequestBody AiAskRequest req) {
        String answer = ai.ask(req.conversationId(), req.question());
        return new AiAskResponse(req.conversationId(), answer);
    }
    
    @GetMapping(value = "/stream", produces = org.springframework.http.MediaType.TEXT_EVENT_STREAM_VALUE)
    public reactor.core.publisher.Flux<String> stream(
            @RequestParam String question,
            @RequestParam String conversationId) {
        return ai.stream(conversationId, question);
    }
}