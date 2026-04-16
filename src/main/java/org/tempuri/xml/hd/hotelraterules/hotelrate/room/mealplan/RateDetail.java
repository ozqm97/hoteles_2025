package org.tempuri.xml.hd.hotelraterules.hotelrate.room.mealplan;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "id", "agencyPublic", "available", "averageGrossNormal", "averageGrossTotal", "averageNormal",
		"averageTotal", "cancellationPolicy", "dutyAmount", "grossNormal", "grossTotal", "normal", "paxCount",
		"rateKey", "roomCount", "total" })
public class RateDetail {
	private String id;
	private AgencyPublic agencyPublic;
	private Available available;
	private Double averageGrossNormal;
	private Double averageGrossTotal;
	private Double averageNormal;
	private Double averageTotal;
	private CancellationPolicy cancellationPolicy;
	private Double dutyAmount;
	private Double grossNormal;
	private Double grossTotal;
	private Double normal;
	private String paxCount;
	private String rateKey;
	private int roomCount;
	private Double total;
	
	@XmlElement(name = "Id")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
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

	@XmlElement(name = "CacellationPolity")
	public CancellationPolicy getCancellationPolicy() {
		return cancellationPolicy;
	}

	public void setCancellationPolicy(CancellationPolicy cancellationPolicy) {
		this.cancellationPolicy = cancellationPolicy;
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

	@XmlElement(name = "RoomCount")
	public int getRoomCount() {
		return roomCount;
	}

	public void setRoomCount(int roomCount) {
		this.roomCount = roomCount;
	}

	@XmlElement(name = "Total")
	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	@Override
	public String toString() {
		return "RateDetail [id=" + id + ", agencyPublic=" + agencyPublic + ", available=" + available
				+ ", averageGrossNormal=" + averageGrossNormal + ", averageGrossTotal=" + averageGrossTotal
				+ ", averageNormal=" + averageNormal + ", averageTotal=" + averageTotal + ", cancellationPolicy="
				+ cancellationPolicy + ", dutyAmount=" + dutyAmount + ", grossNormal=" + grossNormal + ", grossTotal="
				+ grossTotal + ", normal=" + normal + ", paxCount=" + paxCount + ", rateKey=" + rateKey + ", roomCount="
				+ roomCount + ", total=" + total + "]";
	}

}
