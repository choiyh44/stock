package com.hwinc.stock.api.dto;

import lombok.*;
import org.apache.ibatis.type.Alias;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Alias( "StockTrade")
public class StockTrade {
    private Integer stockTradeId;
    private Integer userId;
    private String symbol;
    private String tradeType;       // bpchar(3)
    private LocalDateTime tradeDate;
    private Integer quantity;
    private BigDecimal unitPrice;
    private BigDecimal totalAmount;
    private String currencyCode;    // bpchar(3), 기본값 'USD'
}