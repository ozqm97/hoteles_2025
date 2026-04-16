package com.contravel.service.bono;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import javax.imageio.ImageIO;

import org.apache.commons.io.IOUtils;
import org.apache.log4j.Logger;

import com.contravel.data.HotelBean;
import com.contravel.data.app.BookingResponse;
import com.contravel.data.app.HuespedInfo;
import com.contravel.database.logic.HConReservationsDao;
import com.contravel.database.logic.HConReservationsVo;
import com.contravel.database.logic.config.HconLogoDao;
import com.contravel.database.logic.config.HconLogoVo;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.html.WebColors;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPCellEvent;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.itextpdf.text.pdf.PdfTemplate;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;

public abstract class BonoPDF {
	
	private static final Logger logger = Logger.getLogger(BonoPDF.class);
	
	public abstract boolean generaBono(BookingResponse resp, HotelBean hotelSelect, String referencia, String context, HuespedInfo huesped);
	
	
	
	
	protected void addImgesHeader(Document document, PdfWriter writer, byte[] imageBytes, int widthConf, String urlProvImg, boolean showProvImg) throws DocumentException, MalformedURLException, IOException{
		
		Image img = Image.getInstance(imageBytes);
		
		float width = img.getWidth();
		float height = img.getHeight();
		//img = Image.getInstance("/softw/app/contravel/plantillas/Logo_contravel.gif");
		
		float proportion = width/widthConf;
		
		float heightScale =  height/proportion;
		
		img.scaleAbsolute(widthConf, heightScale);
		
		
		PdfPTable table = new PdfPTable(3);
		table.getDefaultCell().setBorder(0);
		
		PdfPCell cell = new PdfPCell(img, false);
		cell.setPaddingBottom(4);
		cell.setBorder(0);
		
		table.addCell(cell);
		table.addCell("");
		if(showProvImg){
			img = Image.getInstance(urlProvImg);
			//img.scaleAbsolute(110,20);
			width = img.getWidth();
			height = img.getHeight();
			proportion = width/105;
			heightScale =  height/proportion;
			
			img.scaleAbsolute(105, heightScale);
			
			cell = new PdfPCell(img, false);
			cell.setVerticalAlignment(Element.ALIGN_BOTTOM);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setPaddingBottom(10);
			cell.setBorder(0);
			table.addCell(cell);
		}else{
			table.addCell("");
		}
		
		document.add(table);
		
	}
	
