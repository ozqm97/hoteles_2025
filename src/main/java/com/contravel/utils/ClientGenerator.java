package com.contravel.utils;

import org.apache.axis.wsdl.WSDL2Java;

public class ClientGenerator {
	
	public static void main(String[] args) {
		
		WSDL2Java.main(new String[] {"-o tmp/", "/mnt/Archivos/Contravel/Desarrollo/LCI/WSDL/WebServiceJP.asmx.xml", "-a", "-v"  });
	}
	
	
	
}
