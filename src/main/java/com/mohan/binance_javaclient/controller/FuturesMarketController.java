package com.mohan.binance_javaclient.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mohan.binance_javaclient.dto.ADLRspTo;
import com.mohan.binance_javaclient.service.FuturesService;

@RestController
@RequestMapping("api/v1/futures")
public class FuturesMarketController {
	
	FuturesService service;
	
	ADLRspTo adlRspTo;
	
	@Autowired
	FuturesMarketController(FuturesService service,ADLRspTo adlRspTo){
		this.service=service;
		this.adlRspTo=adlRspTo;
	}
	
	
	@GetMapping("test")
	public String testConnection() {
		return "App is up an running";
	}
	
	
	@GetMapping("adlRisk/{symbol}")
	public String getAdlRisk(@PathVariable String symbol) {
		return service.getSymbolAdlRisk(symbol).toString();
	}
	

}
