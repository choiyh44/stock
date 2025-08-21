package com.hwinc.stock.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;
import org.apache.ibatis.type.Alias;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@ToString
@Builder(toBuilder = true)
@NoArgsConstructor
@AllArgsConstructor
@Alias( "DailyQuote")
@JsonIgnoreProperties(ignoreUnknown = true)
public class DailyQuote {
    // PK 구성
    private LocalDate tradeDate;
    // "01. symbol"
    @JsonProperty("01. symbol")
    private String symbol;

    // 시세 데이터
    // "02. open"
    @JsonProperty("02. open")
    private BigDecimal open;

    // "03. high"
    @JsonProperty("03. high")
    private BigDecimal high;

    // "04. low"
    @JsonProperty("04. low")
    private BigDecimal low;

    // "05. price"
    @JsonProperty("05. price")
    private BigDecimal price;

    // "06. volume"
    @JsonProperty("06. volume")
    private Long volume;

    // 추가 정보
    // "07. latest trading day"
    @JsonProperty("07. latest trading day")
    private LocalDate latestTradingDay;

    // "08. previous close"
    @JsonProperty("08. previous close")
    private BigDecimal previousClose;

    // "09. change"
    @JsonProperty("09. change")
    private BigDecimal change;

    // "10. change percent"
    @JsonProperty("10. change percent")
    private String changePercent;
}
