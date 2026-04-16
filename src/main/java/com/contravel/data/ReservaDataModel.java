package com.contravel.data;

import java.io.Serializable;
import java.util.List;

import javax.faces.model.ListDataModel;

import org.primefaces.model.SelectableDataModel;

public class ReservaDataModel extends ListDataModel<ReservacionBean> implements SelectableDataModel<ReservacionBean>, Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 7306919510621888850L;
	
	private int numRows;

	public ReservaDataModel() {
	}
	
	public ReservaDataModel(List<ReservacionBean> data) {
		super(data);
		if(data!=null){
			numRows = data.size();
		}
	}

	public ReservacionBean getRowData(String arg0) {
		List<ReservacionBean> reservas = (List<ReservacionBean>) getWrappedData();
		
		for (ReservacionBean reserva : reservas) {
			if(arg0.equals(reserva.getIdReserva())){
				return reserva;
			}
		}
		
		return null;
	}

	public Object getRowKey(ReservacionBean arg0) {
		return arg0.getIdReserva();
	}
	
	public int getNumRows(){
		return numRows;
	}
}
