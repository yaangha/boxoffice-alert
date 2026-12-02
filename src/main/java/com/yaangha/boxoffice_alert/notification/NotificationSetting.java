package com.yaangha.boxoffice_alert.notification;

import java.time.LocalDateTime;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 사용자별 알림 설정. 사용자 1명당 1개.
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA 도입 시 필요
public class NotificationSetting {

    private Long id;
    private Long userId;
    private boolean boxOfficeEnabled; // 1~5위 박스오피스 알림 ON/OFF, 기본 ON
    private LocalDateTime updatedAt;

    public NotificationSetting(Long userId) {
        this.userId = userId;
        this.boxOfficeEnabled = true;
        this.updatedAt = LocalDateTime.now();
    }

    public void changeBoxOfficeEnabled(boolean enabled) {
        this.boxOfficeEnabled = enabled;
        this.updatedAt = LocalDateTime.now();
    }
}
