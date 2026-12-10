package com.yaangha.boxoffice_alert.notification;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Component;

import com.yaangha.boxoffice_alert.boxoffice.DailyBoxOffice;

@Component
public class NotificationMessageBuilder {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("M/d");

    private String formatCount(long count) {
        return String.format("%,d명", count);
    }

    public String buildBoxOfficeMessage(LocalDate targetDt, List<DailyBoxOffice> top5) {
        StringBuilder sb = new StringBuilder();
        sb.append("🎬 **박스오피스 TOP 5** (").append(targetDt.format(DATE_FORMAT)).append(" 기준)\n");
        for (DailyBoxOffice movie : top5) {
            sb.append(movie.getRank()).append("위 ")
                .append(movie.getMovieNm())
                .append(" | 누적 ")
                .append(formatCount(movie.getAudiAcc()))
                .append("\n");
        }

        return sb.toString();
    }

    public String buildInterestMovieMessage(LocalDate targetDt, List<InterestMovieStatus> statuses) {
        StringBuilder sb = new StringBuilder();
        sb.append("🍿 **관심 영화 현황** (").append(targetDt.format(DATE_FORMAT)).append(" 기준)\n");
        for (InterestMovieStatus status : statuses) {
            if (status.ranked()) {
                sb.append(String.format("• %s — %d위 | 누적 %s\n", status.movieNm(), status.rank(), formatCount(status.audiAcc())));
            } else {
                sb.append(String.format("• %s — 순위권 외 (마지막 집계 %s, 누적 %s)\n", status.movieNm(), status.lastRankedDt().format(DATE_FORMAT), formatCount(status.lastAudiAcc())));
            }
        }

        return sb.toString();
    }

    public String buildFetchFailedMessage(LocalDate targetDt) {
        return "⚠️ " + targetDt.format(DATE_FORMAT) + " 박스오피스 데이터를 가져오지 못했어요. 영진위 API 상태를 확인해 주세요.";
    }
}
