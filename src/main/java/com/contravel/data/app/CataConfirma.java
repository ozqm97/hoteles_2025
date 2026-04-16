/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.contravel.data.app;

import java.io.Serializable;

import com.contravel.lang.HotelPlataformEnum;

/**
 *
 * @author Gaby
 */
public class CataConfirma implements Serializable
{

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String identificador;
    private String rutaarchivo;
    private String imgHotel;
    private Boolean res;
    private double tipoCambio;
    private HotelPlataformEnum globalizer;
//    private cataMakeRes makeRes = new cataMakeRes();
//    private cataDatosConfirma datosConfirma = new cataDatosConfirma();
    
    //redirecciona a forma de pago
    private boolean redirect = false;
    
    private CataCanPol canPol;
    
    private String link = "";

    /**
     *
     * @return
     */
    public String getLink()
    {
        return link;
    }

    /**
     *
     * @param link
     */
    public void setLink(String link)
    {
        this.link = link;
    }

//    /**
//     *
//     * @return
//     */
//    public cataDatosConfirma getDatosConfirma()
//    {
//        return datosConfirma;
//    }
//
//    /**
//     *
//     * @param datosConfirma
//     */
//    public void setDatosConfirma(cataDatosConfirma datosConfirma)
//    {
//        this.datosConfirma = datosConfirma;
//    }
//
//    /**
//     *
//     * @return
//     */
//    public cataMakeRes getMakeRes()
//    {
//        return makeRes;
//    }
//
//    /**
//     *
//     * @param makeRes
//     */
//    public void setMakeRes(cataMakeRes makeRes)
//    {
//        this.makeRes = makeRes;
//    }

    /**
     * 
     * @return
     */
    public Boolean getRes()
    {
        return res;
    }

    /**
     *
     * @param res
     */
    public void setRes(Boolean res)
    {
        this.res = res;
    }

    /**
     *
     * @return
     */
    public String getIdentificador()
    {
        return identificador;
    }

    /**
     *
     * @param identificador
     */
    public void setIdentificador(String identificador)
    {
        this.identificador = identificador;
    }

    /**
     *
     * @return
     */
    public String getRutaarchivo()
    {
        return rutaarchivo;
    }

    /**
     *
     * @param rutaarchivo
     */
    public void setRutaarchivo(String rutaarchivo)
    {
        this.rutaarchivo = rutaarchivo;
    }

	public CataCanPol getCanPol() {
		return canPol;
	}

	public void setCanPol(CataCanPol canPol) {
		this.canPol = canPol;
	}

	public HotelPlataformEnum getGlobalizer() {
		return globalizer;
	}

	public void setGlobalizer(HotelPlataformEnum globalizer) {
		this.globalizer = globalizer;
	}

	public String getImgHotel() {
		return imgHotel;
	}

	public void setImgHotel(String imgHotel) {
		this.imgHotel = imgHotel;
	}

	public double getTipoCambio() {
		return tipoCambio;
	}

	public void setTipoCambio(double tipoCambio) {
		this.tipoCambio = tipoCambio;
	}

	public boolean isRedirect() {
		return redirect;
	}

	public void setRedirect(boolean redirect) {
		this.redirect = redirect;
	}
}
