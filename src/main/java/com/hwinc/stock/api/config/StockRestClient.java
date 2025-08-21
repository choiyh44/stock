package com.hwinc.stock.api.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@RequiredArgsConstructor
public class StockRestClient {
    private final StockServerProperties stockServerProperties;

    @Bean
    public RestClient restClient() {
        RestClient restClient = RestClient.builder()
                .baseUrl(stockServerProperties.getBaseUrl())
                .build();

        return restClient;
    }
}
