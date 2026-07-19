package com.mohan.binance_javaclient.dto;

import org.springframework.stereotype.Component;

@Component
public class ADLRspTo {
	
	private String symbol;
	private String adlRisk;
	private String requestTimestamp;
	public String getSymbol() {
		return symbol;
	}
	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}
	public String getAdlRisk() {
		return adlRisk;
	}
	public void setAdlRisk(String adlRisk) {
		this.adlRisk = adlRisk;
	}
	public String getRequestTimestamp() {
		return requestTimestamp;
	}
	public void setRequestTimestamp(String requestTimestamp) {
		this.requestTimestamp = requestTimestamp;
	}
	@Override
	public String toString() {
		return "ADLRspTo [symbol=" + symbol + ", adlRisk=" + adlRisk + ", requestTimestamp=" + requestTimestamp + "]";
	}
	
	

}
