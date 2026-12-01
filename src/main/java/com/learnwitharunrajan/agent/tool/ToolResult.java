package com.learnwitharunrajan.agent.tool;

public record ToolResult(String callId, String toolName, ToolResultStatus toolResultStatus, String result) {
    public ToolResult {
        if (callId == null || callId.isBlank()) {
            throw new IllegalArgumentException("Tool result Call ID should not be null or empty");
        }
        if (toolName == null || toolName.isBlank()) {
            throw new IllegalArgumentException("Tool result Name should not be null or empty");
        }
        if (toolResultStatus == null) {
            throw new IllegalArgumentException("Tool result status should not be null ");
        }
        if (result == null) {
            throw new IllegalArgumentException("Tool result should not be null");
        }

        if (toolResultStatus != ToolResultStatus.SUCCESS && result.isBlank()) {
            throw new IllegalArgumentException("Tool result should not be empty if status is not success");
        }
    }
}
