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
public class ComparadorPrecioHotelNumPlatDesc implements Comparator<HotelMatch>
{

    /**
     * GOP compara las categoias para el sort
     * @param o1
     * @param o2
     * @return
     */
    public int compare(HotelMatch o1, HotelMatch o2)
    {
    	if(o1==null){
    		return 1;
    	}
    	if(o2 == null){
    		return -1;
    	}
    	
//    	System.out.println(o1.getHotelBean().getNombreCompare()+" "+o2.getHotelBean().getNombreCompare());
//    	
//    	if(o1.getHotelBean().getNombreCompare().equals("HOSTAL URBANO") && o2.getHotelBean().getNombreCompare().equals("OCCIDENTAL COSTA CANCUN") ){
//    		System.out.println();
//    	}
    	
    	if(o1.getHoteles().size() >=3 && o2.getHoteles().size() >=3){
    		return o1.getPrecioMin().compareTo(o2.getPrecioMin());
    	}else if(o1.getHoteles().size() > o2.getHoteles().size() && (o1.getPrecioMin() > o2.getPrecioMin())){
    		
    			return o2.getPrecioMin().compareTo(o1.getPrecioMin());
//    		}
//    		return 0;
    		
    	}else if(o1.getHoteles().size() == o2.getHoteles().size()){
    		return o1.getPrecioMin().compareTo(o2.getPrecioMin());
    	}else{
    		return Integer.compare(o2.getHoteles().size(),o1.getHoteles().size());
    	}
    	//return o1.getPrecioMin().compareTo(o2.getPrecioMin());
    
        //return o1.getHotelBean().getPrecioTotalMx().compareTo(o2.getHotelBean().getPrecioTotalMx());
        

    }
}
