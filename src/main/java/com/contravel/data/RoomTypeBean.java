package com.contravel.data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

public class RoomTypeBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static final Logger logger = Logger.getLogger(RoomTypeBean.class);

	private Integer numAdultos;
	private Integer numChild;
	private Integer maxAdultos;
	private Integer maxChild;
	private String edades;
	private Integer maxPersonas;
	private Map<Integer, Integer> maxCuartosSelect;
	protected Integer cantidadMax;
	private Map<String, String> planesComida;
	private RegimenBean planComidaSelect;
	private Double precioType;
	private Double precioCalculo;
	private Double precioNeto;

	// orden requerido por tortravel
	private int orden;

	// requerido para LCI identificador
	private String typeCode;

	protected List<RoomBean> rooms;

	public List<RoomBean> getRoomsSelected() {
		List<RoomBean> list = new ArrayList<RoomBean>();
		for (RoomBean room : rooms) {
			if (room.getCantidad() > 0) {
				list.add(room);
			}
		}
		return list;
	}

	public Integer getNumAdultos() {
		return numAdultos;
	}

	public void setNumAdultos(Integer numAdultos) {
		this.numAdultos = numAdultos;
	}

	public Integer getNumChild() {
		return numChild;
	}

	public void setNumChild(Integer numChild) {
		this.numChild = numChild;
	}

	public List<RoomBean> getRooms() {
		if (rooms == null) {
			rooms = new ArrayList<RoomBean>();
		}
		return rooms;
	}

	public void setRooms(List<RoomBean> rooms) {
		this.rooms = rooms;
	}

	public Integer getCantidadMax() {
		if (cantidadMax == null) {
			cantidadMax = 0;
		}
		return cantidadMax;
	}

	public void setCantidadMax(Integer cantidadMax) {
		this.cantidadMax = cantidadMax;
	}

	public Map<Integer, Integer> getMaxCuartosSelectDo() {
		maxCuartosSelect = new HashMap<Integer, Integer>();
		if (rooms.size() > 0) {
			maxCuartosSelect.put(cantidadMax, cantidadMax);
		}
		return maxCuartosSelect;
	}
	// se sobreescribio para restel
	public Map<Integer, Integer> getMaxCuartosSelect() {
		maxCuartosSelect = new HashMap<Integer, Integer>();
		if (rooms.size() == 1) {
			maxCuartosSelect.put(cantidadMax, cantidadMax);
		} else {
			for (int i = 0; i <= cantidadMax; i++) {
				maxCuartosSelect.put(i, i);
			}
		}
		return maxCuartosSelect;
	}

	public void setMaxCuartosSelect(Map<Integer, Integer> maxCuartosSelect) {
		this.maxCuartosSelect = maxCuartosSelect;
	}

	public Map<String, String> getPlanesComida() {

		if ((planesComida == null || planesComida.size() == 0) && rooms != null) {
			planesComida = new HashMap<String, String>();
			for (RoomBean room : rooms) {
				for (RegimenBean regimen : room.getRegimenes().values()) {

					if (regimen.getDescPlanComida() != null && !regimen.getDescPlanComida().isEmpty()) {
						if (planesComida.get(regimen.getDescPlanComida()) == null) {
							planesComida.put(regimen.getDescPlanComida(), regimen.getDescPlanComida());
						}
					}
				}
				if (room.getRegimenSeleccionado() != null && room.getCantidad() > 0) {
					// Para reemplazar el color de la letra regimen seleccionado
					// planesComida.put(room.getRegimenSeleccionado().getDescPlanComida(),
					// "<REP>"+room.getRegimenSeleccionado().getDescPlanComida()+"</REP>");
					planComidaSelect = room.getRegimenSeleccionado();
				}
			}
		}
		return planesComida;
	}

	public void generaPlanComida() {
		planesComida = null;
		getPlanesComida();
	}

	public void setPlanesComida(Map<String, String> planesComida) {
		this.planesComida = planesComida;
	}

	public Double getPrecioType() {
		precioType = 0.0;
		for (RoomBean room : rooms) {
			if (room.getCantidad() > 0) {
				// logger.debug("precioFinal:"+room.getPrecioFinal()+"
				// precioCalculo:"+room.getPrecioCalculo()+" precioNeto:"+room.getPrecioNeto());
				// System.out.println("precioFinal:"+room.getPrecioFinal()+"
				// precioCalculo:"+room.getPrecioCalculo()+" precioNeto:"+room.getPrecioNeto());
//				if(room.getPrecioFinal() > room.getPrecioCalculo()){
//					precioType+= room.getPrecioFinal();
//				}else{
//					precioType+= room.getPrecioCalculo();
//				}
				precioType += room.getPrecioFinal();
			}
		}
		return precioType;
	}

	public Double getPrecioTypeMx() {
		Double precioType = 0.0;
		for (RoomBean room : rooms) {
			if (room.getCantidad() > 0) {
				precioType += room.getPrecioFinalMx();
			}
		}
		return precioType;
	}

	public void setPrecioType(Double precioType) {
		this.precioType = precioType;
	}

	// se sobreescribe para restel
