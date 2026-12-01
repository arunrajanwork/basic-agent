package com.learnwitharunrajan.agent.tool;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ToolRegistry {
    private final Map<String, Tool> registry;

    public ToolRegistry() {
        registry =  new ConcurrentHashMap<>();
    }

    public void addTool(Tool tool) {
        Tool toolResult = registry.putIfAbsent(tool.getToolDefinition().toolName(), tool);
        if (toolResult != null) {
            throw new IllegalArgumentException("Tool is already registered");
        }
    }

    public Optional<Tool> getTool(String toolName) {
        Tool tool = registry.getOrDefault(toolName, null);
        return tool == null ? Optional.empty() : Optional.of(tool);
    }

    public void removeTool(String toolName) {
        registry.remove(toolName);
    }

    public List<Tool> listTools(){
        return List.copyOf(registry.values());
    }
}
