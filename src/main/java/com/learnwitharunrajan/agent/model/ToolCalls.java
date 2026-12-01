package com.learnwitharunrajan.agent.model;

import com.learnwitharunrajan.agent.tool.ToolCall;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public record ToolCalls(List<ToolCall> toolCalls) implements ModelResponse {
    public ToolCalls{
        if (toolCalls == null || toolCalls.isEmpty()) {
            throw new IllegalArgumentException("ToolCalls can not be null or empty");
        }
        for (ToolCall call : toolCalls) {
            if (call == null) {
                throw new IllegalArgumentException("ToolCalls entry can not be null");
            }
        }
        toolCalls = Collections.unmodifiableList(new ArrayList<>(toolCalls));
    }
}
