package com.yaangha.boxoffice_alert.boxoffice;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * 기준일별 박스오피스 수집 결과.
 * 수집 실패(FAILED)와 관심 영화의 순위권 외를 구분하는 데 쓴다.
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA 도입 시 필요
public class BatchRun {

    private Long id;
    private LocalDate targetDt;     // 조회 기준일 (전일)
    private BatchStatus status;
    private String errorMessage;    // 실패 사유, 성공이면 null
    private LocalDateTime startedAt;
    private LocalDateTime finishedAt;

    /**
     * 수집을 시작한다. status가 비어 있으므로 success() 또는 fail() 호출 후 저장해야 한다.
     */
    public static BatchRun start(LocalDate targetDt) {
        BatchRun run = new BatchRun();
        run.targetDt = targetDt;
        run.startedAt = LocalDateTime.now();
        return run;
    }

    public void success() {
        this.status = BatchStatus.SUCCESS;
        this.finishedAt = LocalDateTime.now();
    }

    /**
     * API 호출 실패, 타임아웃, 파싱 오류, 빈 목록 응답일 때 호출한다.
     */
    public void fail(String errorMessage) {
        this.status = BatchStatus.FAILED;
        this.errorMessage = errorMessage;
        this.finishedAt = LocalDateTime.now();
    }
}
