package com.yaangha.boxoffice_alert;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.yaangha.boxoffice_alert.external.discord.DiscordClient;
import com.yaangha.boxoffice_alert.external.kobis.DailyBoxOfficeResponse;
import com.yaangha.boxoffice_alert.external.kobis.KobisClient;

/**
 * 영진위 → 디스코드 연결을 눈으로 확인하는 맛보기 테스트.
 * 실제 영진위 API와 디스코드 채널을 호출하므로 실행할 때마다 채널에 메시지가 간다.
 * 메시지 모양이 정해지면 @Disabled를 붙이고, 메시지 만드는 부분은 NotificationMessageBuilder로 옮길 것.
 */
@SpringBootTest
class BoxOfficeToDiscordTest {

    @Autowired
    KobisClient kobisClient;

    @Autowired
    DiscordClient discordClient;

    @Test
    void 어제_박스오피스_1에서5위를_디스코드로_보낸다() {
        LocalDate yesterday = LocalDate.now().minusDays(1);

        // 1. 영진위에서 어제 Top 10 받기
        List<DailyBoxOfficeResponse.Item> items = kobisClient.getDailyBoxOffice(yesterday);

        // 2. 1~5위로 메시지 만들기 (응답이 5개보다 적어도 에러가 나지 않게 Math.min 사용)
        StringBuilder sb = new StringBuilder();
        sb.append("🎬 **박스오피스 TOP 5** (").append(yesterday).append(" 기준)\n");
        for (DailyBoxOfficeResponse.Item item : items.subList(0, Math.min(5, items.size()))) {
            sb.append(item.rank()).append("위  ")
              .append(item.movieNm()).append("  |  누적 ")
              .append(String.format("%,d", Long.parseLong(item.audiAcc()))).append("명\n");
        }

        // 3. 디스코드로 보내기
        discordClient.send(sb.toString());
    }
}
