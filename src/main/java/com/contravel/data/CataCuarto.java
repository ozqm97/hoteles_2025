/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.contravel.data;

import java.io.Serializable;

/**
 *
 * @author Gaby
 */
public class CataCuarto implements Serializable
{

//    <xs:element name="RoomQuantity" minOccurs="1" maxOccurs="1" >
//            <xs:simpleType>
//                    <xs:restriction base="xs:integer">
//                            <xs:minInclusive value="0"/>
//                            <xs:maxInclusive value="5"/>
//                    </xs:restriction>
//            </xs:simpleType>
//    </xs:element>
//    <xs:element name="NumAdults" type="GetAvailNumberAdults" minOccurs="1" maxOccurs="1"/>
//    <xs:element name="NumChildren" type="GetAvailNumberChildren" minOccurs="0" maxOccurs="1"/>
//    <xs:element name="FirstChildAge" type="GetAvailAccomChildAge" minOccurs="0" maxOccurs="1" />
//    <xs:element name="SecondChildAge" type="GetAvailAccomChildAge" minOccurs="0" maxOccurs="1"/>
//    <xs:element name="ThirdChildAge" type="GetAvailAccomChildAge" minOccurs="0" maxOccurs="1"/>
//    <xs:element name="InclBoardTypeAdults" type="InclBoardType" minOccurs="0" maxOccurs="1"/>
//    <xs:element name="InclBoardTypeChildren" type="InclBoardType" minOccurs="0" maxOccurs="1"/>
    private int adultos = 0;
    private int ninos = 0;
    private Integer[] listaEdades = {};
    private int numCuartos = 0;

    /**
     *
     * @return
     */
    public Integer[] getListaEdades()
    {
        return listaEdades;
    }

    /**
     *
     * @param listaEdades
     */
    public void setListaEdades(Integer[] listaEdades)
    {
        this.listaEdades = listaEdades;
    }

    /**
     *
     * @return
     */
    public int getNinos()
    {
        return ninos;
    }

    /**
     *
     * @param ninos
     */
    public void setNinos(int ninos)
    {
        this.ninos = ninos;
    }

    /**
     *
     * @return
     */
    public int getAdultos()
    {
        return adultos;
    }

    /**
     * 
     * @param adultos
     */
    public void setAdultos(int adultos)
    {
        this.adultos = adultos;
    }
    
    public int getNumCuartos() {
		return numCuartos;
	}

	public void setNumCuartos(int numCuartos) {
		this.numCuartos = numCuartos;
	}

	public String toString(){
    	StringBuffer buf = new StringBuffer();
    	buf.append(" adultos:"+adultos);
    	buf.append(" ninos:"+ninos);
    	buf.append(" listaEdades:"+listaEdades);
    	return buf.toString();
    }
}
