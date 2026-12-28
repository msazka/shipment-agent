# Shipment Agent

A command-line support agent that answers questions about shipments. It uses Google Gemini through [Spring AI](https://docs.spring.io/spring-ai/reference/), and gets shipment facts from tools on an MCP server.

```
You -> Shipment Agent (Spring Boot) -> Gemini
                  |
                  +-> Shipment MCP server (shipment tools)
```

## Requirements

- Java 25
- A Google Gemini API key
- A shipment MCP server using streamable HTTP, at `http://localhost:8080` by default. It is not part of this repository.

## Setup

1. Create your local config from the example:

   ```bash
   cp src/main/resources/application-example.yaml src/main/resources/application.yaml
   ```

2. Set your API key:

   ```bash
   export GOOGLE_API_KEY=your-key
   ```

`application.yaml` is ignored by git. Keep real keys out of `application-example.yaml`.

| Setting | Purpose |
| --- | --- |
| `spring.ai.google.genai.api-key` | Gemini API key, read from `GOOGLE_API_KEY` |
| `spring.ai.google.genai.chat.model` | Gemini model to use |
| `spring.ai.mcp.client.streamable-http.connections.shipment.url` | Address of the shipment MCP server |

## Run

Start the MCP server first, because the agent connects to it at startup. Then:

```bash
./gradlew bootJar
java -jar build/libs/shipment-agent-0.0.1-SNAPSHOT.jar
```

Type a question, or `exit` to stop:

```
You: Why is parcel TEST-002 stuck?
```

Each question is handled on its own; the agent does not remember earlier messages.

The jar includes your local `application.yaml`, so don't share it if that file contains a real key.

## Test

```bash
./gradlew test
```

The test checks that the application context starts. It needs neither the MCP server nor an API key.

## Troubleshooting

- **`ConnectException` or `Client failed to initialize` at startup:** the MCP server isn't reachable at the configured URL.
- **The app exits right after the welcome line:** it has no keyboard input, which can happen with `./gradlew bootRun`. Run the jar or use your IDE.
