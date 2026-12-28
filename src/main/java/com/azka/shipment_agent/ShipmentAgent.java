package com.azka.shipment_agent;

import java.util.Scanner;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ShipmentAgent implements CommandLineRunner {

    private final ChatClient chatClient;

    public ShipmentAgent(ChatClient.Builder builder, ToolCallbackProvider mcpTools) {
        this.chatClient = builder
            .defaultSystem("""
                You are a shipment support agent. Use the tools for shipment facts.
                Clearly separate facts from the tools and your own guesses.
                """)
            .defaultTools(mcpTools)
            .build();
    }

   @Override
public void run(String... args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Shipment agent ready. Type 'exit' to stop.");

    while (true) {
        System.out.print("\nYou: ");
        if (!scanner.hasNextLine()) break;
        String question = scanner.nextLine().trim();
        if (question.equalsIgnoreCase("exit")) break;
        if (question.isEmpty()) continue;

        try {
            System.out.println("Agent: " + chatClient.prompt().user(question).call().content());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
}    

