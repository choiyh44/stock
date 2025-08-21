package com.hwinc.stock.api.service;

import com.hwinc.stock.api.config.StockServerProperties;
import com.hwinc.stock.api.dto.DailyQuote;
import com.hwinc.stock.api.dto.DailyQuoteResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;

@Slf4j
@Service
@RequiredArgsConstructor
public class StockApiService {
    private final RestClient restClient;
    private final StockServerProperties stockServerProperties;

    private static final String FUNCTION_GLOBAL_QUOTE = "GLOBAL_QUOTE";

    // 예시: QQQ의 GLOBAL_QUOTE를 조회하고 결과를 로그로 출력
    public DailyQuote dailyQuote(String symbol) {
        DailyQuoteResponse response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/query")
                        .queryParam("function", FUNCTION_GLOBAL_QUOTE)
                        .queryParam("symbol", symbol)
                        .queryParam("apikey", stockServerProperties.getApiKey())
                        .build())
                .retrieve()
                .body(DailyQuoteResponse.class);

        // 응답 파싱(필요한 항목만 발췌)
        DailyQuote dailyQuote = response != null ? response.getGlobalQuote() : null;

        if (dailyQuote == null || dailyQuote.getSymbol() == null) {
            log.warn("AlphaVantage Global Quote 응답이 비어있거나 제한(Throttle) 되었을 수 있습니다. response={}", response);
            return null;
        }

        // 오늘 날짜로 거래일 설정
        dailyQuote.setTradeDate(LocalDate.now());
        log.debug("dailyQuote API result: {}", dailyQuote);
        return dailyQuote;
    }

}
