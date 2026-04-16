package com.contravel.data.hd;

import java.io.Serializable;
import java.util.Map;

import org.apache.log4j.Logger;

import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;

public class RoomTypeBeanHotelDo extends RoomTypeBean implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final Logger logger = Logger.getLogger(RoomTypeBeanHotelDo.class);
	
	private Map<Integer,Integer> maxCuartosSelect;
	
	public RoomBeanHotelDo getRoomById(String id){
		RoomBeanHotelDo room = null;
		if(rooms!=null){
			for(RoomBean r:rooms){
				if(id.equals(r.getId())){
					room = (RoomBeanHotelDo)r;
					break;
				}
			}
		}
		
		return room;
	}

//	@Override
//	public List<HuespedData> getHuespedes() {
//		
////		int id=0;
////		for(RoomBean roomBean : getRoomsSelected()){
////			for(int i = 0 ; i <roomBean.getCantidad();i++){
////				for(int a = 0 ; a < getNumAdultos(); a++){
////					HuespedData huesped = new HuespedData();
////					huesped.setRoomId(roomId);
////					huesped.setTipo(TipoHuespedEnum.TIPO_HUESPED_ADULTO);
////					huespedes.add(huesped);
////				}
////				
////				//Crea huespedes child
////				
////				for(int c = 0 ; c < getNumChild(); c++){
////					HuespedData huesped = new HuespedData();
////					huesped.setRoomId(id);
////					huesped.setTipo(TipoHuespedEnum.TIPO_HUESPED_NINO);
////					huesped.setEdad(cuarto.getListaEdades(c));
////					huespedes.add(huesped);
////				}
////				tipoCuarto.setHuespedes(huespedList);
////			}
////		}
//		
//		if(huespedes == null){
//			huespedes = new ArrayList<HuespedData>();
//			HuespedData huesped = new HuespedData();
//			//huesped.setRoomId(roomId);
//			huesped.setTipo(TipoHuespedEnum.TIPO_HUESPED_ADULTO);
//			huespedes.add(huesped);
//		}
//		
//		return huespedes;
//	}

}
