package com.yaangha.boxoffice_alert.movie;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 사용자가 등록한 관심 영화.
 * 순위권(Top 10)에 처음 진입한 날부터 관심 영화 알림 대상이 된다.
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA 도입 시 필요
public class InterestMovie {

    private Long id;
    private Long userId;
    private String movieCd;           // 영진위 영화코드
    private String movieNm;
    private LocalDate openDt;         // 개봉일, 검색 결과에 없으면 null
    private LocalDate firstRankedDt;  // 순위권 최초 진입일, null이면 진입 대기
    private LocalDateTime createdAt;

    public InterestMovie(Long userId, String movieCd, String movieNm, LocalDate openDt) {
        this.userId = userId;
        this.movieCd = movieCd;
        this.movieNm = movieNm;
        this.openDt = openDt;
        this.createdAt = LocalDateTime.now();
    }

    /**
     * 순위권 최초 진입일을 기록한다. 이미 기록돼 있으면 바꾸지 않는다.
     */
    public void markFirstRanked(LocalDate targetDt) {
        if (this.firstRankedDt == null) {
            this.firstRankedDt = targetDt;
        }
    }

    /**
     * 한 번이라도 순위권에 들어온 적 있으면 true. 관심 영화 알림 대상 여부 판단에 쓴다.
     */
    public boolean hasEnteredRank() {
        return this.firstRankedDt != null;
    }
}