	protected boolean copiarArchivo(String origen, String destino){
		
		try {
			FileInputStream in = new FileInputStream(origen);
			
			FileOutputStream out = new FileOutputStream(destino);
			
			int c;
			
			while( (c = in.read() ) != -1) {
				out.write(c);
			}
			in.close();
			out.close();
			
			return true;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	
	protected String addImgesHeaderTemplate(String urlDocument, byte[] imageBytes, int widthConf, String urlProvImg, boolean showProvImg) throws DocumentException, MalformedURLException, IOException{
		
		
		try{
			
			PdfReader reader = new PdfReader(urlDocument);
			
			
			String fileNew = urlDocument.substring(0, urlDocument.indexOf("."));
			
			fileNew = fileNew + "_final.pdf";
			
			File file = new File(fileNew);
			
			PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(fileNew));
			stamper.setFormFlattening(true);
			
			
			
			//Document document = new Document(PageSize.LETTER, -25, -25, 5, 10);
			
			
			
			//if(!file.exists()){
			
				//copiarArchivo(urlDocument, fileNew);
				
				//PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(fileNew));
				
				//document.open();
				
				
				Image img = Image.getInstance(imageBytes);
				
				float width = img.getWidth();
				float height = img.getHeight();
				//img = Image.getInstance("/softw/app/contravel/plantillas/Logo_contravel.gif");
				
				float proportion = width/widthConf;
				
				float heightScale =  height/proportion;
				
				img.scaleAbsolute(widthConf, heightScale);
				
				
				PdfPTable table = new PdfPTable(3);
				table.getDefaultCell().setBorder(0);
				table.setTotalWidth(200);
				
				PdfPCell cell = new PdfPCell(img, false);
				cell.setPaddingBottom(4);
				cell.setBorder(0);
				
				table.addCell(cell);
				table.addCell("hola");
				if(showProvImg){
					img = Image.getInstance(urlProvImg);
					//img.scaleAbsolute(110,20);
					width = img.getWidth();
					height = img.getHeight();
					proportion = width/105;
					heightScale =  height/proportion;
					
					img.scaleAbsolute(105, heightScale);
					
					cell = new PdfPCell(img, false);
					cell.setVerticalAlignment(Element.ALIGN_BOTTOM);
					cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
					cell.setPaddingBottom(10);
					cell.setBorder(0);
					table.addCell(cell);
				}else{
					table.addCell("");
				}
				
				//document.add(table);
				
				PdfContentByte canvas = stamper.getUnderContent(1);
				
				table.writeSelectedRows(0, -1, 110, 150, canvas);
				//canvas.addElement(table);
				
				//document.close();
				
				stamper.close();
				
				reader.close();
			//}
			
			return fileNew;
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return urlDocument;
		
	}
	
	
	protected void addImgesHeaderDefault(Document document, PdfWriter writer,String logoUrl, int widthConf, String urlProvImg) throws DocumentException, MalformedURLException, IOException{
		
		Image img = Image.getInstance(logoUrl);
		
		float width = img.getWidth();
		float height = img.getHeight();
		//img = Image.getInstance("/softw/app/contravel/plantillas/Logo_contravel.gif");
		
		float proportion = width/widthConf;
		
		float heightScale =  height/proportion;
		
		img.scaleAbsolute(widthConf, heightScale);
		
		
		PdfPTable table = new PdfPTable(3);
		table.getDefaultCell().setBorder(0);
		
		PdfPCell cell = new PdfPCell(img, false);
		cell.setPaddingBottom(4);
		cell.setBorder(0);
		
		table.addCell(cell);
		table.addCell("");
		
			img = Image.getInstance(urlProvImg);
			//img.scaleAbsolute(110,20);
			width = img.getWidth();
			height = img.getHeight();
			proportion = width/105;
			heightScale =  height/proportion;
			
			img.scaleAbsolute(105, heightScale);
			
			cell = new PdfPCell(img, false);
			cell.setVerticalAlignment(Element.ALIGN_BOTTOM);
			cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
			cell.setPaddingBottom(10);
			cell.setBorder(0);
			table.addCell(cell);
		
		document.add(table);
		
	}
	
	
	@SuppressWarnings("deprecation")
	protected void setDatosReserva(Document document, PdfWriter writer, DatosReservaBono datosReserva) throws DocumentException {
		
		Font encabezadoFont = FontFactory.getFont(FontFactory.HELVETICA_BOLDOBLIQUE, 11);
		encabezadoFont.setColor(WebColors.getRGBColor("#3A3A3A"));
		Font tituloFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);
		Font datoFont = FontFactory.getFont(FontFactory.HELVETICA, 10);
		
		float sizeCellDefault = 15f;
		float sizeCellHeader = 22f;
		float sizeCellBottom = 7f;
		
		
		PdfPTable table = new PdfPTable(3);
		//table.setHorizontalAlignment(Element.ALIGN_CENTER);
		table.getDefaultCell().setBorder(0);
		table.setWidths(new float[]{20f,40f,35f});
		
		//table.set
		
		PdfTemplate template2 = writer.getDirectContent().createTemplate(360, sizeCellDefault);
		PdfPCell cellHeader = new PdfPCell(Image.getInstance(template2));
		   
		cellHeader.setFixedHeight(sizeCellHeader);
		
		//cellHeader1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cellHeader.setBackgroundColor(WebColors.getRGBColor("#DCDCDC"));
		//cellHeader1.setBorder(0);
		cellHeader.setBorderColor(WebColors.getRGBColor("#888888"));
		
		cellHeader.setColspan(3);
		
		
		Phrase text = new Phrase("Datos de la reserva", encabezadoFont);
		Paragraph paragraph1 = new Paragraph(text);
		paragraph1.setIndentationLeft(15f);
		paragraph1.setAlignment(Element.ALIGN_CENTER);
		cellHeader.addElement(paragraph1);
		
		
		table.addCell(cellHeader);
		
		
		
		PdfPCell cell1 = new PdfPCell(Image.getInstance(template2));
		   
		//cell1.setFixedHeight(17f);
		cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cell1.setBorderColor(WebColors.getRGBColor("#888888"));
		cell1.setBorder( Rectangle.LEFT);
		
		Paragraph paragraph2 = new Paragraph( new Phrase("Titular:", tituloFont));
		paragraph2.setAlignment(Element.ALIGN_CENTER);
		cell1.addElement(paragraph2);
		
		table.addCell(cell1);
		
		
		
		PdfPCell cell2 = new PdfPCell(Image.getInstance(template2));
		   
		//cell2.setFixedHeight(17f);
		cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
		//cell2.setBorderColor(WebColors.getRGBColor("#888888"));
		cell2.setBorder(0);
		
		Paragraph paragraph3 = new Paragraph(new Phrase(datosReserva.getTitular(), datoFont));
		paragraph3.setAlignment(Element.ALIGN_LEFT);
		cell2.addElement(paragraph3);
		
		table.addCell(cell2);
		
		
		cell2 = new PdfPCell(Image.getInstance(template2));
		   
		//cell2.setFixedHeight(20f);
		cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cell2.setBorderColor(WebColors.getRGBColor("#888888"));
		cell2.setBorder(Rectangle.RIGHT);
		
		paragraph3 = new Paragraph(new Phrase(datosReserva.getHabNoches(), datoFont));
		paragraph3.setAlignment(Element.ALIGN_LEFT);
		cell2.addElement(paragraph3);
		
		table.addCell(cell2);
		
		
		
		cell1 = new PdfPCell(Image.getInstance(template2));
		   
		//cell1.setFixedHeight(20f);
		cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cell1.setBorderColor(WebColors.getRGBColor("#888888"));
		cell1.setBorder(Rectangle.LEFT);
		
		Paragraph paragraph4 = new Paragraph( new Phrase(" Entrada:", tituloFont));
		paragraph4.setAlignment(Element.ALIGN_CENTER);
		cell1.addElement(paragraph4);
		
		table.addCell(cell1);
		
		cell2 = new PdfPCell(Image.getInstance(template2));
		   
		//cell2.setFixedHeight(20f);
		cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
		//cell2.setBorderColor(WebColors.getRGBColor("#888888"));
		cell2.setBorder(0);
		
		paragraph3 = new Paragraph(new Phrase(datosReserva.getEntrada(), datoFont));
		paragraph3.setAlignment(Element.ALIGN_LEFT);
		cell2.addElement(paragraph3);
		
		table.addCell(cell2);
		
		cell2 = new PdfPCell();
		cell2.setBorderColor(WebColors.getRGBColor("#888888"));
		cell2.setBorder(Rectangle.RIGHT);
		table.addCell(cell2);
		
		
		cell1 = new PdfPCell(Image.getInstance(template2));
		   
		//cell1.setFixedHeight(20f);
		cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cell1.setBorderColor(WebColors.getRGBColor("#888888"));
		cell1.setBorder( Rectangle.LEFT);
		
		paragraph4 = new Paragraph( new Phrase("Salida:", tituloFont));
		paragraph4.setAlignment(Element.ALIGN_CENTER);
		cell1.addElement(paragraph4);
		
		table.addCell(cell1);
		
		
		cell2 = new PdfPCell(Image.getInstance(template2));
		   
		//cell2.setFixedHeight(20f);
		cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
		//cell2.setBorderColor(WebColors.getRGBColor("#888888"));
		cell2.setBorder(0);
		
		paragraph3 = new Paragraph(new Phrase(datosReserva.getSalida(), datoFont));
		paragraph3.setAlignment(Element.ALIGN_LEFT);
		cell2.addElement(paragraph3);
		
		table.addCell(cell2);
		
		cell2 = new PdfPCell();
		cell2.setBorderColor(WebColors.getRGBColor("#888888"));
		cell2.setBorder(Rectangle.RIGHT);
		table.addCell(cell2);
		
		
		cell1 = new PdfPCell(Image.getInstance(template2));
		   
		cell1.setFixedHeight(sizeCellBottom);
		cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cell1.setBorderColor(WebColors.getRGBColor("#888888"));
		cell1.setBorder(Rectangle.BOTTOM | Rectangle.LEFT);
		
//		paragraph4 = new Paragraph( new Phrase("", tituloFont));
//		paragraph4.setAlignment(Element.ALIGN_CENTER);
//		cell1.addElement(paragraph4);
		
		table.addCell(cell1);
		
		cell1 = new PdfPCell(Image.getInstance(template2));
		   
		cell1.setFixedHeight(sizeCellBottom);
		cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cell1.setBorderColor(WebColors.getRGBColor("#888888"));
		cell1.setBorder(Rectangle.BOTTOM);
		
//		paragraph4 = new Paragraph( new Phrase("", tituloFont));
//		paragraph4.setAlignment(Element.ALIGN_CENTER);
//		cell1.addElement(paragraph4);
		
		table.addCell(cell1);
		
		
		cell1 = new PdfPCell(Image.getInstance(template2));
		   
		cell1.setFixedHeight(sizeCellBottom);
		cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cell1.setBorderColor(WebColors.getRGBColor("#888888"));
		cell1.setBorder(Rectangle.BOTTOM | Rectangle.RIGHT);
		
//		paragraph4 = new Paragraph( new Phrase("", tituloFont));
//		paragraph4.setAlignment(Element.ALIGN_CENTER);
//		cell1.addElement(paragraph4);
		
		table.addCell(cell1);
		
		table.setSpacingAfter(8);
		
		document.add(table);
		
		
	}

	protected void setReference(Document document, PdfWriter writer, String reference) throws DocumentException {
		
		PdfPTable table = new PdfPTable(2);
		table.setHorizontalAlignment(Element.ALIGN_CENTER);
		table.getDefaultCell().setBorder(0);
		table.setWidths(new float[]{68f,32f});
		
		PdfTemplate template2 = writer.getDirectContent().createTemplate(360, 60);
		PdfPCell cellHeader1 = new PdfPCell(Image.getInstance(template2));
		   
		cellHeader1.setFixedHeight(45f);
		
		//cellHeader1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		//cellHeader1.setBackgroundColor(WebColors.getRGBColor("#0D77AC"));
		cellHeader1.setBorder(Rectangle.NO_BORDER);
		
		
		Font f1 = FontFactory.getFont(FontFactory.HELVETICA, 10);
		//f1.setColor(BaseColor.WHITE);
		Phrase text = new Phrase("Gracias por haber elegido nuestro servicio. Por favor imprima este itinerario y traigalo con usted junto con una identificación válida con fotografía", f1);
		Paragraph paragraph1 = new Paragraph(text);
		paragraph1.setIndentationLeft(20f);
		cellHeader1.addElement(paragraph1);
		
		
		table.addCell(cellHeader1);
		
		
		
		PdfPCell cellHeader2 = new PdfPCell(Image.getInstance(template2));
		
		   
		cellHeader2.setFixedHeight(45f);
		cellHeader2.setVerticalAlignment(Element.ALIGN_MIDDLE);
		//cellHeader2.setBackgroundColor(WebColors.getRGBColor("#0D77AC"));
		cellHeader2.setBorder(Rectangle.NO_BORDER);
		
		
		Font f2 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11);
		//f2.setColor(BaseColor.WHITE);
		Phrase text2 = new Phrase(" Referencia:"+reference, f2);
		Paragraph paragraph2 = new Paragraph(text2);
		paragraph2.setAlignment(Element.ALIGN_CENTER);
		cellHeader2.addElement(paragraph2);
		
		table.addCell(cellHeader2);
		
		document.add(table);
		
		
	}

