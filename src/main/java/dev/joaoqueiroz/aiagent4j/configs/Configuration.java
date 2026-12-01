package dev.joaoqueiroz.aiagent4j.configs;

import dev.joaoqueiroz.aiagent4j.constants.EnvConstants;

public final class Configuration {

    public static String getOpenAIKey() {
        return System.getenv(EnvConstants.ENV_OPENAI_API_KEY);
    }

    public static String getGreetings() {
        return System.getenv(EnvConstants.ENV_GREETING_MESSAGE);
    }

    public static String getTelegramToken() {
        return System.getenv(EnvConstants.ENV_TELEGRAM_API_KEY);
    }

}
