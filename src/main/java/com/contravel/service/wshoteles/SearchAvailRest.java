package com.contravel.service.wshoteles;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.CuartoVo;
import com.contravel.data.DisponibilidadResult;
import com.contravel.data.HotelFoto;
import com.contravel.data.SearchRequest;
import com.contravel.data.SearchVo;
import com.contravel.data.app.ChronoVo;
import com.contravel.data.hotel.avail.GeoLocation;
import com.contravel.data.hotel.avail.HotelAvail;
import com.contravel.data.hotel.avail.HotelAvailExt;
import com.contravel.data.hotel.avail.RegimenAvail;
import com.contravel.data.hotel.avail.RoomAvail;
import com.contravel.db.daos.HconServiciosDao;
import com.contravel.email.EmailUtils;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.service.RateService;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.FileHelperXML;
import com.google.gson.Gson;


@Service
public class SearchAvailRest implements SearchContravelAvail {

	public static String[] keyWords;
	
	private DatosGeneralesManaged datosGenerales;
	
	public static final Logger logger = Logger.getLogger(SearchAvailRest.class);
	
	private FileHelperXML fileXml = null; 
	
	public SearchAvailRest() {
		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlContravel/");
	}
	
	@Override
	public DisponibilidadResult invokeSearch(SearchRequest data, ChronoVo progress) {
		//DatosGeneralesManaged dataGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
		try{
			RestTemplate template = new RestTemplate();
			
			HttpHeaders requestHeaders = new HttpHeaders();
	        requestHeaders.setContentType(MediaType.APPLICATION_JSON);
	        requestHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			HttpEntity<SearchRequest> requestEntity = new HttpEntity<>(data, requestHeaders);
			ResponseEntity<DisponibilidadResult> response = template.exchange(VariablesApp.getConexiones().get("CONEXION_WSCON_REST").getValueParam("URL")+"/rest/availability", 
					HttpMethod.POST,
					requestEntity,
					  new ParameterizedTypeReference<DisponibilidadResult>(){});
			String fecha = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "ddMMMyyyyHHmmss").toUpperCase();
			
			String fileRequest = "Search"+data.getDestino()+"_"+fecha+"_RS.json";
			
			DisponibilidadResult resp = response.getBody();
			Gson gson = new Gson();
			fileXml.archivoXML1(gson.toJson(resp), fileRequest, true);
			
			
			return resp;
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<HotelAvailExt> fillHoteles(DisponibilidadResult result, SearchVo data) {
		datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
		
		List<HotelAvailExt> listaHoteles = new ArrayList<HotelAvailExt>();
		
		String discard = VariablesApp.getParameterInmediate("DISCARD");
		List<String> discardNames = new ArrayList<String>();
		if(discard != null){
			String[] splitdata = discard.split("\\|");
			for(String name : splitdata){
				discardNames.add(name);
			}
		}
		
		if(result != null && result.getHotel() != null){
			
			List<String> codes = new ArrayList<>();
			for(HotelAvail hotel : result.getHotel()){
				if(hotel.getPlataformaId() == HotelPlataformEnum.TYPE_LCI.toInt()){
					codes.add(hotel.getHotelId());
				}
			}
			
			Map<String, HotelFoto> mapImages =  HconServiciosDao.searchImages(null, codes.toArray(new String[0]));
			
			for(HotelAvail hotel : result.getHotel()){
				HotelAvailExt hotelA = new HotelAvailExt(hotel);
				
				if(mapImages.containsKey(hotel.getHotelId())){
					hotelA.setImageURL(mapImages.get(hotel.getHotelId()).getImagePath());
				}else{
					hotelA.setImageURL((hotel.getImageURL()!= null && !hotel.getImageURL().isEmpty()) ? hotel.getImageURL(): "/image/noHotel.gif");
				}
				String nombreS = hotel.getNombre()!=null?hotel.getNombre().trim():hotel.getNombre();
				String nameCompare = nameRules(nombreS);
				hotelA.setNombreCompare(nameCompare);
				
//				if("CLASSIC DIAGONAL".equals(hotel.getNombre())){
//					System.out.println("");
//				}
				//System.out.println(hotelA.getNombre());
				
				boolean bdiscard = false;
				for(String name:discardNames){
					if(name != null && !name.isEmpty() && nameCompare.contains(name.toUpperCase())){
						bdiscard = true;
					}
				}
				if(bdiscard){
					continue;
				}
				
				if(hotelA.getPlataforma() == HotelPlataformEnum.TYPE_RS){
					for(CuartoVo cuarto: data.getCuartos()){
						if(cuarto.getChild() > 0){
							for(Integer edad : cuarto.getListaEdades()){
								if(edad > hotelA.getMaxchildage()){
									hotelA.setReordenaChilds(true);
									hotelA.setMsgAlert("Edad maxima para niños:"+hotelA.getMaxchildage()+" años");
								}
							}
						}
					}
				}if(hotelA.getPlataforma() == HotelPlataformEnum.TYPE_HB){
					if("222318".equals(hotel.getHotelId())){
						logger.debug("Descartando hotel:"+hotel.getNombre());
						continue;
					}
				}
				
				if(hotel.getUbicacionGeo()!=null){
					GeoLocation geo = new GeoLocation(hotel.getUbicacionGeo().getLatitude(), hotel.getUbicacionGeo().getLongitude());
					
					hotelA.setUbicacionGeo(geo);
				}
				hotelA.setDistancia(hotel.getDistancia());
				
				Map<String, List<RoomAvail>> roomMap = new HashMap<String, List<RoomAvail>>();
				
				if(hotel.getCuarto()!=null){
				
					for(RoomAvail room : hotel.getCuarto()){
						
						for(RegimenAvail reg: room.getPlanAlimentos()){
						
							//RegimenAvail regA = new RegimenAvail();
//							if(reg==null){
//								System.out.println();
//							}
//							
//							if("JP059405".equals(hotel.getHotelId())){
//								System.out.println("");
//							}
							
//							regA.setClave(reg.getClave());
//							regA.setCodigoPlan(Arrays.asList(reg.getCodigoPlan()));
//							regA.setDescripcionPlan(reg.getDescripcionPlan());
//							regA.setMoneda(reg.getMoneda());
							double tipoCambio = getTipoCambio(reg.getMoneda());
							//PARCHE PARA TOMAR COMO TIPO DE CAMBIO EN RESTEL MXN ******** POR ALGUNA RAZON EN PRODUCCION EL TIPO DE CAMBIO, CAMBIA A USD MIENTRAS QUE EN DESARROLLO ESTA EN MXN******
							if(hotel.getPlataformaId() == 3) {
								tipoCambio = getTipoCambio("MXN");
							}
							
							//System.out.println(reg.getPrecioNeto()+" "+reg.getPrecioPublico()+" "+datosGenerales.getCargoServicioElegido()+" "+tipoCambio+" "+BasicFunctions.getDecimal(2, RateService.addBankCharge(reg.getPrecioPublico(),datosGenerales.getCargoServicioElegido())*tipoCambio));
							
//							regA.setPrecioNeto(BasicFunctions.getDecimal(2, reg.getPrecioNeto()*tipoCambio));
//							regA.setPrecioPublico(BasicFunctions.getDecimal(2, RateService.addBankCharge(reg.getPrecioPublico(),datosGenerales.getCargoServicioElegido())*tipoCambio));
//							regA.setPrecioSinPromo(BasicFunctions.getDecimal(2, reg.getPrecioSinPromo()*tipoCambio));
//							regA.setPrecioNetoAgencia(BasicFunctions.getDecimal(2, reg.getPrecioNetoAgencia()*tipoCambio));
//							regA.setPromoId(reg.getPromoId());
//							regA.setIncluido(reg.isSugerido());
							
							reg.setPrecioNeto(BasicFunctions.getDecimal(2, reg.getPrecioNeto()*tipoCambio));
							reg.setPrecioPublico(BasicFunctions.getDecimal(2, RateService.addBankCharge(reg.getPrecioPublico(),datosGenerales.getCargoServicioElegido())*tipoCambio));
							reg.setPrecioSinPromo(BasicFunctions.getDecimal(2, reg.getPrecioSinPromo()*tipoCambio));
							reg.setPrecioNetoAgencia(BasicFunctions.getDecimal(2, reg.getPrecioNetoAgencia()*tipoCambio));
							
							
							reg.setIncluido(reg.isSugerido());
							
						
							if(reg.isIncluido()){
								room.setRegimenSelect(reg);
							}
							
							//room.getRegimenList().add(regA);
						}
						
						if(roomMap.containsKey(room.getTipo())){
							roomMap.get(room.getTipo()).add(room);
						}else{
							List<RoomAvail> roomList = new ArrayList<RoomAvail>();
							roomList.add(room);
							roomMap.put(room.getTipo(), roomList);
						}
						
					}
				}else{
					logger.debug("Cuarto nulo:"+hotel.getNombre()+" "+hotel.getHotelId());
					
				}
				
				List<RoomAvail> roomList = new ArrayList<RoomAvail>();
				Map<String, List<RoomAvail>> roomMap2 = new HashMap<String, List<RoomAvail>>();
				
//				if(hotel.getNombre().startsWith("GRAND")){
//					System.out.println();
//				}
				
				for(String keyRoom:roomMap.keySet()){
					
					Double precioAux = 0.0;
					RoomAvail roomSelect = null;
					for(RoomAvail room: roomMap.get(keyRoom)){
						RegimenAvail reg = room.getRegimenSelect();
						if(precioAux == 0.0 || precioAux >  reg.getPrecioPublico()){
							precioAux = reg.getPrecioPublico();
							roomSelect = room;
						}
					}
					roomList.add(roomSelect);
					
				}
				hotelA.setCuarto(roomList);
				hotelA.setMapCuartos(roomMap);
				
				if(hotelA.getPrecioTotal()> 200000 && hotelA.getNumCuartos() == 1 && data.getNumNomches() == 1){
					logger.debug("Descartando Hotel, posible error en tarifa:"+hotelA);
					//EmailUtils.errorMsg("Hotel con tarifa muy alta:", "Verificar Hotel:"+hotelA);
				}else if(hotelA.getCuarto() == null || hotelA.getCuarto().isEmpty()){
					EmailUtils.errorMsg("Hotel sin cuartos:", "Verificar Hotel:"+hotelA);
				}else{
					listaHoteles.add(hotelA);
				}
			}
			
		}else if(result != null && result.getEstatus() != 0){
			logger.debug("Resultado con fallo:"+result.getEstatus());
		}
		
		return listaHoteles;
	}
	
	private String nameRules(String nombreS) {
		
		String name = BasicFunctions.removeWords(nombreS, keyWords).trim();
		
		return name;
	}

	private double getTipoCambio(String moneda) {
		if(moneda!=null && !moneda.isEmpty()){
			if("MXN".equals(moneda)){
				return 1;
			}else if("USD".equals(moneda)){
				return datosGenerales.getTipoCambio();
			}
		}
		return 0;
	}

}
