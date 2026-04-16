package org.tempuri.xml.hd.hotelraterules.hotelrate.room.mealplan;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = {"agencyPublic", "grossAgencyPublic"})
public class AgencyPublic {
	
	private Double agencyPublic;
	private Double grossAgencyPublic;

	@XmlElement(name = "AgencyPublic")
	public Double getAgencyPublic() {
		return agencyPublic;
	}

	public void setAgencyPublic(Double agencyPublic) {
		this.agencyPublic = agencyPublic;
	}

	@XmlElement(name = "GrossAgencyPublic")
	public Double getGrossAgencyPublic() {
		return grossAgencyPublic;
	}

	public void setGrossAgencyPublic(Double grossAgencyPublic) {
		this.grossAgencyPublic = grossAgencyPublic;
	}

	@Override
	public String toString() {
		return "AgencyPublic [agencyPublic=" + agencyPublic + ", grossAgencyPublic=" + grossAgencyPublic + "]";
	}

}
