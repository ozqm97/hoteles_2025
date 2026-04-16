package com.contravel.data.app;

public class CountryCounter implements Comparable<CountryCounter> {
	
	private String cve;
	private Integer count = 0;
	
	public CountryCounter() {
	}

	public CountryCounter(String cve, Integer count) {
		super();
		this.cve = cve;
		this.count = count;
	}

	@Override
	public int compareTo(CountryCounter o1) {
		return o1.getCount()-this.getCount();
	}

	public String getCve() {
		return cve;
	}

	public void setCve(String cve) {
		this.cve = cve;
	}

	public Integer getCount() {
		return count;
	}

	public void setCount(Integer count) {
		this.count = count;
	}
}
