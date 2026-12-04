package com.yaangha.boxoffice_alert.external.discord;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest 
public class DiscordClientTest {

    @Autowired 
    DiscordClient discordClient;

    @Test 
    void sendMessage() {
        discordClient.send("메시지 발송 테스트");
    }
}
