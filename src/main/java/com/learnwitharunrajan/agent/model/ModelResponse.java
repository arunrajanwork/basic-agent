package com.learnwitharunrajan.agent.model;

public sealed interface ModelResponse permits ToolCalls, FinalAnswer {
}