//	public Double getPrecioCalculo() {
//		precioCalculo = 0.0;
//		for(RoomBean room: rooms){
//			if(room.getCantidad()>0){
//				precioCalculo+= room.getPrecioCalculo();
//			}
//		}
//		return precioCalculo;
//	}
//
//	public void setPrecioCalculo(Double precioCalculo) {
//		this.precioCalculo = precioCalculo;
//	}

	public Double getPrecioNeto() {
		precioNeto = 0.0;
		for (RoomBean room : rooms) {
			if (room.getCantidad() > 0) {
				precioNeto += room.getPrecioNeto();
			}
		}
		return precioNeto;
	}

	public Double getPrecioAgencia() {
		double precioAgencia = 0.0;
		for (RoomBean room : rooms) {
			if (room.getCantidad() > 0) {
				precioAgencia += room.getPrecioAgencia();
			}
		}
		return precioAgencia;
	}

	public void setPrecioNeto(Double precioNeto) {
		this.precioNeto = precioNeto;
	}

	public Integer getMaxAdultos() {
		return maxAdultos;
	}

	public void setMaxAdultos(Integer maxAdultos) {
		this.maxAdultos = maxAdultos;
	}

	public Integer getMaxChild() {
		return maxChild;
	}

	public void setMaxChild(Integer maxChild) {
		this.maxChild = maxChild;
	}

	public Integer getMaxPersonas() {
		return maxPersonas;
	}

	public void setMaxPersonas(Integer maxPersonas) {
		this.maxPersonas = maxPersonas;
	}

	public RegimenBean getPlanComidaSelect() {
		return planComidaSelect;
	}

	public void setPlanComidaSelect(RegimenBean planComidaSelect) {
		this.planComidaSelect = planComidaSelect;
	}

	public String getEdades() {
		return edades;
	}

	public void setEdades(String edades) {
		this.edades = edades;
	}

	public int getOrden() {
		return orden;
	}

	public void setOrden(int orden) {
		this.orden = orden;
	}

	public String getTypeCode() {
		return typeCode;
	}

	public void setTypeCode(String typeCode) {
		this.typeCode = typeCode;
	}

	@Override
	public String toString() {
		return "RoomTypeBean [ " + "numAdultos=" + numAdultos + ", numChild=" + numChild
				+ ", maxAdultos=" + maxAdultos + ", maxChild=" + maxChild + ", edades=" + edades + ", maxPersonas="
				+ maxPersonas + ", maxCuartosSelect=" + maxCuartosSelect + ", cantidadMax=" + cantidadMax
				+ ", planesComida=" + planesComida + ", planComidaSelect=" + planComidaSelect + ", precioType="
				+ precioType + ", precioCalculo=" + precioCalculo + ", precioNeto=" + precioNeto + ", orden=" + orden
				+ ", typeCode=" + typeCode + ", rooms=" + rooms + "]";
	}

}
