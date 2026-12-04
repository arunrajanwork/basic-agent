# basic-agent

When a model asks to look up an object, the application needs to know which tool to run, what arguments it received, and which call the result belongs to. This Java 17 project starts at that boundary.

The code currently covers tool definitions, argument and result records, a registry, and model response types. The agent loop, model provider adapters, and a runnable agent CLI are still in development.

## Compile

You need JDK 17 or newer and Maven.

```sh
git clone https://github.com/arunrajanwork/basic-agent.git
cd basic-agent
mvn compile
```

## Read one request through the code

1. [ToolCall](src/main/java/com/learnwitharunrajan/agent/tool/ToolCall.java) holds the requested tool, the arguments, and the call ID. The argument snapshot gives downstream code stable input.
2. [ToolRegistry](src/main/java/com/learnwitharunrajan/agent/tool/ToolRegistry.java) looks up a tool by its registered name and rejects duplicate registrations.
3. [ToolResult](src/main/java/com/learnwitharunrajan/agent/tool/ToolResult.java) carries the call ID back with a status and a result. The ID lets callers distinguish two requests to the same tool.

[How Tool Calling Works](https://www.learnwitharunrajan.com/blog/how-tool-calling-works) uses a small object lookup to explain the exchange. Its Java example can run by itself without an API key.

Licensed under [Apache License 2.0](LICENSE).
