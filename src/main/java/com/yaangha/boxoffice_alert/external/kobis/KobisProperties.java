package com.yaangha.boxoffice_alert.external.kobis;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "kobis")
public record KobisProperties(String baseUrl, String apiKey) {}
