package org.tempuri.xml.hd.quotehotels;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.XmlType;

import org.tempuri.xml.hd.Error;
import org.tempuri.xml.hd.quotehotels.hotel.Hotel;

import java.util.List;

@XmlRootElement(name = "QuoteHotels")
@XmlType(propOrder = {"quoteId", "hotels", "error"})
public class QuoteHotels {

    private String quoteId;
    private List<Hotel> hotels;
    private Error error;
    private RequestQuoteHotels request;
    
    @XmlElement(name = "QuoteId")
    public String getQuoteId() {
        return quoteId;
    }

    public void setQuoteId(String quoteId) {
        this.quoteId = quoteId;
    }

    @XmlElementWrapper(name = "Hotels")
    @XmlElement(name = "Hotel")
    public List<Hotel> getHotels() {
        return hotels;
    }

    public void setHotels(List<Hotel> hotels) {
        this.hotels = hotels;
    }
    
    @XmlElement(name = "Error")
    public Error getError() {
		return error;
	}

	public void setError(Error error) {
		this.error = error;
	}

	@XmlTransient
	public RequestQuoteHotels getRequest() {
		return request;
	}

	public void setRequest(RequestQuoteHotels request) {
		this.request = request;
	}

	@Override
	public String toString() {
		return "QuoteHotels [ quoteId=" + quoteId + ", hotels=" + hotels + "]";
	}
    
    
}
