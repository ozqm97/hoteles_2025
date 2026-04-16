package com.contravel.lang;


public enum TipoMontoPagadoEnum {
	TYPE_PUBLICO, TYPE_AGENCIA;
	
	public static TipoMontoPagadoEnum toEnum(String tipo){
		if(tipo!= null){
			if(tipo.equals("PUBLICO")){
				return TYPE_PUBLICO;
			}else if(tipo.equals("AGENCIA")){
				return TYPE_AGENCIA;
				}
		}
		return null;
	}
	
	public String toString(){
		switch(this){
			case TYPE_PUBLICO : return "PUBLICO";
			case TYPE_AGENCIA : return "AGENCIA";
//			case TYPE_PUBLICO : return "PUBLICO_CON_COMISION_BANCARIA";
//			case TYPE_PUBLICO_SIN_COMISION_BANCARIA : return "PUBLICO_SIN_COMISION_BANCARIA";
//			case TYPE_AGENCIA : return "AGENCIA_CON_COMISON_BANCARIA";
//			case TYPE_PUBLICO_SIN_CB : return "PUBLICO_SIN_CB";
			default : return "";
		}
	}
	
	public String getName(){
		switch(this){
			case TYPE_PUBLICO : return "PUBLICO";
			case TYPE_AGENCIA : return "AGENCIA";
//			case TYPE_PUBLICO : return "PUBLICO_CON_COMISION_BANCARIA";
//			case TYPE_PUBLICO_SIN_COMISION_BANCARIA : return "PUBLICO_SIN_COMISION_BANCARIA";
//			case TYPE_AGENCIA : return "AGENCIA_CON_COMISON_BANCARIA";
//			case TYPE_PUBLICO_SIN_CB : return "PUBLICO_SIN_CB";
			default : return "";
		}
	}

}
