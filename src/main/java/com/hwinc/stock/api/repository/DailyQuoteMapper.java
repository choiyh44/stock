package com.hwinc.stock.api.repository;

import com.hwinc.stock.api.dto.DailyQuote;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

@Mapper
public interface DailyQuoteMapper {
    // 단건 조회: PK(tradeDate + symbol)
    DailyQuote selectByPk(@Param("tradeDate") LocalDate tradeDate,
                          @Param("symbol") String symbol);

    // 심볼/날짜 조건 동적 조회
    List<DailyQuote> selectBySymbolAndDateRange(@Param("symbol") String symbol,
                                                @Param("fromDate") LocalDate fromDate,
                                                @Param("toDate") LocalDate toDate);

    // 존재 여부
    boolean exists(@Param("tradeDate") LocalDate tradeDate,
                   @Param("symbol") String symbol);

    // 단건 INSERT
    int insert(DailyQuote dailyQuote);

    // 단건 UPSERT
    int upsert(DailyQuote dailyQuote);

    // 배치 UPSERT
    int batchUpsert(@Param("list") List<DailyQuote> quotes);
}
