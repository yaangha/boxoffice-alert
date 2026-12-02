package com.yaangha.boxoffice_alert.notification;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 알림 발송 이력.
 * (userId, targetDt, type) 조합은 하나만 존재해야 하며, 이를 기준으로 중복 발송을 막는다.
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA 도입 시 필요
public class NotificationHistory {

    private Long id;
    private Long userId;
    private LocalDate targetDt;        // 알림 내용의 기준일 (발송일이 아님)
    private NotificationType type;
    private NotificationStatus status;
    private String message;            // 실제 발송한 본문, 확인용 기록
    private LocalDateTime sentAt;

    public NotificationHistory(Long userId, LocalDate targetDt, NotificationType type,
                               NotificationStatus status, String message) {
        this.userId = userId;
        this.targetDt = targetDt;
        this.type = type;
        this.status = status;
        this.message = message;
        this.sentAt = LocalDateTime.now();
    }
}
