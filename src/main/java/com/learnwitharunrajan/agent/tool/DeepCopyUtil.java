package com.learnwitharunrajan.agent.tool;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.*;

public class DeepCopyUtil {
    public static Map<String, Object> copyMap(Map<?, ?> map, Set<Object> ancestors) {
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

    public static List<Object> copyList(List<?> list, Set<Object> ancestors) {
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

    public static Object copyValue(Object value, Set<Object> ancestors) {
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
