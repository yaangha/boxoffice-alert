package com.yaangha.boxoffice_alert.boxoffice;

import java.time.LocalDate;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 영진위 일별 박스오피스 응답(Top 10)을 그대로 저장한 것.
 * 관심 영화 여부와 관계없이 모든 순위를 저장하며, 수집 성공한 날만 존재한다.
 * 관심 영화가 해당 기준일에 여기 없으면 '순위권 외'로 본다.
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA 도입 시 필요
public class DailyBoxOffice {

    private Long id;
    private LocalDate targetDt;
    private int rank;
    private String movieCd;
    private String movieNm;
    private long audiCnt;   // 일일 관객수
    private long audiAcc;   // 누적 관객수

    public DailyBoxOffice(LocalDate targetDt, int rank, String movieCd, String movieNm,
                          long audiCnt, long audiAcc) {
        this.targetDt = targetDt;
        this.rank = rank;
        this.movieCd = movieCd;
        this.movieNm = movieNm;
        this.audiCnt = audiCnt;
        this.audiAcc = audiAcc;
    }
}
