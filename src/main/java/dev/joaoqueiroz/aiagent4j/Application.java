package dev.joaoqueiroz.aiagent4j;

public class Application {

    public static void main(String[] args) {
        System.out.println("AI Agent 4J - Initializing...");
        final String greetings = System.getenv("GREETINGS");
        System.out.println(greetings);
    }
}