	@SuppressWarnings("deprecation")
	protected void setHeader(Document document, PdfWriter writer, String record) throws DocumentException{
		
		PdfPTable table = new PdfPTable(2);
		table.setHorizontalAlignment(Element.ALIGN_CENTER);
		table.getDefaultCell().setBorder(0);
		
		PdfTemplate template2 = writer.getDirectContent().createTemplate(360, 40);
		PdfPCell cellHeader1 = new PdfPCell(Image.getInstance(template2));
		   
		cellHeader1.setFixedHeight(37f);
		//cellHeader1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cellHeader1.setBackgroundColor(WebColors.getRGBColor("#0D77AC"));
		cellHeader1.setBorder(0);
		
		
		Font f1 = FontFactory.getFont(FontFactory.HELVETICA_BOLDOBLIQUE, 18);
		f1.setColor(BaseColor.WHITE);
		Phrase text = new Phrase("Bono de confirmación", f1);
		Paragraph paragraph1 = new Paragraph(text);
		paragraph1.setIndentationLeft(20f);
		cellHeader1.addElement(paragraph1);
		
		table.addCell(cellHeader1);
		
		
		PdfPCell cellHeader2 = new PdfPCell(Image.getInstance(template2));
		
		   
		cellHeader2.setFixedHeight(45f);
		//cellHeader2.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cellHeader2.setBackgroundColor(WebColors.getRGBColor("#0D77AC"));
		cellHeader2.setBorder(0);
		
		
		Font f2 = FontFactory.getFont(FontFactory.HELVETICA_BOLDOBLIQUE, 20);
		f2.setColor(BaseColor.WHITE);
		Phrase text2 = new Phrase(" "+record, f2);
		Paragraph paragraph2 = new Paragraph(text2);
		paragraph2.setAlignment(Element.ALIGN_CENTER);
		cellHeader2.addElement(paragraph2);
		
		table.addCell(cellHeader2);
		
		document.add(table);
	}
	
