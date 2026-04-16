package com.contravel.data.hb;

import java.io.Serializable;
import java.util.Map;

import org.apache.log4j.Logger;

import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;

public class RoomTypeBeanHotelBeds extends RoomTypeBean implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final Logger logger = Logger.getLogger(RoomTypeBeanHotelBeds.class);
	
	private Map<Integer,Integer> maxCuartosSelect;
	
	public RoomBeanHotelBeds getRoomById(String id){
		RoomBeanHotelBeds room = null;
		if(rooms!=null){
			for(RoomBean r:rooms){
				if(id.equals(r.getId())){
					room = (RoomBeanHotelBeds)r;
					break;
				}
			}
		}
		
		return room;
	}	
	

}
