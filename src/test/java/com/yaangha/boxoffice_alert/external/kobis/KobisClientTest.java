package com.yaangha.boxoffice_alert.external.kobis;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * 실제 영진위 서버를 호출해 응답을 눈으로 확인하는 테스트.
 * 인터넷 연결과 application-local.properties의 API 키가 필요하다.
 * 확인이 끝나면 @Disabled를 붙여 평소 테스트 실행에서 제외할 것.
 */
@SpringBootTest
class KobisClientTest {

    @Autowired
    KobisClient kobisClient;

    @Test
    void 어제_일별_박스오피스를_조회한다() {
        LocalDate yesterday = LocalDate.now().minusDays(1);

        List<DailyBoxOfficeResponse.Item> items = kobisClient.getDailyBoxOffice(yesterday);

        System.out.println("=== " + yesterday + " 박스오피스 ===");
        items.forEach(System.out::println);

        assertThat(items).hasSize(10);
        assertThat(items.get(0).rank()).isEqualTo("1");
        assertThat(items.get(0).movieNm()).isNotBlank();
        assertThat(items.get(0).audiAcc()).isNotBlank();
    }
}