	protected void setServicios(Document document, PdfWriter writer, List<ServicioBono> datos, String msgCancel, String obsGeneral) throws DocumentException {
		
		Font encabezadoFont = FontFactory.getFont(FontFactory.HELVETICA_BOLDOBLIQUE, 11);
		encabezadoFont.setColor(WebColors.getRGBColor("#3A3A3A"));
		Font tituloFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9);
		Font datoFont = FontFactory.getFont(FontFactory.HELVETICA, 9);
		Font notaTitleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8);
		Font notaFont = FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 8);
		Font msgCancelFont = FontFactory.getFont(FontFactory.HELVETICA, 8, WebColors.getRGBColor("#5C0000"));
		
		
		PdfPTable table = new PdfPTable(4);
		//table.setHorizontalAlignment(Element.ALIGN_CENTER);
		table.getDefaultCell().setBorder(0);
		table.setWidths(new float[]{12f,28f,25f,20f});
		
		//table.set
		
		PdfTemplate template2 = writer.getDirectContent().createTemplate(360, 15);
		PdfPCell cellHeader = new PdfPCell(Image.getInstance(template2));
		   
		cellHeader.setFixedHeight(22f);
		
		//cellHeader1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cellHeader.setBackgroundColor(WebColors.getRGBColor("#DCDCDC"));
		//cellHeader1.setBorder(0);
		cellHeader.setBorderColor(WebColors.getRGBColor("#888888"));
		
		cellHeader.setColspan(4);
		
		
		Phrase text = new Phrase("Servicios", encabezadoFont);
		Paragraph paragraph1 = new Paragraph(text);
		paragraph1.setIndentationLeft(15f);
		paragraph1.setAlignment(Element.ALIGN_CENTER);
		cellHeader.addElement(paragraph1);
		
		
		table.addCell(cellHeader);
		
		PdfPCell cell1 = null;
		
		for(ServicioBono dato: datos){
			cell1 = new PdfPCell(Image.getInstance(template2));
			   
			//cell1.setFixedHeight(17f);
			cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
			cell1.setBorderColor(WebColors.getRGBColor("#888888"));
			cell1.setBorder( Rectangle.LEFT);
			
			Paragraph paragraph2 = new Paragraph( new Phrase(dato.getNumHabitaciones(), datoFont));
			paragraph2.setAlignment(Element.ALIGN_CENTER);
			cell1.addElement(paragraph2);
			
			table.addCell(cell1);
			
			
			PdfPCell cell2 = new PdfPCell(Image.getInstance(template2));
			   
			//cell2.setFixedHeight(17f);
			cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
			//cell2.setBorderColor(WebColors.getRGBColor("#888888"));
			cell2.setBorder(0);
			
			Paragraph paragraph3 = new Paragraph(new Phrase(dato.getTipoHabitacion(), tituloFont));
			paragraph3.setAlignment(Element.ALIGN_CENTER);
			cell2.addElement(paragraph3);
			
			table.addCell(cell2);
			
			
			cell2 = new PdfPCell(Image.getInstance(template2));
			   
			//cell2.setFixedHeight(17f);
			cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
			//cell2.setBorderColor(WebColors.getRGBColor("#888888"));
			cell2.setBorder(0);
			
			paragraph3 = new Paragraph(new Phrase(dato.getRegimen(), datoFont));
			paragraph3.setAlignment(Element.ALIGN_CENTER);
			cell2.addElement(paragraph3);
			
			table.addCell(cell2);
			
			
			cell2 = new PdfPCell(Image.getInstance(template2));
			   
			//cell2.setFixedHeight(20f);
			cell2.setVerticalAlignment(Element.ALIGN_MIDDLE);
			cell2.setBorderColor(WebColors.getRGBColor("#888888"));
			cell2.setBorder(Rectangle.RIGHT);
			
			paragraph3 = new Paragraph(new Phrase(dato.getHuespedes(), tituloFont));
			paragraph3.setAlignment(Element.ALIGN_CENTER);
			cell2.addElement(paragraph3);
			
			table.addCell(cell2);
			
			
			if(dato.getNotas() != null){
				cell2 = new PdfPCell(Image.getInstance(template2));
				cell2.setPaddingTop(5);
				cell2.setPaddingBottom(8);
				cell2.setBorderColor(WebColors.getRGBColor("#888888"));
				cell2.setBorder(Rectangle.LEFT);
				
				paragraph3 = new Paragraph(new Phrase(dato.getTituloNotas(), notaTitleFont));
				paragraph3.setAlignment(Element.ALIGN_CENTER);
				cell2.addElement(paragraph3);
				
				table.addCell(cell2);
				
				
				cell2 = new PdfPCell(Image.getInstance(template2));
				cell2.setPaddingTop(5);
				cell2.setPaddingBottom(8);
				cell2.setBorderColor(WebColors.getRGBColor("#888888"));
				cell2.setBorder(Rectangle.RIGHT);
				
				paragraph3 = new Paragraph(new Phrase(dato.getNotas(), notaFont));
				paragraph3.setAlignment(Element.ALIGN_LEFT);
				cell2.addElement(paragraph3);
				cell2.setColspan(3);
				
				table.addCell(cell2);
			}
			
			if(dato.getMsgCancel() != null && !dato.getMsgCancel().isEmpty()){
				cell2 = new PdfPCell(Image.getInstance(template2));
				cell2.setPaddingBottom(10);
				cell2.setBorderColor(WebColors.getRGBColor("#888888"));
				cell2.setBorder(Rectangle.LEFT);
				table.addCell(cell2);
				
				cell2 = new PdfPCell(Image.getInstance(template2));
				cell2.setPaddingBottom(10);
				cell2.setBorderColor(WebColors.getRGBColor("#888888"));
				cell2.setBorder(Rectangle.RIGHT);
				
				paragraph3 = new Paragraph(new Phrase(dato.getMsgCancel(), msgCancelFont));
				paragraph3.setAlignment(Element.ALIGN_LEFT);
				cell2.addElement(paragraph3);
				cell2.setColspan(3);
				
				table.addCell(cell2);
			}
		
		
		}
		
		if(obsGeneral!= null && !obsGeneral.isEmpty()){
			
			PdfPCell cell = new PdfPCell(Image.getInstance(template2));
			cell.setPaddingTop(5);
			cell.setBorderColor(WebColors.getRGBColor("#888888"));
			cell.setBorder(Rectangle.LEFT|Rectangle.RIGHT);
			cell.addElement(Chunk.NEWLINE);
			
			Paragraph paragraph = new Paragraph(new Phrase(obsGeneral, notaFont));
			paragraph.setIndentationLeft(20f);
			paragraph.setIndentationRight(10f);
			paragraph.setAlignment(Element.ALIGN_LEFT);
			cell.addElement(paragraph);
			cell.setColspan(4);
			
			table.addCell(cell);
		}
		
		if(msgCancel!= null && !msgCancel.isEmpty()){
			
			PdfPCell cell = new PdfPCell(Image.getInstance(template2));
			cell.setPaddingTop(5);
			cell.setBorderColor(WebColors.getRGBColor("#888888"));
			cell.setBorder(Rectangle.LEFT|Rectangle.RIGHT);
			
			Paragraph paragraph = new Paragraph(new Phrase(msgCancel, msgCancelFont));
			paragraph.setIndentationLeft(25f);
			paragraph.setIndentationRight(10f);
			paragraph.setAlignment(Element.ALIGN_LEFT);
			cell.addElement(paragraph);
			cell.setColspan(4);
			
			table.addCell(cell);
		}
		
		cell1 = new PdfPCell(Image.getInstance(template2));
		   
		cell1.setFixedHeight(7f);
		cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cell1.setBorderColor(WebColors.getRGBColor("#888888"));
		cell1.setBorder(Rectangle.BOTTOM | Rectangle.LEFT);		
		table.addCell(cell1);
		
		cell1 = new PdfPCell(Image.getInstance(template2));		   
		cell1.setFixedHeight(7f);
		cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cell1.setBorderColor(WebColors.getRGBColor("#888888"));
		cell1.setBorder(Rectangle.BOTTOM);
		table.addCell(cell1);
		
		cell1 = new PdfPCell(Image.getInstance(template2));		   
		cell1.setFixedHeight(7f);
		cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cell1.setBorderColor(WebColors.getRGBColor("#888888"));
		cell1.setBorder(Rectangle.BOTTOM);
		table.addCell(cell1);
		
		
		cell1 = new PdfPCell(Image.getInstance(template2));
		cell1.setFixedHeight(7f);
		cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		cell1.setBorderColor(WebColors.getRGBColor("#888888"));
		cell1.setBorder(Rectangle.BOTTOM | Rectangle.RIGHT);
		table.addCell(cell1);
		
		table.setSpacingAfter(10);
		
		document.add(table);
	}
	
	protected void setAsistencia(Document document, PdfWriter writer, List<String> asistencia) throws DocumentException {
		
		PdfPTable table = new PdfPTable(1);
		table.setHorizontalAlignment(Element.ALIGN_CENTER);
		
		PdfTemplate template2 = writer.getDirectContent().createTemplate(360, 10);
		PdfPCell cellDatos = new PdfPCell(Image.getInstance(template2));
		   
		//cellDatos.setFixedHeight(45f);
		cellDatos.setBorder(0);
		cellDatos.addElement(Chunk.NEWLINE);
		
		for(String dato : asistencia){
		
			Font f1 = FontFactory.getFont(FontFactory.HELVETICA, 10);
			Paragraph paragraph = new Paragraph(new Phrase(dato, f1));
			paragraph.setAlignment(Element.ALIGN_CENTER);
			
			cellDatos.addElement(paragraph);
		
		}
		
		table.addCell(cellDatos);
		
		document.add(table);
	}
	
	protected void setDatosHotel(Document document, PdfWriter writer, HotelBean bean, String mapa, String context) throws DocumentException, MalformedURLException, IOException {
		
		Font tituloFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);
		Font datoFontName = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, WebColors.getRGBColor("#006699"));
		Font datoFontMin = FontFactory.getFont(FontFactory.HELVETICA, 8);
		BaseColor colorborder = WebColors.getRGBColor("#888888");
		float width = 110;
		float height = 110;
		
		
		PdfPTable table = new PdfPTable(3);

		table.getDefaultCell().setPadding(5);
		table.getDefaultCell().setBorderColor(colorborder);
		table.getDefaultCell().setBorder(Rectangle.TOP|Rectangle.BOTTOM);
		table.setWidths(new float[]{19f,27f,35f});
		table.setPaddingTop(5);
		
		Image img = null;
		PdfPCell cell = null;
		boolean imgHotelExiste = true;
		try{
			URI uri = new URI(bean.getImageURL());
            URL url = new URL("https", uri.getHost(),uri.getPath());
            URLConnection connection = url.openConnection();
			connection.connect();
			InputStream inputStream = connection.getInputStream();
			ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
			byte[] buffer = new byte[1024];
			int bytesRead;
			
			while((bytesRead = inputStream.read(buffer))!= -1) {
				byteArrayOutputStream.write(buffer,0,bytesRead);
			}
			
			byte[] imagwebP = byteArrayOutputStream.toByteArray();
			
			ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(imagwebP);
			
			BufferedImage bufferedImage = ImageIO.read(byteArrayInputStream);
			ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
			ImageIO.write(bufferedImage, "png",byteArrayOutputStream2);
			byte[] imagPng = byteArrayOutputStream2.toByteArray();
			
			img = Image.getInstance(imagPng);
			
			//img = Image.getInstance(bean.getImageURL());
			//img.scaleAbsolute(width, height);
			PdfTemplate t = writer.getDirectContent().createTemplate(380, 173);
			t.circle(55, 110, 52);
			t.clip();
			t.newPath();
			t.addImage(img,width,0,0,height,0,55);
			
			Image clipped = Image.getInstance(t);
			
			cell = getCellImage(clipped, false);
			cell.setBorderColor(colorborder);
			cell.setBorder(Rectangle.BOTTOM | Rectangle.LEFT | Rectangle.TOP);
			table.addCell(cell);
		}catch(Exception e){
			e.printStackTrace();
			cell = new PdfPCell();
			//cell = getCellImage(Image.getInstance(writer.getDirectContent().createTemplate(180, 15)), false);
			cell.setBorderColor(colorborder);
			cell.setBorder(Rectangle.BOTTOM | Rectangle.LEFT | Rectangle.TOP);
			table.addCell(cell);
			imgHotelExiste = false;
		}
		
		//Datos de hotel
		
		PdfPTable tabHotel = new PdfPTable(1);
		//tabHotel.setWidths(new float[]{30f,60f});
		
		PdfTemplate template2 = writer.getDirectContent().createTemplate(180, 15);
		PdfPCell cellDatos = new PdfPCell(Image.getInstance(template2));
		cellDatos.setBorderColor(WebColors.getRGBColor("#777"));
		cellDatos.setBorder(Rectangle.LEFT | Rectangle.TOP);
		//cellDatos.setBorder(Rectangle.);
		
		Paragraph parrafo = new Paragraph(new Phrase(bean.getName().toUpperCase(), datoFontName));
		parrafo.setAlignment(Element.ALIGN_LEFT);
		cellDatos.addElement(parrafo);

		//estrellas
		
			img = Image.getInstance(context+"image/starrating.jpg");
			img.scaleAbsolute(12, 12);
			Paragraph p = new Paragraph();
			
			for(int i = 0; i < bean.getCategoriNumInt(); i++){
				
				p.add(new Chunk(img, 0, 0, true));
				
			}
			cellDatos.addElement(p);
			
			if(bean.getName().length() < 22){
				cellDatos.addElement(Chunk.NEWLINE);
			}

		parrafo = new Paragraph(new Phrase(bean.getCityName(), datoFontMin));
		parrafo.setAlignment(Element.ALIGN_LEFT);
		cellDatos.addElement(parrafo);
		LineSeparator separator = new LineSeparator();
		separator.setAlignment(Element.ALIGN_LEFT);
		separator.setOffset(10);
		separator.setLineColor(colorborder);
		separator.setPercentage(90);
		cellDatos.addElement(new Chunk(separator));
		
		
		
		if(bean.getHotelDetail()!=null){
		
			if(bean.getHotelDetail().getAddress() != null){
				parrafo = new Paragraph(new Phrase(bean.getHotelDetail().getAddress(), datoFontMin));
				parrafo.setAlignment(Element.ALIGN_LEFT);
				cellDatos.addElement(parrafo);
			}else{
				parrafo = new Paragraph(new Phrase(bean.getAddress(), datoFontMin));
				parrafo.setAlignment(Element.ALIGN_LEFT);
				cellDatos.addElement(parrafo);
			}
			
			if(bean.getHotelDetail().getCheckinTime()!= null && !bean.getHotelDetail().getCheckinTime().isEmpty()){
				parrafo = new Paragraph(new Phrase("Hora Entrada: "+bean.getHotelDetail().getCheckinTime(), datoFontMin));
				parrafo.setAlignment(Element.ALIGN_LEFT);
				cellDatos.addElement(parrafo);
			}
			
			if(bean.getHotelDetail().getCheckoutTime()!= null && !bean.getHotelDetail().getCheckoutTime().isEmpty()){
				parrafo = new Paragraph(new Phrase("Hora Salida:  "+bean.getHotelDetail().getCheckoutTime(), datoFontMin));
				parrafo.setAlignment(Element.ALIGN_LEFT);
				cellDatos.addElement(parrafo);
			}
			
			cellDatos.addElement(Chunk.NEWLINE);
			parrafo = new Paragraph(new Phrase(""+bean.getHotelDetail().getTelephone()+"   ", datoFontMin));
			parrafo.setAlignment(Element.ALIGN_LEFT);
			cellDatos.addElement(parrafo);
		}else{
			parrafo = new Paragraph(new Phrase(bean.getAddress(), datoFontMin));
			parrafo.setAlignment(Element.ALIGN_LEFT);
			cellDatos.addElement(parrafo);
		}
		
		cellDatos.setBorder(0);
		tabHotel.addCell(cellDatos);
		
		
