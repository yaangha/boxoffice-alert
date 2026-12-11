package com.yaangha.boxoffice_alert.scheduler;

import java.time.LocalDate;
import java.time.ZoneId;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.yaangha.boxoffice_alert.boxoffice.BoxOfficeService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j 
@Component 
@RequiredArgsConstructor 
public class DailyAlertScheduler {

    private static final ZoneId KST = ZoneId.of("Asia/Seoul");

    private final BoxOfficeService boxOfficeService;

    @Scheduled(cron = "${alert.cron}", zone = "Asia/Seoul")
    public void sendDailyAlert() {
        LocalDate targetDt = LocalDate.now(KST).minusDays(1);
        log.info("일일 알림 시작 targetDt={}", targetDt);
        boxOfficeService.sendDailyTop5(targetDt);
    }
}
