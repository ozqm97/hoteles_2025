package com.contravel.utils;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.StringReader;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.transform.sax.SAXSource;

import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;



public class TranslateXML {

	public static String classToXML(Object classObj , Class<?> ... classesToBeBound){
		
		String xml = null;
		
		JAXBContext context = null;
		try {
			context = JAXBContext.newInstance(classesToBeBound);
			Marshaller m = context.createMarshaller();
			m.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
			
			OutputStream stream = new ByteArrayOutputStream();
			m.marshal(classObj, stream);
			xml = stream.toString();
			
		}catch (Exception e) {
			e.printStackTrace();
			System.out.println("Error al convertir xml");
		}
		
		return xml;
	}
	
	public static Object xmlToClass(String strXML , Class<?> ... classesToBeBound){
		
		try {
			JAXBContext jc = JAXBContext.newInstance(classesToBeBound);
			
			//crea una lectura segura, deshabilitando la validacion dtd
			SAXParserFactory spf = SAXParserFactory.newInstance();
	        //spf.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
			spf.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
	        spf.setFeature("http://xml.org/sax/features/validation", false);
	        XMLReader xmlReader = spf.newSAXParser().getXMLReader();
	        InputSource inputSource = new InputSource(new StringReader(strXML));
	        SAXSource source = new SAXSource(xmlReader, inputSource);
			
			Unmarshaller u = jc.createUnmarshaller();
			return u.unmarshal(source);
		
		}catch (Exception e) {
			System.out.println("Error al convertir objeto");
			e.printStackTrace();
		}
		
		return null;
		
	}
	
}
