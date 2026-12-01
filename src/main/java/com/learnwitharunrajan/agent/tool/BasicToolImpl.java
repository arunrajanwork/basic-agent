package com.learnwitharunrajan.agent.tool;

import java.util.List;
import java.util.Map;

public class BasicToolImpl implements Tool {
    private ToolDefinition toolDefinition;
    public BasicToolImpl(ToolDefinition toolDefinition) {
        if (toolDefinition == null) {
            throw new IllegalArgumentException("Tool Defn can not be null");
        }
        this.toolDefinition = toolDefinition;
    }
    @Override
    public ToolDefinition getToolDefinition() {
        return toolDefinition;
    }

    @Override
    public String execute(Map<String, Object> arguments) {
        if (arguments != null && !arguments.isEmpty()) {
            List<String> keys = List.copyOf(arguments.keySet());
            return "Invoking Basic tool with arguments " + arguments.get(keys.get(0));
        }
        return "Invoking with null/empty arguments";
    }
}
