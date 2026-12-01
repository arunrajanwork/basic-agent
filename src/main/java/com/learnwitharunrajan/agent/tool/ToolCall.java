package com.learnwitharunrajan.agent.tool;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.learnwitharunrajan.agent.tool.DeepCopyUtil.copyMap;

/** A model's request to invoke a tool, with an immutable snapshot of its JSON arguments. */
public record ToolCall(String id, String toolName, Map<String, Object> arguments) {
    public ToolCall {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Tool call ID must not be blank");
        }
        if (toolName == null || toolName.isBlank()) {
            throw new IllegalArgumentException("Tool name must not be blank");
        }
        if (arguments == null) {
            throw new IllegalArgumentException("Arguments must not be null");
        }

        // Track only ancestors so a shared container can appear in multiple branches.
        Set<Object> ancestors = Collections.newSetFromMap(new IdentityHashMap<>());
        arguments = copyMap(arguments, ancestors);
    }


}
