package com.contravel.database.logic;

public enum StatusReservaEnum {STATUS_ACTIVE, STATUS_PENDING, STATUS_INPROGRESS,
	STATUS_CONFIM, STATUS_CANCEL,STATUS_PAID, STATUS_INCOMPLETE;

	public static StatusReservaEnum toStatusType(String type){
		if("ACTIVE".equalsIgnoreCase(type)) return STATUS_ACTIVE;
		if("INPROGRESS".equalsIgnoreCase(type)) return STATUS_INPROGRESS;
		if("CONFIRM".equalsIgnoreCase(type)) return STATUS_CONFIM;
		if("CANCEL".equalsIgnoreCase(type)) return STATUS_CANCEL;
		if("PAID".equalsIgnoreCase(type)) return STATUS_PAID;
		if("INCOMPLETO".equalsIgnoreCase(type)) return STATUS_INCOMPLETE;
		if("PENDING".equalsIgnoreCase(type)) return STATUS_PENDING;
		return null;
	}
	
	public static StatusReservaEnum toStatusTypeHd(String type, String statusPayed){
		if("NC".equalsIgnoreCase(type)) return STATUS_INPROGRESS;
		if("CA".equalsIgnoreCase(type)) return STATUS_CANCEL;
		
		if("CO".equalsIgnoreCase(type)){
			
			if("PA".equalsIgnoreCase(statusPayed)){
				return STATUS_PAID;
			}
			//else if("NP".equalsIgnoreCase(type)) return STATUS_INPROGRESS;
			return STATUS_CONFIM;
		}
		
		return null;
	}
	
	public static StatusReservaEnum toStatusTypeTor(String type){
		if("T".equalsIgnoreCase(type)) return STATUS_INPROGRESS;
		if("R".equalsIgnoreCase(type)) return STATUS_INPROGRESS;
		if("O".equalsIgnoreCase(type)) return STATUS_CONFIM;
		if("M".equalsIgnoreCase(type)) return STATUS_CONFIM;
		if("I".equalsIgnoreCase(type)) return STATUS_CONFIM;
		if("C".equalsIgnoreCase(type)) return STATUS_CANCEL;
		
		return null;
	}
	
	public static StatusReservaEnum toStatusTypeLci(String type){
		if("PAG".equalsIgnoreCase(type)) return STATUS_CONFIM;
		if("CAC".equalsIgnoreCase(type)) return STATUS_CANCEL;
		if("CAN".equalsIgnoreCase(type)) return STATUS_CANCEL;
		if("CON".equalsIgnoreCase(type)) return STATUS_CONFIM;
		if("PRE".equalsIgnoreCase(type)) return STATUS_PENDING;
		
		return null;
	}
	
	public static StatusReservaEnum toStatusTypeHbeds(String type){
		if("CONFIRMED".equalsIgnoreCase(type)) return STATUS_CONFIM;
		if("CANCELLED".equalsIgnoreCase(type)) return STATUS_CANCEL;
		
		return null;
	}
	
	public String toString(){
		switch(this){
		case STATUS_ACTIVE : return "ACTIVE";
		case STATUS_INPROGRESS : return "INPROGRESS";
		case STATUS_CONFIM : return "CONFIRM";
		case STATUS_CANCEL : return "CANCEL";
		case STATUS_PAID : return "PAID";
		case STATUS_INCOMPLETE : return "INCOMPLETO";
		case STATUS_PENDING : return "PENDING";
		default : return "";
		}
	}
	
	public String getStatusStr(){
		switch(this){
		case STATUS_ACTIVE : return "ACTIVA";
		case STATUS_INPROGRESS : return "NO CONFIRMADA";
		case STATUS_CONFIM : return "CONFIRMADA";
		case STATUS_CANCEL : return "CANCELADA";
		case STATUS_PAID : return "PAGADA";
		case STATUS_INCOMPLETE : return "INCOMPLETO";
		case STATUS_PENDING : return "PENDIENTE";
		default : return "";
		}
	}
}
