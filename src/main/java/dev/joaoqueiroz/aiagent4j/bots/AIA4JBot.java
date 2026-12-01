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


        System.out.printf("User Id(%s), User Name(%s), Message(%s)%n", userID, userName, message);

        try {
            client.execute(SendMessage.builder()
                    .chatId(chatId)
                    .text(chat.chat(message))
                    .build());
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }
}
