/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.contravel.data.app;

import java.io.Serializable;
import java.math.BigDecimal;

import com.contravel.utils.BasicFunctions;

/**
 *
 * @author Gaby
 */
public class CataReserva implements Serializable
{

    private String id = " ";
    private String checkIn = " ";
    private String checkInWeekDay = " ";
    private String checkOut = " ";
    private String checkOutWeekDay = " ";
    private String totalNights = " ";
    private String availStatus = " ";
    private String estado = " ";
    private String totalPrice = " ";
    private BigDecimal totalPricePesos = new BigDecimal("0.0");
    private String supplements = " ";
    private String currency = " ";
    private boolean formtatDecimal = true;

    /**
     *
     * @return
     */
    public String getEstado()
    {
        return estado;
    }

    /**
     *
     * @param estado
     */
    public void setEstado(String estado)
    {
        this.estado = estado;
    }

    /**
     * 
     * @return
     */
    public String getAvailStatus()
    {
        return availStatus;
    }

    /**
     *
     * @param availStatus
     */
    public void setAvailStatus(String availStatus)
    {
        this.availStatus = availStatus;
        //"A" para disponible
        //"R" para en peticion
        //campo que indica que uno o varios dias esta en peticion y el resto disponible. Con la llamada GetRoomDetails
        if (this.availStatus.compareTo("A") == 0) {
            this.estado = "DISPONIBLE";
        } else if (this.availStatus.compareTo("R") == 0) {
            this.estado = "POR PETICION";
        } else if (this.availStatus.compareTo("X") == 0) {
            this.estado = "MIXTO";
        }
    }

    /**
     *
     * @return
     */
    public String getCheckIn()
    {
        return checkIn;
    }

    /**
     *
     * @param checkIn
     */
    public void setCheckIn(String checkIn)
    {
        this.checkIn = checkIn;
    }

    /**
     *
     * @return
     */
    public String getCheckInWeekDay()
    {
        return checkInWeekDay;
    }

    /**
     *
     * @param checkInWeekDay
     */
    public void setCheckInWeekDay(String checkInWeekDay)
    {
        this.checkInWeekDay = checkInWeekDay;
    }

    /**
     *
     * @return
     */
    public String getCheckOut()
    {
        return checkOut;
    }

    /**
     *
     * @param checkOut
     */
    public void setCheckOut(String checkOut)
    {
        this.checkOut = checkOut;
    }

    /**
     *
     * @return
     */
    public String getCheckOutWeekDay()
    {
        return checkOutWeekDay;
    }

    /**
     *
     * @param checkOutWeekDay
     */
    public void setCheckOutWeekDay(String checkOutWeekDay)
    {
        this.checkOutWeekDay = checkOutWeekDay;
    }

    /**
     *
     * @return
     */
    public String getCurrency()
    {
        return currency;
    }

    /**
     *
     * @param currency
     */
    public void setCurrency(String currency)
    {
        this.currency = currency;
    }

    /**
     *
     * @return
     */
    public String getId()
    {
        return id;
    }

    /**
     *
     * @param id
     */
    public void setId(String id)
    {
        this.id = id;
    }

    /**
     *
     * @return
     */
    public String getSupplements()
    {
        return supplements;
    }

    /**
     *
     * @param supplements
     */
    public void setSupplements(String supplements)
    {
        this.supplements = supplements;
    }

    /**
     *
     * @return
     */
    public String getTotalNights()
    {
        return totalNights;
    }

    /**
     *
     * @param totalNights
     */
    public void setTotalNights(String totalNights)
    {
        this.totalNights = totalNights;
    }

    /**
     *
     * @return
     */
    public String getTotalPrice()
    {

        String totPrice = totalPrice;
//        int tam = totalPrice.indexOf(",");
//        if (tam >= 0) {
//            if (totPrice.substring(tam, totPrice.length()).length() <= 3) {
//                totPrice = totPrice.replaceAll(",", ":");
//                totPrice = totPrice.replaceAll("\\.","");
//                totPrice = totPrice.replaceAll(":", "\\.");
//            }
//        }
        if(!formtatDecimal){
        	totPrice = BasicFunctions.changeStringDecimalFormat(totPrice);
        }
        return totPrice;
    }

    /**
     *
     * @param totalPrice
     */
    public void setTotalPrice(String totalPrice)
    {
        this.totalPrice = totalPrice;
    }

	public boolean isFormtatDecimal() {
		return formtatDecimal;
	}

	public void setFormtatDecimal(boolean formtatDecimal) {
		this.formtatDecimal = formtatDecimal;
	}

	/**
     *
     * @return
     */
    public BigDecimal getTotalPricePesos()
    {
        return totalPricePesos;
    }

    /**
     * 
     * @param totalPricePesos 
     */
    public void setTotalPricePesos(BigDecimal totalPricePesos)
    {
        this.totalPricePesos = totalPricePesos;
    }
}
