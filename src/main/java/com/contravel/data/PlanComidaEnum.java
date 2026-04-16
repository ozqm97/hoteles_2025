package com.contravel.data;

public enum PlanComidaEnum {
	TODOS_DIAS, ALGUNOS_DIAS;
	
	public static PlanComidaEnum toEnum(String tipo){
		if(tipo!= null){
			if(tipo.equals("A")){
				return TODOS_DIAS;
			}else if(tipo.equals("S")){
				return ALGUNOS_DIAS;
			}
		}
		return null;
	}
	
	public String toString(){
		switch(this){
			case TODOS_DIAS : return "Todos los dias";
			case ALGUNOS_DIAS : return "Algunos dias";
			default : return "";
		}
	}
}
