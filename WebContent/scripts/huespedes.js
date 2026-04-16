var selectedRadioButton;
		
function uncheckRadioButtons(radioButton) {
		
	if (selectedRadioButton != null) {
		selectedRadioButton.checked = false;
	}else{
   		const radios = document.getElementsByTagName('input');
		for (i = 0; i < radios.length; i++) {
			if (radios[i].type == 'radio' && radios[i].id.includes('radioTitular')) {
				radios[i].checked = false;
	    	}
		}
	}

   selectedRadioButton = radioButton;
   selectedRadioButton.checked = true;
}