package com.learnwitharunrajan.agent.tool;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;

import static com.learnwitharunrajan.agent.tool.DeepCopyUtil.copyMap;
import static com.learnwitharunrajan.agent.tool.DeepCopyUtil.copyValue;

public record ToolDefinition(String toolName, String description, Map<String, Object> inputSchema) {

    public ToolDefinition{
        if (toolName == null || toolName.isBlank() || inputSchema == null) {
            throw new IllegalArgumentException("Tool name and schema should not be valid");
        }
        Set<Object> ancestor = Collections.newSetFromMap(new IdentityHashMap<>());
        inputSchema = copyMap(inputSchema, ancestor);
    }
}
