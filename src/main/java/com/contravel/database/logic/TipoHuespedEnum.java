package com.contravel.database.logic;

public enum TipoHuespedEnum {TIPO_HUESPED_ADULTO,TIPO_HUESPED_NINO,TIPO_CLIENTE;

	public static TipoHuespedEnum toRequestType(int type){
		if(0 == type) return TIPO_CLIENTE;
		if(1 == type) return TIPO_HUESPED_ADULTO;
		if(2 == type) return TIPO_HUESPED_NINO;
		return null;
	}
	
	public int toInt(){
		switch(this){
			case TIPO_CLIENTE : return 0;
			case TIPO_HUESPED_ADULTO : return 1;
			case TIPO_HUESPED_NINO : return 2;
			default : return 0;
		}
	}
	
	public String toString(){
		switch(this){
			case TIPO_CLIENTE : return "CLIENTE";
			case TIPO_HUESPED_ADULTO : return "ADULTO";
			case TIPO_HUESPED_NINO : return "CHILD";
			default : return "";
		}
	}
	
	public String getDesc(){
		switch(this){
			case TIPO_CLIENTE : return "CLIENTE";
			case TIPO_HUESPED_ADULTO : return "ADULTO";
			case TIPO_HUESPED_NINO : return "CHILD";
			default : return "";
		}
	}
}
