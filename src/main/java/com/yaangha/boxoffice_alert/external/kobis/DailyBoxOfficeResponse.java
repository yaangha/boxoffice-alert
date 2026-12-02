package com.yaangha.boxoffice_alert.external.kobis;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.yaangha.boxoffice_alert.boxoffice.DailyBoxOffice;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DailyBoxOfficeResponse(BoxOfficeResult boxOfficeResult) {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record BoxOfficeResult(List<Item> dailyBoxOfficeList) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Item(
        String rank,
        String movieCd,
        String movieNm,
        String audiCnt,
        String audiAcc
    ) {

        public DailyBoxOffice toEntity(LocalDate targetDt) {
            return new DailyBoxOffice(
                targetDt, 
                Integer.parseInt(rank), 
                movieCd, 
                movieNm, 
                Long.parseLong(audiCnt), 
                Long.parseLong(audiAcc)
            );
        }
    }
}
