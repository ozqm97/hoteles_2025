package org.tempuri.xml.hd.quotehotels.hotel.room.mealplan;

import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlType;

import org.tempuri.xml.hd.quotehotels.hotel.room.mealplan.ratedetail.RateDetail;

@XmlType(propOrder = { "id", "name", "agencyPublic", "available", "averageGrossNormal", "averageGrossTotal",
		"averageNormal", "averageTotal", "dutyAmount", "grossNormal", "grossTotal", "normal", "paxCount", "rateKey",
		"roomsCount", "total", "marketId", "contract", "currency", "nightsDetail", "promotions", "rateDetails" })
public class MealPlan {

	private String id;
	private String name;
	private AgencyPublic agencyPublic;
	private AvailableMealPlan available;
	private Double averageGrossNormal;
	private double averageGrossTotal;
	private double averageNormal;
	private double averageTotal;
	private double dutyAmount;
	private double grossNormal;
	private double grossTotal;
	private double normal;
	private String paxCount;
	private String rateKey;
	private int roomsCount;
	private double total;
	private String marketId;
	private int contract;
	private String currency;
	private List<NightlyRate> nightsDetail;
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
	public AvailableMealPlan getAvailable() {
		return available;
	}

	public void setAvailable(AvailableMealPlan available) {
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
	public double getAverageGrossTotal() {
		return averageGrossTotal;
	}

	public void setAverageGrossTotal(double averageGrossTotal) {
		this.averageGrossTotal = averageGrossTotal;
	}

	@XmlElement(name = "AverageNormal")
	public double getAverageNormal() {
		return averageNormal;
	}

	public void setAverageNormal(double averageNormal) {
		this.averageNormal = averageNormal;
	}

	@XmlElement(name = "AverageTotal")
	public double getAverageTotal() {
		return averageTotal;
	}

	public void setAverageTotal(double averageTotal) {
		this.averageTotal = averageTotal;
	}

	@XmlElement(name = "DutyAmount")
	public double getDutyAmount() {
		return dutyAmount;
	}

	public void setDutyAmount(double dutyAmount) {
		this.dutyAmount = dutyAmount;
	}

	@XmlElement(name = "GrossNormal")
	public double getGrossNormal() {
		return grossNormal;
	}

	public void setGrossNormal(double grossNormal) {
		this.grossNormal = grossNormal;
	}

	@XmlElement(name = "GrossTotal")
	public double getGrossTotal() {
		return grossTotal;
	}

	public void setGrossTotal(double grossTotal) {
		this.grossTotal = grossTotal;
	}

	@XmlElement(name = "Normal")
	public double getNormal() {
		return normal;
	}

	public void setNormal(double normal) {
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
	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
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
	public int getContract() {
		return contract;
	}

	public void setContract(int contract) {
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
	public List<NightlyRate> getNightsDetail() {
		return nightsDetail;
	}

	public void setNightsDetail(List<NightlyRate> nightsDetail) {
		this.nightsDetail = nightsDetail;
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
				+ marketId + ", contract=" + contract + ", currency=" + currency + ", nightsDetail=" + nightsDetail
				+ ", promotions=" + promotions + ", rateDetails=" + rateDetails + "]";
	}
	
	

}
