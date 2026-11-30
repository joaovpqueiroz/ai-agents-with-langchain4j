package dev.joaoqueiroz.aiagent4j;

import dev.joaoqueiroz.aiagent4j.constants.EnvConstants;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiChatModelName;

public class Application {

    public static void main(String[] args) {
        System.out.println("AI Agent 4J - Initializing...");
        final String greetings = System.getenv(EnvConstants.GREETING_ENV_VAR);
        System.out.println(greetings);

        final String apikey = System.getenv(EnvConstants.ENV_OPENAI_API_KEY);

        final OpenAiChatModel chat = OpenAiChatModel.builder()
                .apiKey(apikey)
                .modelName(OpenAiChatModelName.GPT_4_1_MINI)
                .temperature(0.2)
                .build();


        final String prompt = "Qual a formula da agua?";

        System.out.println("Resposta:" + chat.chat(prompt));

    }
}
