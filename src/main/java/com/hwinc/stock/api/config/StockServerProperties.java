package com.hwinc.stock.api.config;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "alphavantage")
@Getter
@Setter
@ToString
public class StockServerProperties {
    String apiKey;
    String baseUrl;
}
