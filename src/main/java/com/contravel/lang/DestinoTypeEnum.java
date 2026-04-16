package com.contravel.lang;

public enum DestinoTypeEnum {
	TYPE_CIUDAD, TYPE_DESTINO;
	
	public static DestinoTypeEnum toEnum(String tipo){
		if(tipo!= null){
			if(tipo.equals("CIUDAD")){
				return TYPE_CIUDAD;
			}else if(tipo.equals("PROVINCIA")){
				return TYPE_DESTINO;
			}
		}
		return null;
	}
	
	public static DestinoTypeEnum toEnum(Integer tipo){
		if(tipo!= null){
			if(tipo == 1){
				return TYPE_CIUDAD;
			}else if(tipo == 2){
				return TYPE_DESTINO;
			}
		}
		return null;
	}
	
	public String toString(){
		switch(this){
			case TYPE_CIUDAD : return "CIUDAD";
			case TYPE_DESTINO : return "DESTINO";
			default : return "";
		}
	}
	
	public int toInt(){
		switch(this){
			case TYPE_CIUDAD : return 1;
			case TYPE_DESTINO : return 2;
			default : return 0;
		}
	}
	
	public String getName(){
		switch(this){
			case TYPE_CIUDAD : return "Ciudad";
			case TYPE_DESTINO : return "Destino";
			default : return "";
		}
	}

}
