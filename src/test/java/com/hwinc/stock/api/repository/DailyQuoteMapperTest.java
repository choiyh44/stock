package com.hwinc.stock.api.repository;

import com.hwinc.stock.api.dto.DailyQuote;
import org.apache.ibatis.session.SqlSessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class DailyQuoteMapperTest {

    @Autowired
    private DailyQuoteMapper dailyQuoteMapper;

    @BeforeEach
    void setUp() {
        // 깨끗한 상태 보장: H2는 기본적으로 테스트마다 새로운 인메모리 DB를 사용
        // 테스트 데이터 삽입
        insert("AAPL", LocalDate.of(2024, 1, 1), 100, 110, 95, 105, 1_000_000);
        insert("AAPL", LocalDate.of(2024, 1, 2), 106, 112, 100, 108, 900_000);
        insert("AAPL", LocalDate.of(2024, 1, 5), 108, 115, 107, 114, 800_000);

        insert("MSFT", LocalDate.of(2024, 1, 2), 300, 310, 295, 305, 700_000);
        insert("MSFT", LocalDate.of(2024, 1, 3), 306, 312, 300, 310, 600_000);
    }

    @Test
    @DisplayName("PK 조회: tradeDate + symbol")
    void selectByPk() {
        var date = LocalDate.of(2024, 1, 2);
        var found = dailyQuoteMapper.selectByPk(date, "AAPL");

        assertThat(found).isNotNull();
        assertThat(found.getSymbol()).isEqualTo("AAPL");
        assertThat(found.getTradeDate()).isEqualTo(date);
        assertThat(found.getPrice()).isEqualByComparingTo(new BigDecimal("108"));
    }

    @Test
    @DisplayName("존재 여부 exists")
    void exists() {
        assertThat(dailyQuoteMapper.exists(LocalDate.of(2024, 1, 2), "AAPL")).isTrue();
        assertThat(dailyQuoteMapper.exists(LocalDate.of(2024, 1, 4), "AAPL")).isFalse();
        assertThat(dailyQuoteMapper.exists(LocalDate.of(2024, 1, 2), "UNKNOWN")).isFalse();
    }

    @Test
    @DisplayName("동적 조회: symbol + 날짜 BETWEEN")
    void selectBySymbolAndDateRange_between() {
        List<DailyQuote> list = dailyQuoteMapper.selectBySymbolAndDateRange(
                "AAPL",
                LocalDate.of(2024, 1, 2),
                LocalDate.of(2024, 1, 5)
        );

        assertThat(list).extracting(DailyQuote::getSymbol).containsOnly("AAPL");
        assertThat(list).hasSize(2);
        assertThat(list).isSortedAccordingTo(Comparator.comparing(DailyQuote::getTradeDate));
        assertThat(list.get(0).getTradeDate()).isEqualTo(LocalDate.of(2024, 1, 2));
        assertThat(list.get(1).getTradeDate()).isEqualTo(LocalDate.of(2024, 1, 5));
    }

    @Test
    @DisplayName("동적 조회: symbol만 제공")
    void selectBySymbolAndDateRange_symbolOnly() {
        List<DailyQuote> list = dailyQuoteMapper.selectBySymbolAndDateRange(
                "MSFT",
                null,
                null
        );

        assertThat(list).hasSize(2);
        assertThat(list).extracting(DailyQuote::getSymbol).containsOnly("MSFT");
        assertThat(list).isSortedAccordingTo(Comparator.comparing(DailyQuote::getTradeDate));
    }

    @Test
    @DisplayName("동적 조회: fromDate만 제공 (이상)")
    void selectBySymbolAndDateRange_fromOnly() {
        List<DailyQuote> list = dailyQuoteMapper.selectBySymbolAndDateRange(
                "AAPL",
                LocalDate.of(2024, 1, 2),
                null
        );

        assertThat(list).hasSize(2);
        assertThat(list.get(0).getTradeDate()).isEqualTo(LocalDate.of(2024, 1, 2));
        assertThat(list.get(1).getTradeDate()).isEqualTo(LocalDate.of(2024, 1, 5));
    }

    @Test
    @DisplayName("동적 조회: toDate만 제공 (이하)")
    void selectBySymbolAndDateRange_toOnly() {
        List<DailyQuote> list = dailyQuoteMapper.selectBySymbolAndDateRange(
                "AAPL",
                null,
                LocalDate.of(2024, 1, 2)
        );

        assertThat(list).hasSize(2);
        assertThat(list.get(0).getTradeDate()).isEqualTo(LocalDate.of(2024, 1, 1));
        assertThat(list.get(1).getTradeDate()).isEqualTo(LocalDate.of(2024, 1, 2));
    }

    private void insert(String symbol, LocalDate tradeDate,
                        double open, double high, double low, double price, long volume) {
        DailyQuote q = DailyQuote.builder()
                .symbol(symbol)
                .tradeDate(tradeDate)
                .open(BigDecimal.valueOf(open))
                .high(BigDecimal.valueOf(high))
                .low(BigDecimal.valueOf(low))
                .price(BigDecimal.valueOf(price))
                .volume(volume)
                .latestTradingDay(tradeDate)
                .previousClose(BigDecimal.valueOf(open))
                .change(BigDecimal.valueOf(price - open))
                .changePercent("0.00%")
                .build();
        int affected = dailyQuoteMapper.insert(q);
        assertThat(affected).isEqualTo(1);
    }
}