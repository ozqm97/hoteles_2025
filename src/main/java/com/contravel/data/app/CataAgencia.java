/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.contravel.data.app;

import java.io.Serializable;

public class CataAgencia implements Serializable
{

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String email = "";
    private String nombre = "";
    private String referencia = "";
    private boolean accesos;
    private boolean desarrollo;

    /**
     * 
     * @return
     */
    public String getEmail()
    {
        return email;
    }

    /**
     *
     * @param email
     */
    public void setEmail(String email)
    {
        this.email = email;
    }

    /**
     *
     * @return
     */
    public String getNombre()
    {
        return nombre;
    }

    /**
     *
     * @param nombre
     */
    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    /**
     *
     * @return
     */
    public String getReferencia()
    {
        return referencia;
    }

    /**
     *
     * @param referencia
     */
    public void setReferencia(String referencia)
    {
        this.referencia = referencia;
    }

	public boolean isAccesos() {
		return accesos;
	}

	public void setAccesos(boolean accesos) {
		this.accesos = accesos;
	}

	public boolean isDesarrollo() {
		return desarrollo;
	}

	public void setDesarrollo(boolean desarrollo) {
		this.desarrollo = desarrollo;
	}
}
