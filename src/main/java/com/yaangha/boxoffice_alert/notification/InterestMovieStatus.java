package com.yaangha.boxoffice_alert.notification;

import java.time.LocalDate;

public record InterestMovieStatus(
    String movieNm,
    boolean ranked,
    Integer rank,
    Long audiAcc,
    LocalDate lastRankedDt,
    Long lastAudiAcc
) {
    public static InterestMovieStatus ranked(String movieNm, int rank, long audiAcc) {
        return new InterestMovieStatus(movieNm, true, rank, audiAcc, null, null);
    }

    public static InterestMovieStatus outOfRank(String movieNm, LocalDate lastRankedDt, long lastAudiAcc) {
        return new InterestMovieStatus(movieNm, false, null, null, lastRankedDt, lastAudiAcc);
    }
}
