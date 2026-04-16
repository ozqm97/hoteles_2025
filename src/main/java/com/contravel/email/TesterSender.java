package com.contravel.email;

import com.contravel.utils.SpringApplicationContext;

public class TesterSender {

	static{
		SpringApplicationContext.setApplicationContextFiles(new String[]{"appContext.xml","jdbcContext.xml","scheduleContext.xml"});
	}
	
	public static void main(String[] args) throws Exception {
		SpringApplicationContext.getBean("definicionClaseTeareasProgramadas");
//		EnviosCorreoDao.insertRecord(1, "gmtrejo@gmail.com", "9991", "FCH_LIMITE_PAGO=20130701||CLIENTE=RODRIGO ISAAC GARCIA DOMINGUEZ||LINK_PAGO=http://cursos.tic.unam.mx/TemariosPDFCorta/Ingenieria_de_Software/Arquitectura_de_software.pdf||PATH_BOUCHER=\\\\Users\\\\roderck\\\\Desktop\\\\Proyecto cana\\\\busqueda.png");
//	  	EnviosCorreoDao.insertRecord(2, "gmtrejo@gmail.com", "9991", "PATH_BOUCHER=\\\\Users\\\\roderck\\\\Desktop\\\\Proyecto cana\\\\busqueda.png||FCH_LIMITE_CLIENTE=20130702||FCH_LIMITE_CANCELACION=20130702||AGENCIA=TURISMO LA NETA DEL PLANETA||REFERENCIA_AGENCIA=REF A TURISMO LA NETA DEL PLANETA||USUARIO=JOSE GUADALUPE GODINEZ");
//	  	EnviosCorreoDao.insertRecord(3, "gmtrejo@gmail.com", "9991", "NO_CREDITO=999999||AGENCIA=TURISMO LA NETA DEL PLANETA||REFERENCIA_AGENCIA=REF A TURISMO LA NETA DEL PLANETA||USUARIO=JOSE GUADALUPE GODINEZ||MONTO=199.99");
//	  	EnviosCorreoDao.insertRecord(4, "gmtrejo@gmail.com", "9991", "CLIENTE=RODRIGO ISAAC GARCIA DOMINGUEZ||PATH_BOUCHER=\\\\Users\\\\roderck\\\\Desktop\\\\Proyecto cana\\\\busqueda.png");

//		new MailSenderExecuter().sendEnqueuedMail();
	}
		
}
	