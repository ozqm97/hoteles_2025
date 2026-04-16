/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.contravel.data.app;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Gaby
 */
public class CataCanPol implements Serializable
{

    private String dateBefore = "";
    private String timeBefore = "";
    private String percentageCharged = "";
    private String percentageOf = "";
    private String remarks = "";
    private String mensajeCan = "";
    private String fechaBefore = "";
    private Date fechaLimite;
    private String tipoPago = "";

    /**
     * 
     * @return
     */
    public String getFechaBefore()
    {
        return fechaBefore;
    }

    /**
     *
     * @param fechaBefore
     */
    public void setFechaBefore(String fechaBefore)
    {
        this.fechaBefore = fechaBefore;
    }

    /**
     *
     * @return
     */
    public String getTipoPago()
    {
        return tipoPago;
    }

    /**
     *
     * @param tipoPago
     */
    public void setTipoPago(String tipoPago)
    {
        this.tipoPago = tipoPago;
    }

    /**
     *
     * @return
     */
    public String getMensajeCan()
    {
        return mensajeCan;

    }

    /**
     *
     * @param mensajeCan
     */
    public void setMensajeCan(String mensajeCan)
    {
        this.mensajeCan = mensajeCan;
    }

    /**
     *
     * @return
     */
    public String getDateBefore()
    {
        return dateBefore;
    }

    /**
     *
     * @param dateBefore
     */
    public void setDateBefore(String dateBefore)
    {
        this.dateBefore = dateBefore;
    }

    /**
     *
     * @return
     */
    public String getPercentageCharged()
    {
        return percentageCharged;
    }

    /**
     *
     * @param percentageCharged
     */
    public void setPercentageCharged(String percentageCharged)
    {
        this.percentageCharged = percentageCharged;
    }

    /**
     *
     * @return
     */
    public String getPercentageOf()
    {
        return percentageOf;
    }

    /**
     *
     * @param percentageOf
     */
    public void setPercentageOf(String percentageOf)
    {
        this.percentageOf = percentageOf;
    }

    /**
     *
     * @return
     */
    public String getRemarks()
    {
        return remarks;
    }

    /**
     *
     * @param remarks
     */
    public void setRemarks(String remarks)
    {
        this.remarks = remarks;
    }

    /**
     *
     * @return
     */
    public String getTimeBefore()
    {
        return timeBefore;
    }

    /**
     *
     * @param timeBefore
     */
    public void setTimeBefore(String timeBefore)
    {
        this.timeBefore = timeBefore;
    }

	public Date getFechaLimite() {
		return fechaLimite;
	}

	public void setFechaLimite(Date fechaLimite) {
		this.fechaLimite = fechaLimite;
	}
}
