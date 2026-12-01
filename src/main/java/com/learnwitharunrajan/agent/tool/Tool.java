package com.learnwitharunrajan.agent.tool;

import java.util.Map;

public interface Tool {
    ToolDefinition getToolDefinition();
    String execute(Map<String, Object> arguments);
}
