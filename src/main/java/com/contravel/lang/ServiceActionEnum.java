package com.contravel.lang;

public enum ServiceActionEnum {
	TYPE_RS_ANNUL, TYPE_RS_CONFIRM;
	
	public static ServiceActionEnum toEnum(String tipo){
		if(tipo!= null){
			if(tipo.equals("AI")){
				return TYPE_RS_ANNUL;
			}else if(tipo.equals("AE")){
				return TYPE_RS_CONFIRM;
			}
		}
		return null;
	}
	
	public String toString(){
		switch(this){
			case TYPE_RS_ANNUL : return "AI";
			case TYPE_RS_CONFIRM : return "AE";
			default : return "";
		}
	}

}
