package com.hwinc.stock.api.repository;

import com.hwinc.stock.api.dto.Stock;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface StockMapper {

    // SELECT
    Stock findBySymbol(@Param("symbol") String symbol);
    List<Stock> findAll();
    List<Stock> findByStatus(@Param("status") String status);
    long count();

    // INSERT/UPDATE/DELETE
    int insert(Stock stock);
    int insertBatch(@Param("list") List<Stock> stocks);
    int upsert(Stock stock); // PostgreSQL ON CONFLICT 사용
    int update(Stock stock); // 동적 업데이트 (null 필드는 무시)
    int deleteBySymbol(@Param("symbol") String symbol);

}