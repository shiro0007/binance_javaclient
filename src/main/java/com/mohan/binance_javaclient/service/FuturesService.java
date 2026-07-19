package com.mohan.binance_javaclient.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.mohan.binance_javaclient.dto.ADLRspTo;

@Service
public class FuturesService {

	private RestTemplate restTemplate;

	@Autowired
	public FuturesService(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;
	}

	public ADLRspTo[] getAllAdlRisk(String symbol) {
		ResponseEntity<ADLRspTo[]> entity = restTemplate.getForEntity("/fapi/v1/symbolAdlRisk", ADLRspTo[].class,
				symbol);
		ADLRspTo[] result = entity.getBody();

		for (ADLRspTo to : result) {
			System.out.println(to.toString());
		}

		return result;

	}

	public ADLRspTo getSymbolAdlRisk(String symbol) {
		String url = "/fapi/v1/symbolAdlRisk?symbol=" + symbol;
		ResponseEntity<ADLRspTo> entity = restTemplate.getForEntity(url, ADLRspTo.class);

		ADLRspTo result = entity.getBody();

		return result;
	}

}
