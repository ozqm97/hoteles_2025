
	function blockItem(itemId){
		$('#formHoteles\\:infoHotelesDataGrid\\:'+itemId+'\\:blockItem_content').css('display','inline');
		
	}
	
	function unBlockItem(itemId){
		$('#formHoteles\\:infoHotelesDataGrid\\:'+itemId+'\\:blockItem_content').css('display','none');
		
	}
	
	function calculaDiasConsulta(){
		
		if($('#formHoteles\\:fechaEntrada').val() != undefined){
		
			var fecha_1 = $('#formHoteles\\:fechaEntrada').val().split('-');
			var fecha_2 = $('#formHoteles\\:fechaSalida').val().split('-');
			
			var mes1 = getMes(fecha_1[1]);
			var mes2 = getMes(fecha_2[1]);
			
			//calcular la diferencia
			
			var nuevafecha1= new Date(fecha_1[2],mes1,fecha_1[0]);
			var nuevafecha2= new Date(fecha_2[2], mes2, fecha_2[0]);
			
			var dif= nuevafecha2 - nuevafecha1;
			var dias= Math.round(dif/(1000*24*60*60));
			
			if(isNaN(dias)) dias = 0;
			
			if($('#formHoteles\\:fechaSalida').val() == "" || $('#formHoteles\\:fechaSalida').val() == null || dias <= 0){
				nuevafecha2 = nuevafecha1;
				if(!isNaN( nuevafecha1.getTime() )){
					nuevafecha2.setDate(nuevafecha1.getDate()+1);
					$('#formHoteles\\:fechaSalida').val(nuevafecha2.getDate()
							+"-"+getMesString(nuevafecha2.getMonth())
							+"-"+nuevafecha2.getFullYear());
					dias = 1;
				}
			}
		}
	}
	
	function calculaDiasConsultaIni(){
		
		if($('#formHoteles\\:fechaEntrada').val() != undefined){
		
			var fecha_1 = $('#formHoteles\\:fechaEntrada').val().split('-');
			var fecha_2 = $('#formHoteles\\:fechaSalida').val().split('-');
			
			var mes1 = getMes(fecha_1[1]);
			var mes2 = getMes(fecha_2[1]);
			
			//calcular la diferencia
			
			var nuevafecha1= new Date(fecha_1[2],mes1,fecha_1[0]);
			var nuevafecha2= new Date(fecha_2[2], mes2, fecha_2[0]);
			
			var dif= nuevafecha2 - nuevafecha1;
			var dias= Math.round(dif/(1000*24*60*60));
			
			if(isNaN(dias)) dias = 0;
			
			if(dias > 12 && nuevafecha2 > nuevafecha1){
				nuevafecha2 = nuevafecha1;
				nuevafecha2.setDate(nuevafecha1.getDate()+1);
				$('#formHoteles\\:fechaSalida').val(nuevafecha2.getDate()
						+"-"+getMesString(nuevafecha2.getMonth())
						+"-"+nuevafecha2.getFullYear());
				dias = 1;
			}else if($('#formHoteles\\:fechaSalida').val() == "" || $('#formHoteles\\:fechaSalida').val() == null || dias <= 0){
				nuevafecha2 = nuevafecha1;
				if(!isNaN( nuevafecha1.getTime() )){
					nuevafecha2.setDate(nuevafecha1.getDate()+1);
					$('#formHoteles\\:fechaSalida').val(nuevafecha2.getDate()
							+"-"+getMesString(nuevafecha2.getMonth())
							+"-"+nuevafecha2.getFullYear());
					dias = 1;
				}
			}
		}
	}
	
	function getMesString(mes){
		
		switch(mes){
			case 0:
				return "Ene";
				break;
			case 1:
				return "Feb";
				break;
			case 2:
	            return "Mar";
	            break;
			case 3:
				return "Abr";
				break;
			case 4:
				return "May";
				break;
			case 5:
				return "Jun";
				break;
			case 6:
				return "Jul";
				break;
			case 7:
				return "Ago";
				break;
			case 8:
				return "Sep";
				break;
			case 9:
				return "Oct";
				break;
			case 10:
				return "Nov";
				break;
			case 11:
				return "Dic";
				break;
		}
	}
	
	function getMes(mes){
		if(jQuery.isEmptyObject(mes)){
			return -1;
		}
		
		if("ene"==mes.toLowerCase()){
			return 0;
		}else if("feb"==mes.toLowerCase()){
			return 1;
		}else if("mar"==mes.toLowerCase()){
			return 2;
		}else if("abr"==mes.toLowerCase()){ 
			return 3;
		}else if("may"==mes.toLowerCase()){
			return 4;
		}else if("jun"==mes.toLowerCase()){
			return 5;
		}else if("jul"==mes.toLowerCase()){
			return 6;
		}else if("ago"==mes.toLowerCase()){
			return 7;
		}else if("sep"==mes.toLowerCase()){
			return 8;
		}else if("oct"==mes.toLowerCase()){
			return 9;
		}else if("nov"==mes.toLowerCase()){
			return 10;
		}else if("dic"==mes.toLowerCase()){
			return 11;
		}
		return -1;
	}
	
	function getMinDateNumber(){
		var fecha1 = $('#formHoteles\\:minDate').val().split('-');
		
		if($('#formHoteles\\:minDate').val() != undefined && $('#formHoteles\\:minDate').val() != ''){
		
			var mes1 = getMes(fecha1[1]);
			
			//calcular la diferencia
			
			var minDate= new Date(fecha1[2],mes1,fecha1[0]);
			var year = minDate.getFullYear()*10000;
			var month = (minDate.getMonth()+1)*100;
			return year+month+minDate.getDate();
			
			
		}else{
			var date = new Date();
			var year = date.getFullYear()*10000;
			var month = (date.getMonth()+1)*100;
			return year+month+date.getDate();
		}
	}
	
	function getMaxDateNumber(){
		
		var fecha1 = $('#formHoteles\\:maxDate').val().split('-');
		
		if($('#formHoteles\\:maxDate').val() != undefined && $('#formHoteles\\:maxDate').val() != ''){
		
			var mes1 = getMes(fecha1[1]);
			
			var minDate= new Date(fecha1[2],mes1,fecha1[0]);
			var year = minDate.getFullYear()*10000;
			var month = (minDate.getMonth()+1)*100;
			return year+month+minDate.getDate();
			
			
		}else{
			var date = new Date();
			date.setDate(date.getDate()+365);
			var year = date.getFullYear()*10000;
			var month = (date.getMonth()+1)*100;
			return year+month+date.getDate();
		}
	}