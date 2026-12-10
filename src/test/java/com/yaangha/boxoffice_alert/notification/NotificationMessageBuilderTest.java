package com.yaangha.boxoffice_alert.notification;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

import com.yaangha.boxoffice_alert.boxoffice.DailyBoxOffice;

/**
 * 메시지 빌더 단위 테스트. 스프링, 저장소, 외부 API 없이 문자열 결과만 확인한다.
 * 문구나 이모지를 바꿔도 깨지지 않도록 핵심 값만 contains로 확인한다.
 */
class NotificationMessageBuilderTest {

    NotificationMessageBuilder builder = new NotificationMessageBuilder();
    LocalDate targetDt = LocalDate.of(2026, 12, 8);

    private DailyBoxOffice boxOffice(int rank, String movieNm, long audiAcc) {
        return new DailyBoxOffice(targetDt, rank, "MOVIE" + rank, movieNm, 10_000L, audiAcc);
    }

    // ===== 박스오피스 메시지 =====

    @Test
    void 박스오피스_제목에_기준일이_들어간다() {
        String message = builder.buildBoxOfficeMessage(targetDt, List.of(boxOffice(1, "영화A", 1_234_567L)));
        System.out.println(message);

        assertThat(message.lines().findFirst().orElseThrow()).contains("12/8");
    }

    @Test
    void 박스오피스_1위부터_5위까지_순서대로_한_줄씩_나온다() {
        List<DailyBoxOffice> top5 = List.of(
                boxOffice(1, "영화A", 5_000_000L),
                boxOffice(2, "영화B", 4_000_000L),
                boxOffice(3, "영화C", 3_000_000L),
                boxOffice(4, "영화D", 2_000_000L),
                boxOffice(5, "영화E", 1_000_000L)
        );

        String message = builder.buildBoxOfficeMessage(targetDt, top5);
        System.out.println(message);

        // 제목 1줄 + 영화 5줄
        assertThat(message.lines().count()).isEqualTo(6);
        assertThat(message.indexOf("영화A")).isLessThan(message.indexOf("영화B"));
        assertThat(message.indexOf("영화D")).isLessThan(message.indexOf("영화E"));
    }

    @Test
    void 박스오피스_누적관객수에_쉼표가_찍힌다() {
        String message = builder.buildBoxOfficeMessage(targetDt, List.of(boxOffice(1, "영화A", 1_234_567L)));

        assertThat(message).contains("1,234,567명");
    }

    @Test
    void 박스오피스_영화가_5개보다_적어도_에러없이_나온다() {
        List<DailyBoxOffice> top2 = List.of(
                boxOffice(1, "영화A", 2_000_000L),
                boxOffice(2, "영화B", 1_000_000L)
        );

        String message = builder.buildBoxOfficeMessage(targetDt, top2);

        assertThat(message.lines().count()).isEqualTo(3);
    }

    // ===== 관심 영화 메시지 =====

    @Test
    void 관심영화_순위권이면_순위와_누적관객수가_나온다() {
        List<InterestMovieStatus> statuses = List.of(
                InterestMovieStatus.ranked("영화A", 3, 1_234_567L)
        );

        String message = builder.buildInterestMovieMessage(targetDt, statuses);
        System.out.println(message);

        assertThat(message).contains("영화A");
        assertThat(message).contains("3위");
        assertThat(message).contains("1,234,567명");
    }

    @Test
    void 관심영화_순위권외면_마지막_집계일과_누적관객수가_나온다() {
        List<InterestMovieStatus> statuses = List.of(
                InterestMovieStatus.outOfRank("영화B", LocalDate.of(2026, 12, 5), 987_654L)
        );

        String message = builder.buildInterestMovieMessage(targetDt, statuses);
        System.out.println(message);

        assertThat(message).contains("영화B");
        assertThat(message).contains("순위권 외");
        assertThat(message).contains("12/5");
        assertThat(message).contains("987,654명");
    }

    @Test
    void 관심영화_순위권과_순위권외가_섞여도_영화마다_한_줄씩_나온다() {
        List<InterestMovieStatus> statuses = List.of(
                InterestMovieStatus.ranked("영화A", 3, 1_234_567L),
                InterestMovieStatus.outOfRank("영화B", LocalDate.of(2026, 12, 5), 987_654L)
        );

        String message = builder.buildInterestMovieMessage(targetDt, statuses);
        System.out.println(message);

        // 제목 1줄 + 영화 2줄
        assertThat(message.lines().count()).isEqualTo(3);
    }

    @Test
    void 관심영화_메시지에_포맷_자리표시자가_남아있지_않다() {
        List<InterestMovieStatus> statuses = List.of(
                InterestMovieStatus.ranked("영화A", 3, 1_234_567L),
                InterestMovieStatus.outOfRank("영화B", LocalDate.of(2026, 12, 5), 987_654L)
        );

        String message = builder.buildInterestMovieMessage(targetDt, statuses);

        assertThat(message).doesNotContain("{").doesNotContain("%");
    }

    // ===== 수집 실패 메시지 =====

    @Test
    void 수집실패_안내에_기준일이_들어간다() {
        String message = builder.buildFetchFailedMessage(targetDt);
        System.out.println(message);

        assertThat(message).contains("12/8");
    }
}
