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

    private static Map<String, Object> copyMap(Map<?, ?> map, Set<Object> ancestors) {
        if (!ancestors.add(map)) {
            throw new IllegalArgumentException("Arguments must not contain cycles");
        }
        try {
            Map<String, Object> copy = new LinkedHashMap<>();
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                if (!(entry.getKey() instanceof String key)) {
                    throw new IllegalArgumentException("Argument object keys must be strings");
                }
                copy.put(key, copyValue(entry.getValue(), ancestors));
            }
            return Collections.unmodifiableMap(copy);
        } finally {
            ancestors.remove(map);
        }
    }

    private static List<Object> copyList(List<?> list, Set<Object> ancestors) {
        if (!ancestors.add(list)) {
            throw new IllegalArgumentException("Arguments must not contain cycles");
        }
        try {
            List<Object> copy = new ArrayList<>(list.size());
            for (Object item : list) {
                copy.add(copyValue(item, ancestors));
            }
            return Collections.unmodifiableList(copy);
        } finally {
            ancestors.remove(list);
        }
    }

    private static Object copyValue(Object value, Set<Object> ancestors) {
        if (value == null || value instanceof String || value instanceof Boolean) {
            return value;
        }
        if (value instanceof Map<?, ?> map) {
            return copyMap(map, ancestors);
        }
        if (value instanceof List<?> list) {
            return copyList(list, ancestors);
        }
        if (value instanceof Byte || value instanceof Short || value instanceof Integer
                || value instanceof Long || value.getClass() == BigInteger.class
                || value.getClass() == BigDecimal.class) {
            return value;
        }
        if ((value instanceof Double number && Double.isFinite(number))
                || (value instanceof Float floatingPoint && Float.isFinite(floatingPoint))) {
            return value;
        }
        throw new IllegalArgumentException("Unsupported JSON argument value: " + value.getClass().getName());
    }
}
