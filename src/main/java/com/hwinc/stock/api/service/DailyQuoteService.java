package com.hwinc.stock.api.service;

import com.hwinc.stock.api.dto.DailyQuote;
import com.hwinc.stock.api.dto.Stock;
import com.hwinc.stock.api.repository.DailyQuoteMapper;
import com.hwinc.stock.api.repository.StockTradeMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DailyQuoteService {
    private final StockApiService stockApiService;
    private final DailyQuoteMapper dailyQuoteMapper;
    private final StockTradeMapper stockTradeMapper;

    public DailyQuote syncDailyQuote(String symbol) {
        DailyQuote dailyQuote = stockApiService.dailyQuote(symbol);
        if (dailyQuote != null) {
            dailyQuoteMapper.upsert(dailyQuote);
        }
        return dailyQuote;
    }

    public List<DailyQuote> syncAllDailyQuote() {
        List<DailyQuote> dailyQuoteList = new ArrayList<>();

        List<Stock> stockList = stockTradeMapper.findAllStockTradeSymbolDistinct();
        if (stockList != null) {
            DailyQuote dailyQuote;
            for (Stock stock : stockList) {
                dailyQuote = syncDailyQuote(stock.getSymbol());
                if (dailyQuote != null) {
                    dailyQuoteList.add(dailyQuote);
                }
            }
        }
        return dailyQuoteList;

    }
}