package dev.joaoqueiroz.aiagent4j;

import dev.joaoqueiroz.aiagent4j.bots.AIA4JBot;
import dev.joaoqueiroz.aiagent4j.configs.Configuration;
import dev.langchain4j.model.openai.OpenAiChatModel;
import dev.langchain4j.model.openai.OpenAiChatModelName;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class Application {

    public static void main(String[] args) {
        System.out.println("AI Agent 4J - Initializing...");
        System.out.println(Configuration.getGreetings());


        final OpenAiChatModel chat = OpenAiChatModel.builder()
                .apiKey(Configuration.getOpenAIKey())
                .modelName(OpenAiChatModelName.GPT_4_1_MINI)
                .temperature(0.2)
                .build();

        final String telegramToken = Configuration.getTelegramToken();


        final AIA4JBot bot = new AIA4JBot(new OkHttpTelegramClient(telegramToken), chat);

        TelegramBotsLongPollingApplication app = new TelegramBotsLongPollingApplication();

        try {
            app.registerBot(telegramToken, bot);
        } catch (final TelegramApiException e) {
            System.out.println("Error registering bot: " + e.getMessage());
            e.printStackTrace();
        }

    }
}
