package com.contravel.data.rs;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;

import com.contravel.data.RoomTypeBean;

public class RoomTypeBeanRestel extends RoomTypeBean implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final Logger logger = Logger.getLogger(RoomTypeBeanRestel.class);
	
	private Map<Integer,Integer> maxCuartosSelect;
//	private Double precioType;
//	private Double precioCalculo;
//	private Double precioNeto;

	
	public Map<Integer, Integer> getMaxCuartosSelect() {
		maxCuartosSelect = new HashMap<Integer, Integer>();
		if(cantidadMax == 1 && rooms.size() == 1 ){
			maxCuartosSelect.put(1, 1);
		}else{
			if(rooms.size() > 1 ){
				maxCuartosSelect.put(0, 0);
			}
			maxCuartosSelect.put(cantidadMax, cantidadMax);
		}
		return maxCuartosSelect;
	}

	public void setMaxCuartosSelect(Map<Integer, Integer> maxCuartosSelect) {
		this.maxCuartosSelect = maxCuartosSelect;
	}

}
