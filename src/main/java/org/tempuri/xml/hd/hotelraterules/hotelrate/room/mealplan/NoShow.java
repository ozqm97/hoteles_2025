package org.tempuri.xml.hd.hotelraterules.hotelrate.room.mealplan;

public class NoShow {
	private String dateFrom;
	private Double amount;

	public String getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(String dateFrom) {
		this.dateFrom = dateFrom;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "NoShow [dateFrom=" + dateFrom + ", amount=" + amount + "]";
	}

}
