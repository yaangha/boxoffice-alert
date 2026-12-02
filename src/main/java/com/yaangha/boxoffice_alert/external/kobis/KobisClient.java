package com.yaangha.boxoffice_alert.external.kobis;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.yaangha.boxoffice_alert.external.kobis.DailyBoxOfficeResponse.Item;

@Component
public class KobisClient {

    private final RestClient restClient;
    private final KobisProperties properties;

    public KobisClient(RestClient.Builder builder, KobisProperties properties) {
        this.restClient = builder.baseUrl(properties.baseUrl()).build();
        this.properties = properties;
    }

    public List<Item> getDailyBoxOffice(LocalDate targetDt) {
        DailyBoxOfficeResponse res = restClient.get()
            .uri(uriBuilder -> uriBuilder
                .path("/boxoffice/searchDailyBoxOfficeList.json")
                .queryParam("key", properties.apiKey())
                .queryParam("targetDt", targetDt.format(DateTimeFormatter.BASIC_ISO_DATE))
                .build())
            .retrieve()
            .body(DailyBoxOfficeResponse.class);

        return res.boxOfficeResult().dailyBoxOfficeList();
    }
}
