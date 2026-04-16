package org.tempuri.xml.hd.quotehotels.hotel.room.mealplan.ratedetail;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

import org.tempuri.xml.hd.quotehotels.hotel.room.mealplan.AgencyPublic;
import org.tempuri.xml.hd.quotehotels.hotel.room.mealplan.AvailableMealPlan;
import org.tempuri.xml.hd.quotehotels.hotel.room.mealplan.ratedetail.cancellationpolicy.CancellationPolicy;

@XmlType(propOrder = { "id", "agencyPublic", "available", "averageGrossNormal", "averageGrossTotal", "averageNormal",
		"averageTotal", "cancellationPolicy", "dutyAmount", "grossNormal", "grossTotal", "normal", "paxCount",
		"rateKey", "roomsCount", "total" })
public class RateDetail {
	
	private String id;
	private AgencyPublic agencyPublic;
	private AvailableMealPlan available;
	private double averageGrossNormal;
	private double averageGrossTotal;
	private double averageNormal;
	private double averageTotal;
	private CancellationPolicy cancellationPolicy;
	private double dutyAmount;
	private double grossNormal;
	private double grossTotal;
	private double normal;
	private String paxCount;
	private String rateKey;
	private int roomsCount;
	private double total;
	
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
	public AvailableMealPlan getAvailable() {
		return available;
	}
	public void setAvailable(AvailableMealPlan available) {
		this.available = available;
	}
	
    @XmlElement(name = "AverageGrossNormal")
	public double getAverageGrossNormal() {
		return averageGrossNormal;
	}
	public void setAverageGrossNormal(double averageGrossNormal) {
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
	
    @XmlElement(name = "CancellationPolicy")
	public CancellationPolicy getCancellationPolicy() {
		return cancellationPolicy;
	}
	public void setCancellationPolicy(CancellationPolicy cancellationPolicy) {
		this.cancellationPolicy = cancellationPolicy;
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
	@Override
	public String toString() {
		return "RateDetail [id=" + id + ", agencyPublic=" + agencyPublic + ", available=" + available
				+ ", averageGrossNormal=" + averageGrossNormal + ", averageGrossTotal=" + averageGrossTotal
				+ ", averageNormal=" + averageNormal + ", averageTotal=" + averageTotal + ", cancellationPolicy="
				+ cancellationPolicy + ", dutyAmount=" + dutyAmount + ", grossNormal=" + grossNormal + ", grossTotal="
				+ grossTotal + ", normal=" + normal + ", paxCount=" + paxCount + ", rateKey=" + rateKey
				+ ", roomsCount=" + roomsCount + ", total=" + total + "]";
	}
	
	
	
	
}