//		cellDatos = new PdfPCell();
//		cellDatos.setPaddingTop(5);
//		cellDatos.setBorderColor(WebColors.getRGBColor("#888888"));
//		cellDatos.setBorder(Rectangle.TOP);
		
		table.addCell(tabHotel);
		//fin Datos de hotel
		
		Image imgMap = null;
		try{
			imgMap = Image.getInstance(mapa);
		}catch(Exception e){
			logger.debug("",e);
		}
		if(imgMap!=null){
			if(!imgHotelExiste && imgMap.getWidth() < 100){
				imgMap.scaleAbsolute(50f,50f);
				table.setWidths(new float[]{10f,47f,20f});
			}else{
				imgMap.scaleAbsolute(220f, 170f);
			}
			cell = new PdfPCell(imgMap, false);
			cell.setPaddingTop(6);
			cell.setBorderColor(colorborder);
			cell.setBorder(Rectangle.BOTTOM | Rectangle.RIGHT | Rectangle.TOP);
			table.addCell(cell);
		}else{
			cell = new PdfPCell();
			//cell = getCellImage(Image.getInstance(writer.getDirectContent().createTemplate(180, 15)), false);
			cell.setBorderColor(colorborder);
			cell.setBorder(Rectangle.BOTTOM | Rectangle.RIGHT | Rectangle.TOP);
			table.addCell(cell);
		}
		
		document.add(table);
		
	}
	
	protected PdfPCell getCell(String content) {
        PdfPCell cell = new PdfPCell(new Phrase(content));
        cell.setCellEvent(new SpecialRoundedCell());
        cell.setPadding(5);
        cell.setBorder(PdfPCell.NO_BORDER);
        return cell;
    }
	
	protected PdfPCell getCellImage(Image clipped, boolean is) {
        PdfPCell cell = new PdfPCell(clipped,is);
        cell.setCellEvent(new SpecialRoundedCell());
        cell.setPadding(5);
        //cell.setBorder(PdfPCell.NO_BORDER);
        return cell;
    }
	
	class SpecialRoundedCell implements PdfPCellEvent {
        public void cellLayout(PdfPCell cell, Rectangle position,
            PdfContentByte[] canvases) {
            PdfContentByte canvas = canvases[PdfPTable.LINECANVAS];
            float llx = position.getLeft() + 5;
            float lly = position.getBottom() + 60;
            
            canvas.roundRectangle(llx, lly,110, 110, 55);
        }
    }
	
	protected String globalizerImg(HotelPlataformEnum plataforma, String context){
		
		String logoImg = "";
		if(plataforma == HotelPlataformEnum.TYPE_BD){
			logoImg = context+"image/logo_hoteldo_med.png";
		}else if(plataforma == HotelPlataformEnum.TYPE_HB){
			logoImg = context+"image/logo-hotelbeds_min.png";
		}else if(plataforma == HotelPlataformEnum.TYPE_RS){
			logoImg= context+"image/logo_restel_min1.png";
		}else if(plataforma == HotelPlataformEnum.TYPE_TT){
			logoImg= context+"image/logo_tor_min.png";
		}else if(plataforma == HotelPlataformEnum.TYPE_LCI){
			logoImg= context+"image/logo_lci_big.png";
		}
		
		return logoImg;
	}
	
	protected HconLogoVo getLogoAgencia(String localizador,HotelPlataformEnum plataforma) throws SQLException{
		
		HConReservationsVo reserva = HConReservationsDao.searchByReservation(localizador, plataforma.toInt());
		
		HconLogoVo datoLogo = null;
		if(reserva.getRefAgencia()!=null && !reserva.getRefAgencia().isEmpty()){
			datoLogo = HconLogoDao.getFileById(reserva.getRefAgencia());
		}
		if(datoLogo == null && !"100100".equals(reserva.getCveAgencia())){
			
			datoLogo = HconLogoDao.getFileById(reserva.getCveAgencia());
			
//			if(datoLogo==null){
//				datoLogo = HconLogoDao.getFileById("100100");
//				System.out.println("obteniendo logo contravel");
//			}
		}
		
		return datoLogo;
	}

}
