/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.contravel.utils;

import java.util.Comparator;

import com.contravel.data.hotel.avail.HotelMatch;


/**
 *
 * @author Gaby
 */
public class ComparadorPrecioHotelDesc implements Comparator<HotelMatch>
{

    /**
     * GOP compara las categoias para el sort
     * @param o1
     * @param o2
     * @return
     */
    public int compare(HotelMatch o1, HotelMatch o2)
    {
        return o1.getHotelBean().getPrecioTotal().compareTo(o2.getHotelBean().getPrecioTotal());

    }
}
