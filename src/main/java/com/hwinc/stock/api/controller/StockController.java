package com.hwinc.stock.api.controller;

import com.hwinc.stock.api.dto.DailyQuote;
import com.hwinc.stock.api.service.DailyQuoteService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping( "/api/v1/stock")
public class StockController {
    private final DailyQuoteService dailyQuoteService;

    @GetMapping( "/dailyQuote/syncAll")
    public List<DailyQuote> syncDailyQuote() {
        return dailyQuoteService.syncAllDailyQuote();
    }

    @GetMapping( "/dailyQuote/sync")
    public DailyQuote syncDailyQuote(@RequestParam String symbol) {
        log.info("sync: symbol={}", symbol);
        return dailyQuoteService.syncDailyQuote(symbol);
    }
}
