package com.contravel.database.logic;

public enum StatusSessionEnum {ACTIVE,EXPIRED;

	public static StatusSessionEnum toRequestType(String type){
		if("AC".equals(type)) return ACTIVE;
		if("EX".equals(type)) return EXPIRED;
		return null;
	}
	
	public int toInt(){
		switch(this){
			case ACTIVE : return 1;
			case EXPIRED : return 2;
			default : return 0;
		}
	}
	
	public String toString(){
		switch(this){
		case ACTIVE : return "AC";
		case EXPIRED : return "EX";
		default : return "";
	}
	}
}
