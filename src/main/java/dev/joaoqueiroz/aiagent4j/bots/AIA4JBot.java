package dev.joaoqueiroz.aiagent4j.bots;

import dev.langchain4j.model.openai.OpenAiChatModel;
import org.telegram.telegrambots.longpolling.util.DefaultLongPollingUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.util.List;

public class AIA4JBot extends DefaultLongPollingUpdateConsumer {

    private final TelegramClient client;
    private final OpenAiChatModel chat;

    public AIA4JBot(final TelegramClient client, final OpenAiChatModel chat) {
        this.client = client;
        this.chat = chat;
    }

    @Override
    public void consume(final List<Update> updates) {
        super.consume(updates);
    }

    @Override
    public void consume(final Update update) {
        if (!update.hasMessage()) {
            return;
        }

        final String userID = update.getMessage().getFrom().getId().toString();
        final String userName = update.getMessage().getFrom().getUserName();
        final String message = update.getMessage().getText();
        final long chatId = update.getMessage().getChatId();


        System.out.printf("[AOC_BOT] - INFO - User Id: %s%n", userID);
        System.out.printf("[AOC_BOT] - INFO - User Name: %s%n", userName);
        System.out.printf("[AOC_BOT] - INFO - Message: %s%n", message);


        final String response = chat.chat(message);
        sendMessage(chatId, response);

    }

    private void sendMessage(final long chatId, final String message) {
        try {
            client.execute(SendMessage.builder()
                    .chatId(chatId)
                    .text(message)
                    .build());
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }


}
