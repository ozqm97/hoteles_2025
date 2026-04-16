
$(document).ready(function(){
	//calculo de la diferencia
	//$('#formBusqueda:fechaEntrada').change(calculaDiasCal);
	//$('#formBusqueda:fechaSalida').change(calculaDiasCal);
	//$('input[name=tipoBusqueda]:radio').click(selectTipoBusqueda);
	//selectTipoBusqueda();
	//fillListasDinamicas();
});

	//funciones


	function calculaDiasCal(){
		//alert("calcula");
		var fecha_1 = $('#formBusqueda\\:fechaEntrada').val().split('-');
		var fecha_2 = $('#formBusqueda\\:fechaSalida').val().split('-');
		
		var mes1 = getMes(fecha_1[1]);
		var mes2 = getMes(fecha_2[1]);
		
		//calcular la diferencia
		
		var nuevafecha1= new Date(fecha_1[2],mes1,fecha_1[0]);
		var nuevafecha2= new Date(fecha_2[2], mes2, fecha_2[0]);
		
		var dif= nuevafecha2 - nuevafecha1;
		var dias= Math.round(dif/(1000*24*60*60));

		var fecha2Actualizada = new Date();

		if(isNaN(dias)) dias = 0;
		
		if($('#formBusqueda\\:fechaSalida').val() == "Fecha de salida" || $('#formBusqueda\\:fechaSalida').val() == "" || $('#formBusqueda\\:fechaSalida').val() == null || dias <= 0){
			nuevafecha2 = nuevafecha1;
			if(!isNaN( nuevafecha1.getTime() )){
				nuevafecha2.setDate(nuevafecha1.getDate()+1);
				$('#formBusqueda\\:fechaSalida').val(nuevafecha2.getDate()
						+"-"+getMesString(nuevafecha2.getMonth())
						+"-"+nuevafecha2.getFullYear());
				dias = 1;
			}
		}
		//mostrar la diferencia
		$('#nochesId').html(dias);
	}
	
	function calculaDiasConsultaIni(){
		
		if($('#formBusqueda\\:fechaEntrada').val() != undefined){
		
			var fecha_1 = $('#formBusqueda\\:fechaEntrada').val().split('-');
			var fecha_2 = $('#formBusqueda\\:fechaSalida').val().split('-');
			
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
				$('#formBusqueda\\:fechaSalida').val(nuevafecha2.getDate()
						+"-"+getMesString(nuevafecha2.getMonth())
						+"-"+nuevafecha2.getFullYear());
				dias = 1;
			}else if($('#formBusqueda\\:fechaSalida').val() == "" || $('#formBusqueda\\:fechaSalida').val() == null || dias <= 0){
				nuevafecha2 = nuevafecha1;
				if(!isNaN( nuevafecha1.getTime() )){
					nuevafecha2.setDate(nuevafecha1.getDate()+1);
					$('#formBusqueda\\:fechaSalida').val(nuevafecha2.getDate()
							+"-"+getMesString(nuevafecha2.getMonth())
							+"-"+nuevafecha2.getFullYear());
					dias = 1;
				}
			}
			//setTimeout(clickFchSalida,250);
		}
	}
	
	function clickFchSalida(){
		$('#formBusqueda\\:fechaSalida').click();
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
		var date = new Date();
		var year = date.getFullYear()*10000;
		var month = (date.getMonth()+1)*100;
		return year+month+date.getDate();
	}
	
	function getMaxDateNumber(){
		var date = new Date();
		date.setDate(date.getDate()+45);
		var year = date.getFullYear()*10000;
		var month = (date.getMonth()+1)*100;
		return year+month+date.getDate();
	}
	
	
	
	function geocode() {
//		if (event.keyCode == 13) { 
//			//geocode(); 
//			return false; 
//		}
			//alert($('#formBusqueda\\:destinosId_hinput').val());
			PF('geoMap').geocode($('#formBusqueda\\:destinosId2_hinput').val());
			
		
    }
	
	var timer;
	
     function searchDestino(){
    	 if(($('#formBusqueda\\:destinosId2_hinput').val().length) > 2){
	         clearTimeout(timer);
	         timer = setTimeout(geocode,500); //onkeyup event works with a 300 millisecond delay
    	 }
    	 return false;
     }

 	function blockItem(itemId){
		$('#formBusqueda\\:infoHotelesTopGrid\\:'+itemId+'\\:blockItem_content').css('display','inline');
		
	}
	
	function unBlockItem(itemId){
		$('#formBusqueda\\:infoHotelesTopGrid\\:'+itemId+'\\:blockItem_content').css('display','none');
		
	}
	
	function moveBar() {
	    var elem = document.getElementById("barSearch");
	    var id = setInterval(frame, 10);
	    function frame() {
	    	num = $('#formBusqueda\\:percentValue').val(); 
	        if (num >= 100) {
	        	elem.style.width = '100%';
	            clearInterval(id);
	        } else {
	            elem.style.width = num + '%';
	        }
	    }
	}
	function clearBar() {
	    var elem = document.getElementById("barSearch");
	    var width = 1;
	    elem.style.width = width + '%';
	   
	}
	
	function crossLogin() { 
		var form = document.getElementById('formPrice');
		var element = form.getElementsByTagName("input"), index; 
		for (index = element.length - 1; index >= 0; index--) { 
			if(element[index].name == 'javax.faces.ViewState'){ 
				element[index].parentNode.removeChild(element[index]);	 
			} 
		} 
		 
		form.submit(); 
	}