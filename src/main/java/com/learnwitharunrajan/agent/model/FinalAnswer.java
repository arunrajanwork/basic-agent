package com.learnwitharunrajan.agent.model;

public record FinalAnswer(String answer) implements ModelResponse {
    public FinalAnswer{
        if (answer == null) {
            throw new IllegalArgumentException("answer can not be null");
        }
    }
}
