package org.tempuri.xml.hd.hotelraterules.hotelrate.room.mealplan;

import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "id", "name", "agencyPublic", "available", "averageGrossNormal", "averageGrossTotal",
		"averageNormal", "averageTotal", "dutyAmount", "grossNormal", "grossTotal", "normal", "paxCount", "rateKey",
		"roomsCount", "total", "marketId", "contract", "currency", "nightsdetail", "promotions", "rateDetails" })
public class MealPlan {
	private String id;
	private String name;
	private AgencyPublic agencyPublic;
	private Available available;
	private Double averageGrossNormal;
	private Double averageGrossTotal;
	private Double averageNormal;
	private Double averageTotal;
	private Double dutyAmount;
	private Double grossNormal;
	private Double grossTotal;
	private Double normal;
	private String paxCount;
	private String rateKey;
	private int roomsCount;
	private Double total;
	private String marketId;
	private String contract;
	private String currency;
	private List<NightlyRate> nightsdetail;
	private List<Promotion> promotions;
	private List<RateDetail> rateDetails;

	@XmlElement(name = "Id")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@XmlElement(name = "Name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@XmlElement(name = "AgencyPublic")
	public AgencyPublic getAgencyPublic() {
		return agencyPublic;
	}

	public void setAgencyPublic(AgencyPublic agencyPublic) {
		this.agencyPublic = agencyPublic;
	}

	@XmlElement(name = "Available")
	public Available getAvailable() {
		return available;
	}

	public void setAvailable(Available available) {
		this.available = available;
	}

	@XmlElement(name = "AverageGrossNormal")
	public Double getAverageGrossNormal() {
		return averageGrossNormal;
	}

	public void setAverageGrossNormal(Double averageGrossNormal) {
		this.averageGrossNormal = averageGrossNormal;
	}

	@XmlElement(name = "AverageGrossTotal")
	public Double getAverageGrossTotal() {
		return averageGrossTotal;
	}

	public void setAverageGrossTotal(Double averageGrossTotal) {
		this.averageGrossTotal = averageGrossTotal;
	}

	@XmlElement(name = "AverageNormal")
	public Double getAverageNormal() {
		return averageNormal;
	}

	public void setAverageNormal(Double averageNormal) {
		this.averageNormal = averageNormal;
	}

	@XmlElement(name = "AverageTotal")
	public Double getAverageTotal() {
		return averageTotal;
	}

	public void setAverageTotal(Double averageTotal) {
		this.averageTotal = averageTotal;
	}

	@XmlElement(name = "DutyAmount")
	public Double getDutyAmount() {
		return dutyAmount;
	}

	public void setDutyAmount(Double dutyAmount) {
		this.dutyAmount = dutyAmount;
	}

	@XmlElement(name = "GrossNormal")
	public Double getGrossNormal() {
		return grossNormal;
	}

	public void setGrossNormal(Double grossNormal) {
		this.grossNormal = grossNormal;
	}

	@XmlElement(name = "GrossTotal")
	public Double getGrossTotal() {
		return grossTotal;
	}

	public void setGrossTotal(Double grossTotal) {
		this.grossTotal = grossTotal;
	}

	@XmlElement(name = "Normal")
	public Double getNormal() {
		return normal;
	}

	public void setNormal(Double normal) {
		this.normal = normal;
	}

	@XmlElement(name = "PaxCount")
	public String getPaxCount() {
		return paxCount;
	}

	public void setPaxCount(String paxCount) {
		this.paxCount = paxCount;
	}

	@XmlElement(name = "RateKey")
	public String getRateKey() {
		return rateKey;
	}

	public void setRateKey(String rateKey) {
		this.rateKey = rateKey;
	}

	@XmlElement(name = "RoomsCount")
	public int getRoomsCount() {
		return roomsCount;
	}

	public void setRoomsCount(int roomsCount) {
		this.roomsCount = roomsCount;
	}

	@XmlElement(name = "Total")
	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	@XmlElement(name = "MarketId")
	public String getMarketId() {
		return marketId;
	}

	public void setMarketId(String marketId) {
		this.marketId = marketId;
	}

	@XmlElement(name = "Contract")
	public String getContract() {
		return contract;
	}

	public void setContract(String contract) {
		this.contract = contract;
	}

	@XmlElement(name = "Currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@XmlElementWrapper(name = "NightsDetail")
	@XmlElement(name = "NightlyRate")
	public List<NightlyRate> getNightsdetail() {
		return nightsdetail;
	}

	public void setNightsdetail(List<NightlyRate> nightsdetail) {
		this.nightsdetail = nightsdetail;
	}

	@XmlElementWrapper(name = "Promotions")
	@XmlElement(name = "Promotion")
	public List<Promotion> getPromotions() {
		return promotions;
	}

	public void setPromotions(List<Promotion> promotions) {
		this.promotions = promotions;
	}

	@XmlElementWrapper(name = "RateDetails")
	@XmlElement(name = "RateDetail")
	public List<RateDetail> getRateDetails() {
		return rateDetails;
	}

	public void setRateDetails(List<RateDetail> rateDetails) {
		this.rateDetails = rateDetails;
	}

	@Override
	public String toString() {
		return "MealPlan [id=" + id + ", name=" + name + ", agencyPublic=" + agencyPublic + ", available=" + available
				+ ", averageGrossNormal=" + averageGrossNormal + ", averageGrossTotal=" + averageGrossTotal
				+ ", averageNormal=" + averageNormal + ", averageTotal=" + averageTotal + ", dutyAmount=" + dutyAmount
				+ ", grossNormal=" + grossNormal + ", grossTotal=" + grossTotal + ", normal=" + normal + ", paxCount="
				+ paxCount + ", rateKey=" + rateKey + ", roomsCount=" + roomsCount + ", total=" + total + ", marketId="
				+ marketId + ", contract=" + contract + ", currency=" + currency + ", nightsdetail=" + nightsdetail
				+ ", promotions=" + promotions + ", rateDetails=" + rateDetails + "]";
	}

}
