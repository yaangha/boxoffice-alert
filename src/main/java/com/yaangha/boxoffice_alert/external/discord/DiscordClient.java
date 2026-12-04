package com.yaangha.boxoffice_alert.external.discord;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component 
public class DiscordClient {

    private final RestClient restClient;
    private final DiscordProperties properties;

    public DiscordClient(RestClient.Builder builder, DiscordProperties properties) {
        this.restClient = builder.build();
        this.properties = properties;
    }

    public void send(String content) {
        restClient.post()
            .uri(properties.webhookUrl())
            .contentType(MediaType.APPLICATION_JSON)
            .body(new DiscordMessage(content))
            .retrieve()
            .toBodilessEntity();
    }
}
