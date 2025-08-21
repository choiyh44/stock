package com.hwinc.stock.api.repository;

import com.hwinc.stock.api.dto.Stock;
import com.hwinc.stock.api.dto.StockTrade;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface StockTradeMapper {

    // SELECT
    StockTrade findById(@Param("stockTradeId") Integer stockTradeId);
    List<StockTrade> findAll();
    List<StockTrade> findByUserId(@Param("userId") Integer userId);
    List<StockTrade> findBySymbolAndDateRange(@Param("symbol") String symbol,
                                              @Param("from") LocalDateTime from,
                                              @Param("to") LocalDateTime to);
    long count();

    // INSERT/UPDATE/DELETE
    int insert(StockTrade trade);                 // 생성된 PK를 trade.stockTradeId에 세팅
    int insertBatch(@Param("list") List<StockTrade> trades);
    int update(StockTrade trade);                 // null 필드는 무시(동적 업데이트)
    int deleteById(@Param("stockTradeId") Integer stockTradeId);

    List<Stock> findAllStockTradeSymbolDistinct();

}