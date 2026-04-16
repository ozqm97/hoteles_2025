/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.contravel.data.app;

import java.io.Serializable;

import com.contravel.lang.UserRoleEnum;


public class CataUsuario implements Serializable
{

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String nombre = "";
    private String apellido1 = "";
    private String apellido2 = "";
    private String email = "";
    private UserRoleEnum role = UserRoleEnum.TYPE_USUARIO_AGENCIA;

    /**
     *
     * @return
     */
    public String getApellido1()
    {
        return apellido1;
    }

    /**
     *
     * @param apellido1
     */
    public void setApellido1(String apellido1)
    {
        this.apellido1 = apellido1;
    }

    /**
     *
     * @return
     */
    public String getApellido2()
    {
        return apellido2;
    }

    /**
     *
     * @param apellido2
     */
    public void setApellido2(String apellido2)
    {
        this.apellido2 = apellido2;
    }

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

	public UserRoleEnum getRole() {
		return role;
	}

	public void setRole(UserRoleEnum role) {
		this.role = role;
	}
}
