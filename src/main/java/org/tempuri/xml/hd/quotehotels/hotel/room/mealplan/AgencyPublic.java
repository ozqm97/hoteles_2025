package org.tempuri.xml.hd.quotehotels.hotel.room.mealplan;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = {"agencyPublic","grossAgencyPublic"})
public class AgencyPublic {

    private double agencyPublic;
    private double grossAgencyPublic;

    @XmlElement(name = "AgencyPublic")
    public double getAgencyPublic() {
        return agencyPublic;
    }

    public void setAgencyPublic(double agencyPublic) {
        this.agencyPublic = agencyPublic;
    }

    @XmlElement(name = "GrossAgencyPublic")
    public double getGrossAgencyPublic() {
        return grossAgencyPublic;
    }

    public void setGrossAgencyPublic(double grossAgencyPublic) {
        this.grossAgencyPublic = grossAgencyPublic;
    }
}