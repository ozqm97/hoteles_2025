package com.contravel.data;

public enum RoomStateEnum {
	AVAILABLE,ON_REQUEST,BLOQUED, NO_AVAILABLE, CONFIRMED, NOT_CONFIRMED, RESTRICTION, RECHECK ;
	
	public static RoomStateEnum toEnum(String tipo){
		if(tipo!= null){
			if(tipo.equals("Z")){
				return AVAILABLE;
			}else if(tipo.equals("P")){
				return ON_REQUEST;
			}
			if(tipo.equals("B")){
				return BLOQUED;
			}
		}
		return null;
	}
	
	public String getString(){
		switch(this){
			case AVAILABLE : return "Disponible";
			case ON_REQUEST : return "A peticion";
			case BLOQUED : return "Bloquedado";
			case NO_AVAILABLE : return "NO Disponible";
			case RESTRICTION : return "Con restricción";
			case CONFIRMED : return "Confirmado";
			case NOT_CONFIRMED : return "No confirmado";
			case RECHECK : return "Validar tarifa";
			default : return "";
		}
	}
	
	//se usa para los estatus de hotelDo
	public static RoomStateEnum toEnumHd(String tipo){
		if(tipo!= null){
			if(tipo.equals("AV")){
				return AVAILABLE;
			}
			if(tipo.equals("NA")){
				return NO_AVAILABLE;
			}
			if(tipo.equals("CO")){
				return CONFIRMED;
			}
			if(tipo.equals("NC")){
				return NOT_CONFIRMED;
			}
		}
		return NO_AVAILABLE;
	}
	
	//se usa para los estatus de hotelBeds
	public static RoomStateEnum toEnumHb(String tipo){
		if(tipo!= null){
			if(tipo.equals("BOOKABLE")){
				return AVAILABLE;
			}else 	if(tipo.equals("RECHECK")){
				return RECHECK;
			}
		}
		return NO_AVAILABLE;
	}
		
		//se usa para los estatus de TorTravel
	public static RoomStateEnum toEnumTor(String tipo){
		if(tipo!= null){
			if(tipo.equals("A")){
				return AVAILABLE;
			}else 	if(tipo.equals("R")){
				return ON_REQUEST;
			}else 	if(tipo.equals("X")){
				return RESTRICTION;
			}
		}
		return NO_AVAILABLE;
	}
	
	public static RoomStateEnum toEnumRs(String tipo){
		if(tipo!= null){
			if(tipo.equals("OK")){
				return AVAILABLE;
			}
			if(tipo.equals("PT")){
				return ON_REQUEST;
			}
			if(tipo.equals("RT")){
				return RESTRICTION;
			}
		}
		return NO_AVAILABLE;
	}
	
	public String getStringHd(){
		switch(this){
			case AVAILABLE : return "AV";
			case CONFIRMED : return "CO";
			case NO_AVAILABLE : return "NA";
			case NOT_CONFIRMED : return "NC";
			default : return "None";
		}
	}
	
}
