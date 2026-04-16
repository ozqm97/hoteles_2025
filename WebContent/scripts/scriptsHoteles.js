/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

function creacion() {
	//Esta funcion llena el parametro del usuario
	const url = String(window.location.href);
	const params = String(window.location.search);
	const aux1 = new Array();
	const aux2 = new Array();
	const cont = 0;
	const tot = 0;

	//si hay parametros
	if (params.length > 0) {
		//eliminamos el primer caracter '?'
		params = params.substr(1);
		//insertamos en un array las parejas nombre=valor
		aux1 = params.split("&");
		tot = aux1.length;

		for (cont = 0; cont < tot; cont++) {
			//separo el nombre del valor
			aux2 = aux1[cont].split("=");
			//trabajo con cada parámetro
			if (aux2[0].toLowerCase() == "ahs") {
				$('#formLogin\\:usuario').val(aux2[1]);
				$('#formLogin\\:contrasena').val("");
				//document.forms[0].usuario.value = aux2[1];
				//document.forms[0].contrasena.value = "";
			}
			else if (aux2[0].toLowerCase() == "uej") {
				$('#formLogin\\:pagar').val(aux2[1]);
				//document.forms[0].pagar.value = aux2[1];
			} else if (aux2[0].toLowerCase() == "glb") {
				$('#formLogin\\:globalizer').val(aux2[1]);
				//document.forms[0].pagar.value = aux2[1];
			}
		}
	}
}

function cambiaF(cal) {
	var p = cal.params;
	alert("holas " + p);
}

function cambiaFecha(fecha, cal) {
	alert("hola " + cal.params.date.getTime());
	/*  var date = cal.date;
	  var time = date.getTime()
	  // use the _other_ field
	  var field = document.getElementById("fecha");
	  if (field == cal.params.inputField) {
		  field = document.getElementById("fecha1");
		  //alert("fecha");
		  time += Date.DAY; //sumo 1 dia
		  var date2 = new Date(time);
		  alert(date2);
		  //field.value = date2.print("%Y-%m-%d %H:%M");
		  field.value = date2.print("%d-%m-%Y");
	  }
	  protegerPantalla();
	  mensajeEspera();
	  document.forms[6].submit();*/
}

function onloadGaby() {
	//strRes= "TO_DATE('" + strRes.substring(0, indice) + "', 'YYYY-MM-DD HH24:MI:SS')";

	//alert("onLoadGaby");
	//    try {

	Calendar.setup({
		inputField: "fecha",
		ifFormat: "%d-%m-%Y",
		button: "selector",
		weekNumbers: false,
		displayArea: "fechaEntra",
		daFormat: "%d/%m/%Y"
	});

	Calendar.setup({
		inputField: "fecha1",
		ifFormat: "%d-%m-%Y",
		button: "selector1",
		weekNumbers: false,
		displayArea: "fechaSale",
		daFormat: "%d/%m/%Y",
		step: 1
	});

	//    } catch (exception) {
	//     alert("algo mal con calendarios");
	//    }



}

/*function retrieveURL(url,nameOfFormToPost,atributo, valor) {

	//convert the url to a string
	url='http://localhost:8084/HotelesContravel/'+ nameOfFormToPost + '?' + atributo + '=' + valor; //desarrollo
	//url='www.contravel.com.mx:8080/HotelesContravel/'+ nameOfFormToPost + '?' + atributo + '=' + valor; //producción
	//alert(url);

	//Do the AJAX call
	if (window.XMLHttpRequest) {

		// Non-IE browsers
		req = new XMLHttpRequest();
		req.onreadystatechange =  function() {
			processStateChange(atributo);
		};
		try {
			req.open("GET", url, true);
			//alert("entro a otros");
			req.send();
		} catch (e) {
			alert("Server Communication Problem\n"+e);
		}
	} else if (window.ActiveXObject) {
		// IE

		req = new ActiveXObject("Microsoft.XMLHTTP");
		if (req) {
			//alert("entro a IE");
			req.onreadystatechange= function() {
				processStateChange(aributo);
			};
			req.open("GET", url, true);
			req.send();
		}
	}
}

function processStateChange(atributo) {
	var inner = "";
	var div = "";
	if (req.readyState == 4) { // Complete
		if (req.status == 200) { // OK response
			if(atributo == "pais")
			{
				div = "ciudad"
				inner = remplazaCombo(req.responseText, div);
				//alert(inner)
				document.getElementById(div + "ID").innerHTML = inner;

				div = "hotel"
				inner = remplazaCombo(req.responseText, div);
				//alert(inner)
				document.getElementById(div + "ID").innerHTML = inner;
			} else if(atributo == "ciudad")
			{
				div = "hotel"
				inner = remplazaCombo(req.responseText, div);
				//alert(inner)
				document.getElementById(div + "ID").innerHTML = inner;
			} else if(atributo == "categoria")
			{
				div = "hotel"
				inner = remplazaCombo(req.responseText, div);
				//alert(inner)
				document.getElementById(div + "ID").innerHTML = inner;
			}
			else if(atributo == "hotel")
			{
				div = "categoria"
				inner = remplazaCombo(req.responseText, div);
				//alert(inner)
				document.getElementById(div + "ID").innerHTML = inner;
				div = "hotel"
				inner = remplazaCombo(req.responseText, div);
				//alert(inner)
				document.getElementById(div + "ID").innerHTML = inner;
			}else if(atributo == "numHabitaciones")
			{
				div = "habitaciones"
				inner = remplazaCombo(req.responseText, div);
				alert(inner)
				document.getElementById(div + "ID").innerHTML = inner;
			}
		} else {
			alert("Problem with server response:\n " + req.statusText);
		}
	}
}

function remplazaCombo(responseText, div){
	startAtributo = responseText.indexOf("<div id=\""+ div + "ID\">");
	endAtributo = responseText.indexOf("</div>", startAtributo);
	contenido =  responseText.substring(startAtributo,endAtributo);
	return contenido;
}  */