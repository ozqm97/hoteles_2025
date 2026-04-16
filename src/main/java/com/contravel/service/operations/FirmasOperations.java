package com.contravel.service.operations;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.contravel.data.app.FirmasData;
import com.contravel.database.firmas.FirmasDatosTitularDao;
import com.contravel.database.firmas.FirmasDatosTitularVo;
import com.contravel.db.admin.jpa.FirmasExpModelo;
import com.contravel.db.admin.jpa.FirmasExpRepository;
import com.contravel.lang.EncodeDecode;
import com.contravel.utils.BasicFunctions;

@Component
public class FirmasOperations {
	
	private Logger logger = Logger.getLogger(FirmasOperations.class);
	
	private EncodeDecode encdec = new EncodeDecode();
	
	@Autowired
	private FirmasExpRepository repoFirmas;

	public FirmasData transform(FirmasExpModelo firmaDb) {
		
		try {
			FirmasData firma = new FirmasData();
			
			firma.setId(firmaDb.getId());
			firma.setNumCliente(firmaDb.getNumCliente());
			firma.setNombre(firmaDb.getNombre());
			firma.setApellido(firmaDb.getApellido());
			
			setEstatus(firmaDb, firma);
			
			firma.setMostrar(false);
			
			firma.setTipo(firmaDb.getTipoTarjeta());
			firma.setBanco(firmaDb.getBanco());
			if(firmaDb.getVencimiento() != null) {
				firma.setVigencia(firmaDb.getVencimiento());
			}
			
			decode(firmaDb, firma);
			
			return firma;
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	private void decode(FirmasExpModelo firmaDb, FirmasData firma) {
		try {
			if(firmaDb.getNumTarjeta() != null && !firmaDb.getNumTarjeta().isEmpty()) {
				String desencriptado = encdec.desencriptar(firmaDb.getNumTarjeta(), firmaDb.getKey().substring(4).substring(0, 8));
				firma.setNumTarjeta(desencriptado);
			}
		} catch (Exception e) {
			logger.debug("Falló decode firma "+firmaDb.getNombre()+" "+firma.getApellido());
		}
	}
	
	private void setEstatus(FirmasExpModelo firmaExp, FirmasData firma) {
		if(firmaExp.getVencimiento()!= null){
			try {
				
				Calendar actual = BasicFunctions.toCalendar(System.currentTimeMillis());
				Calendar vence = BasicFunctions.toCalendar(firmaExp.getVencimiento().getTime());
				
				if(actual.get(Calendar.YEAR)>vence.get(Calendar.YEAR)){
					firma.setEstatus("VENCIDA");
				}else if(actual.get(Calendar.YEAR)==vence.get(Calendar.YEAR) && actual.get(Calendar.MONTH)>vence.get(Calendar.MONTH)){
					firma.setEstatus("VENCIDA");
				}else{
					firma.setEstatus(firmaExp.getEstatusFirma());
				}
			} catch (Exception e) {
				logger.debug("Errro al verificar vencimiento",e);
			}
			
		}else{
			firma.setEstatus(firmaExp.getEstatusFirma());
		}
	}

	public List<FirmasData> findFirmas(String numAgencia) {
		List<FirmasExpModelo> listFirmas = repoFirmas.findByNumClienteAndEstatusRegistroOrderByIdDesc(numAgencia, FirmasExpModelo.REGISTRO_AC);
		
		if(listFirmas!=null && !listFirmas.isEmpty()) {
		
			List<FirmasData> tarjetasFirma = new ArrayList<FirmasData>();
			
			Map<Integer,FirmasDatosTitularVo> firmasTitular = null;
			try {
				firmasTitular = FirmasDatosTitularDao.searchByClient(numAgencia);
			} catch (Exception e) {
				e.printStackTrace();
			}
			
			
			for(FirmasExpModelo firmaDb : listFirmas) {
				
				FirmasData firma = transform(firmaDb);
				if("VI".equals(firma.getTipo()) || "CA".equals(firma.getTipo()) || "AX".equals(firma.getTipo())){
					if(firma.getEstatus().equals("ACTIVA")) {
						
						tarjetasFirma.add(firma);
						if(firmasTitular!=null && firmasTitular.containsKey(firma.getId())) {
							firma.setTitular(firmasTitular.get(firma.getId()));
						}
					}
				}
			}
			return tarjetasFirma.size() > 0 ? tarjetasFirma:null;
		}
		
		return null;
	}
}
