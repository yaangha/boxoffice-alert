package com.yaangha.boxoffice_alert.user;

import java.time.LocalDateTime;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 알림을 받는 사용자. 현재는 1명만 사용하지만 다중 사용자 확장을 대비해 둔다.
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA 도입 시 필요
public class AppUser {

    private Long id;
    private String name;
    private String discordWebhookUrl; // 외부에 노출되면 안 되는 값
    private LocalDateTime createdAt;

    public AppUser(String name, String discordWebhookUrl) {
        this.name = name;
        this.discordWebhookUrl = discordWebhookUrl;
        this.createdAt = LocalDateTime.now();
    }
}
