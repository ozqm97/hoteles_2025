function enmaskBlur(CampoMask,CampoHidd,bolDes){
	var iniAnt, mskCar;
	var tempBull = "500";
	var objCMask = document.getElementById(CampoMask);
	var objCHidd = document.getElementById(CampoHidd);
	var tempValIni = "";
	var tempValFin = "";
	var LognMask = objCMask.value.length;
	var CaulBol = bolDes ? LognMask : (LognMask);
	var tamMask = objCMask.getAttribute("maxlength")>4?((objCMask.getAttribute("maxlength"))-4):2000000;
	for (x=0;x<LognMask;x++){
		mskCar = objCMask.value.charAt(x);
		iniAnt = objCHidd.value.charAt(x);
		if (mskCar!=unescape('%u25CF')){
			tempValIni+=mskCar;
			if (x<tamMask && x != CaulBol)
				tempValFin += unescape('%u25CF');
			else
				tempValFin += mskCar;
		} else {
			tempValIni+=iniAnt;
			if (iniAnt!="") {
				if (x<tamMask)
					tempValFin += unescape('%u25CF');
				else 
					tempValFin += iniAnt;
			}
		}
	}
	objCHidd.value = tempValIni;
	objCMask.value = "";
	objCMask.value = tempValFin;
	
	if(!bolDes){
		eval('det_' + CampoMask + ' = setTimeout(\'enmask("' + CampoMask +'","' + CampoHidd + '",true);\',' + tempBull + ');');
	}
}

function enmask(CampoMask,CampoHidd,bolDes){
	const iniAnt = null; 
	const mskCar = null;
	const tempBull = "1999";
	const objCMask = document.getElementById(CampoMask);
	const objCHidd = document.getElementById(CampoHidd);
	const tempValIni = "";
	const tempValFin = "";
	const LognMask = objCMask.value.length;
	const CaulBol = bolDes ? LognMask : (LognMask - 1);
	const tamMask = objCMask.getAttribute("maxlength")>4?((objCMask.getAttribute("maxlength"))-4):2000000;
	for (x=0;x<LognMask;x++){
		mskCar = objCMask.value.charAt(x);
		iniAnt = objCHidd.value.charAt(x);
		if (mskCar!=unescape('%u25CF')){
			tempValIni+=mskCar;
			if (x<tamMask && x != CaulBol)
				tempValFin += unescape('%u25CF');
			else
				tempValFin += mskCar;
		} else {
			tempValIni+=iniAnt;
			if (iniAnt!="") {
				if (x<tamMask)
					tempValFin += unescape('%u25CF');
				else 
					tempValFin += iniAnt;
			}
		}
	}
	objCHidd.value = tempValIni;
	objCMask.value = "";
	objCMask.value = tempValFin;
	//eval('clearTimeout(det_' + CampoMask + ');');
	if(!bolDes){
		eval('det_' + CampoMask + ' = setTimeout(\'enmask("' + CampoMask +'","' + CampoHidd + '",true);\',' + tempBull + ');');
	}
}