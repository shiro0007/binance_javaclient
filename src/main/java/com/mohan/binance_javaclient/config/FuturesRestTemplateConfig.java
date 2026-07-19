package com.mohan.binance_javaclient.config;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.restclient.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class FuturesRestTemplateConfig {
	
	@Value("${binance.futures.endpoint}")
	private String baseUrl;
	
	@Bean
	public RestTemplate restTemplate(RestTemplateBuilder builder) {
		return builder
				.rootUri(baseUrl)
				.connectTimeout(Duration.ofSeconds(5))
				.readTimeout(Duration.ofSeconds(10))
				.build();
	}
}
