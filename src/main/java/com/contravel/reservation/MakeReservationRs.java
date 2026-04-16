package com.contravel.reservation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GeneralMessageError;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.HotelBean;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.data.app.HuespedInfo;
import com.contravel.database.logic.HConHuespedDao;
import com.contravel.database.logic.HConPosterioresDao;
import com.contravel.database.logic.HConReservationsDao;
import com.contravel.database.logic.StatusReservaEnum;
import com.contravel.database.logic.TipoHuespedEnum;
import com.contravel.globalizer.restel.reserva.output.ParametrosResReserva;
import com.contravel.globalizer.restel.reserva.output.RespuestaReserva;
import com.contravel.interfaces.MakeReservation;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.service.dao.restel.ReservaRestelDao;

public class MakeReservationRs implements MakeReservation {
	
	public static final Logger logger = Logger.getLogger(MakeReservationRs.class);
	
	private ReservaRestelDao reservaRestel = new ReservaRestelDao();
	
	public GenericResponse makeReservation(UsuarioSesion usuario, HotelBean hotel, HuespedInfo info){

		GenericResponse response = new GenericResponse(99,"Error Desconocido",true);

			try {
				Collection<RoomTypeBean> roomsType = hotel.getRoomsType().values();
				List<String> linList = new ArrayList<String>();
				
				for(RoomTypeBean roomT: roomsType){
					for(RoomBean room: roomT.getRooms()){
						
						
//						int cantidad = room.getCantidad();
//						for(int i = 0 ; i < cantidad; i++){
//							RegimenBean regimen = room.getRegimenSeleccionado();
//								linList.addAll(regimen.getCodigoRegimenLin());
//						}
						
						// unicamente se toma en cuenta la cantidad para saber si es el cuarto seleccionado
						int cantidad = room.getCantidad();
						if(cantidad > 0){
							RegimenBean regimen = room.getRegimenSeleccionado();
							linList.addAll(regimen.getCodigoRegimenLin());
						}
						
					}
				}
				
				
				RespuestaReserva result = reservaRestel.makeReserva(info,hotel, linList);

				if(result == null){
					response = new GenericResponse(11,"No se completo la reservacion", true);
				}else{
					ParametrosResReserva param = result.getParametros();
					
					if(!"00".equals(param.getEstado())){
						logger.debug(hotel.getIdHotel()+""+hotel.getName()+" "+(param.getError()!= null?param.getError().getDescripcion():"")+" "+param.getDatos());
							response = new GenericResponse(99, param.getError()!= null?param.getError().getDescripcion():param.getDatos(), true);
							response.setObjectResponse(response);
						
					} else {
						
						String refAg = null;
						if(info.getRefAgencia()!=null && !info.getRefAgencia().isEmpty()){
							refAg = info.getRefAgencia().replaceAll("-", "");
						}
						
						boolean insertReserva = HConReservationsDao.insertRecord(param.getNLocalizador(),HotelPlataformEnum.TYPE_RS.toInt(), usuario.getUsuario(),usuario.getAgencia().getReferencia(), refAg, usuario.getAgencia().getNombre(),
								StatusReservaEnum.STATUS_INPROGRESS,
								info.getSearch().getCheckIn(), info.getSearch().getCheckOut(), hotel.getIdHotel(),
								hotel.getName(), info.getSearch().getNumNomches(), hotel.getPrecioTotal(),
								hotel.getAvailStatus(), param.getDivisaTotal(), hotel.getPrecioNeto(), hotel.getPrecioAgencia(), param.getImporteTotalReserva(), hotel.getComision() ,
								hotel.getComisionCliente(),info.getFormaPago(),
								hotel.getCityName(), hotel.getCountry());
						
						if(!insertReserva){
							HConReservationsDao.insertRecord(param.getNLocalizador(),HotelPlataformEnum.TYPE_RS.toInt(), usuario.getUsuario(), usuario.getAgencia().getReferencia(), refAg, usuario.getAgencia().getNombre(),
									StatusReservaEnum.STATUS_INPROGRESS,
									info.getSearch().getCheckIn(), info.getSearch().getCheckOut(), hotel.getIdHotel(),
									hotel.getName(), info.getSearch().getNumNomches(), hotel.getPrecioTotal(),
									hotel.getAvailStatus(), param.getDivisaTotal(), hotel.getPrecioNeto(), hotel.getPrecioAgencia(), param.getImporteTotalReserva(), hotel.getComision() ,
									hotel.getComisionCliente(),info.getFormaPago(),
									hotel.getCityName(), hotel.getCountry());
						}
						
						
//						boolean cityInsert = HConReservationsDao.updateConcatData(param.getNLocalizador(), GlobalizerTypeEnum.TYPE_RS.toInt(), HConReservationsDao.FIELD_PARAMS, "CiudadNombre="+hotel.getCityName());
//						
//						if(!cityInsert){
//							HConReservationsDao.updateConcatData(param.getNLocalizador(), GlobalizerTypeEnum.TYPE_RS.toInt(), HConReservationsDao.FIELD_PARAMS, "CiudadNombre="+hotel.getCityName());
//						}
						
						//HConReservationsDao.updateConcatData(param.getNLocalizador(), GlobalizerTypeEnum.TYPE_RS.toInt(), HConReservationsDao.FIELD_PARAMS, "|ImgHotel="+hotel.getImageURL());
						
						boolean insertHuesped = HConHuespedDao.insertRecord(param.getNLocalizador()+"",HotelPlataformEnum.TYPE_RS.toInt(), usuario.getAgencia().getReferencia(), TipoHuespedEnum.TIPO_CLIENTE, info.getTitulo(), info.getNombre(), info.getApellido(), info.getEdad()+"", info.getEmail(),info.getTelefono(), "");
						
						if(!insertHuesped){
							HConHuespedDao.insertRecord(param.getNLocalizador()+"",HotelPlataformEnum.TYPE_RS.toInt(), usuario.getAgencia().getReferencia(), TipoHuespedEnum.TIPO_CLIENTE, info.getTitulo(), info.getNombre(), info.getApellido(), info.getEdad()+"", info.getEmail(), info.getTelefono(), "");
						}
						
						//TODO lista de respuestas en genericResponse
						response = new GenericResponse(0,"success",false);
						
						//CataConfirma conf = createConfirma(info,param,hotel);
						//CataCanPol canPol = conf.getCanPol();
						//conf.setGlobalizer(GlobalizerTypeEnum.TYPE_RS);
						String msgCancelar = info.getPoliticaCanc().getMensajeCanc(); //creaMensajeCancelacion(canPol);
						HConPosterioresDao.insertRecord(param.getNLocalizador()+"",HotelPlataformEnum.TYPE_RS.toInt(), "", info.getPoliticaCanc().getFechaLimiteDate(), msgCancelar, null, info.getPoliticaCanc().getPorcentajeGasto(), info.getPoliticaCanc().getHorasAntelacion(), info.getEmailAgencia());
						
						response.setObjectResponse2(param.getNLocalizador());
					}
				}
				
			} catch (Exception e) {
				// TODO Auto-generated catch block
				logger.debug("Fallo al realizar reservacion: "+e.getMessage());
				e.printStackTrace();
			}
		return response;
	}
	
//	private CataConfirma createConfirma(HuespedInfo info, ParametrosResReserva param, HotelBean hotel) {
//		CataConfirma conf = new CataConfirma();
////		try {
//			
//			//HConTempAltaVo tempAlta = HConTempAltaDao.searchTempAlta(info.getSearch().getCheckIn());
////			info.getPoliticaCanc().getMensajeCanc()
////			
////			Date fchImprimir = BasicFunctions.addDaysToDate(info.getSearch().getCheckIn(), -9);
////			Date fchImprimir2 = BasicFunctions.addDaysToDate(info.getSearch().getCheckIn(), -7);
////			
////			if(tempAlta != null){
////				fchImprimir = BasicFunctions.addDaysToDate(info.getSearch().getCheckIn(), (-1)*tempAlta.getDias());
////				fchImprimir2 = BasicFunctions.addDaysToDate(info.getSearch().getCheckIn(), (-1)*(tempAlta.getDias()-2));
////			}
////			
////			//info.getSearch();
////			CataCanPol can = new CataCanPol();
////			can.setFechaLimite(fchImprimir);
////
////			
////			can.setTimeBefore("00:00:00");
////			can.setDateBefore(BasicFunctions.dateToString(fchImprimir2, "yyyy-MM-dd"));
////			can.setPercentageCharged("100");
//			//can
//			conf.setIdentificador(param.getNLocalizador());
//			//conf.setCanPol(can);
////		} catch (ParseException e) {
////			logger.debug("error al crear CataConfirma");
////			e.printStackTrace();
////		} catch (DBDataAccessException e) {
////			logger.debug("error al crear CataConfirma fecha temporada Alta");
////			e.printStackTrace();
////		}
//		return conf;
//	}
//	
//    public String creaMensajeCancelacion(CataCanPol canPol){
//        String mensajeCan = "";
//        if (comparaFechaHoy(canPol.getDateBefore())) {
//            mensajeCan = "En caso de cancelar o modificar esta reserva a partir de las ";
//            mensajeCan += canPol.getTimeBefore();
//
//            mensajeCan += " horas (GMT -6) del día ";
//            //mensajeCan += "fecha " + dateBefore + " fecha";
//            mensajeCan += canPol.getFechaImprimir();
//            mensajeCan += " y hasta el check-in, se generar� un cobro del ";
//            mensajeCan += canPol.getPercentageCharged();
//            mensajeCan += "% sobre el importe de la primera noche.";
//        } else {
//            mensajeCan = "En caso de cancelar o modificar esta reserva, se generar� un cobro del ";
//            mensajeCan += canPol.getPercentageCharged();
//            mensajeCan += "% sobre el importe de la primera noche.";
//        }
//        return mensajeCan;
//    }
//    
//    public boolean comparaFechaHoy(String dateBefore)
//    {
//        Calendar fechaHoy = Calendar.getInstance();
//        fechaHoy.add(Calendar.DATE, 1);
//        Date man = fechaHoy.getTime();
//
//        if (man.before(fechaContravel(dateBefore))) {
//            //SOP System.out.println("true");
//            return true;
//        } else {
//            //SOP System.out.println("false");
//            return false;
//        }
//    }
//    
//    //En esta funcion se regresa la fecha que se le mostrara al cliente yyyyMMdd
//    private Date fechaContravel(String dateBefore)
//    {
//        Date fechaUpdateDate = new Date();
//        Calendar fechaUpdate = Calendar.getInstance();
//        Integer dia = (Integer) Integer.parseInt(dateBefore.substring(8));
//        Integer mes = (Integer) Integer.parseInt(dateBefore.substring(5, 7));
//        mes = mes - 1;
//        Integer ano = (Integer) Integer.parseInt(dateBefore.substring(0, 4));
//        //mensajeCan += "fecha1 " + dia + mes + ano + " fecha1";
//        fechaUpdate.set(ano, mes, dia);
//        //Fecha calculada para decir cuando debe ser con creditos y/o posteriores
//        fechaUpdate.add(Calendar.DATE, -2);
//        fechaUpdateDate.setTime(fechaUpdate.getTimeInMillis());
//        return fechaUpdateDate;
//    }
//	
	public String redirectOnError(GenericResponse response) {
		if(response != null){
			HttpSession session = FacesContextUtils.getSession();
			DatosGeneralesManaged form = (DatosGeneralesManaged)session.getAttribute("datosGenerales");
			GeneralMessageError error = new GeneralMessageError();
			error.setCodeError(response.getCodeError());
			error.setMessage(response.getMessage());
			error.setPageRedirect(GeneralMessageError.PAGE_BUSQUEDA);
			
			form.setMessage(error);
			response.getCodeError();
			return GeneralMessageError.PAGE_MESSAGES;
		}
		return "";
	}

	public String redirectOnSucces() {
		// TODO Auto-generated method stub
		return "success-reserva";
	}


}
