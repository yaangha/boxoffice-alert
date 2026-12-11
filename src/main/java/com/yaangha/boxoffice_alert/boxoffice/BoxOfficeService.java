package com.yaangha.boxoffice_alert.boxoffice;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.yaangha.boxoffice_alert.external.discord.DiscordClient;
import com.yaangha.boxoffice_alert.external.kobis.DailyBoxOfficeResponse.Item;
import com.yaangha.boxoffice_alert.external.kobis.KobisClient;
import com.yaangha.boxoffice_alert.notification.NotificationMessageBuilder;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service 
@RequiredArgsConstructor 
@Slf4j 
public class BoxOfficeService {

    private final KobisClient kobisClient;
    private final NotificationMessageBuilder builder;
    private final DiscordClient discordClient;

    public void sendDailyTop5(LocalDate targetDt) {
        try {
            List<Item> list = kobisClient.getDailyBoxOffice(targetDt);
            
            if (list == null || list.isEmpty()) {
                throw new IllegalStateException("박스오피스 데이터 없음");
            }

            List<DailyBoxOffice> top5 = list.stream()
                .limit(5)
                .map(item -> item.toEntity(targetDt))
                .toList();
    
            String message = builder.buildBoxOfficeMessage(targetDt, top5);
            discordClient.send(message);    
        } catch (Exception e) {
            log.error("박스오피스 알림 실패 targetDt={}, reason={}", targetDt, e.getClass().getSimpleName());
        
            try {
                discordClient.send(builder.buildFetchFailedMessage(targetDt));
            } catch (Exception sendError) {
                log.error("실패 안내 발송도 실패 targetDt={}, reason={}", targetDt, sendError.getClass().getSimpleName());
            }
        }
    }
}
