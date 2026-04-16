package com.contravel.service.dao.hoteldo;

import java.util.Map;

import org.apache.log4j.Logger;
import org.tempuri.HotelAF;
import org.tempuri.MealPlan;
import org.tempuri.Room;
import org.tempuri.xml.hd.hotelraterules.hotelrate.room.mealplan.RateDetail;

import com.contravel.data.PlanComidaEnum;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomStateEnum;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.hd.RoomBeanHotelDo;
import com.contravel.data.hd.RoomTypeBeanHotelDo;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.service.RateService;
import com.contravel.utils.BasicFunctions;

public class ResponseOperations {

	public static final Logger logger = Logger.getLogger(ResponseOperations.class);

	public Map<String, RoomTypeBean> extractRooms(HotelAF h, Map<String, RoomTypeBean> roomMap, SearchVo params) {

		Room[] rooms = h.getRooms();

		for (Room roomWs : rooms) {
			RoomTypeBean roomtype = new RoomTypeBeanHotelDo();
			roomtype.setCantidadMax(1);
			roomtype.setMaxPersonas(roomWs.getCapacityTotal());
			roomtype.setMaxAdultos(roomWs.getCapacityAdults());
			roomtype.setMaxChild(roomWs.getCapacityKids());

			roomWs.getId();

			MealPlan[] mealPlans = roomWs.getMealPlans();

			// Crea el cuarto
			RoomBeanHotelDo room = new RoomBeanHotelDo();
			room.setId(roomWs.getId());
			room.setTipoCuarto(roomWs.getName());
			// Se actualiza despues de obtener los planes de comida
			room.setPrecioNeto(0.0);
			room.setPrecioPublico(0.0);

			// TODO pendiente ver como poner el estatus
			room.setAvailStatus(RoomStateEnum.AVAILABLE);

			// se obtiene la lista de planes de comida
			if (mealPlans != null) {

				for (MealPlan plan : mealPlans) {

					RegimenBean regimen = new RegimenBean();
					regimen.setPrecioNeto(plan.getTotal());
					regimen.setPrecioPublico(plan.getAgencyPublic().getAgencyPublic());
					// regimen.setCodeAdults(plan.getId());
					// regimen.setDescAdultos(r.getMealplanname());
					// regimen.setCodeChildren(r.getMealplan());
					// regimen.setDescChildren(r.getMealplanname());
					regimen.setDescPlanComida(plan.getName());
					regimen.setDiasAdultos(PlanComidaEnum.TODOS_DIAS);
					regimen.setDiasChildren(PlanComidaEnum.TODOS_DIAS);
					regimen.setCodeReg(BasicFunctions.removeTildes(plan.getName()));

					if (plan.getPromotions() != null && plan.getPromotions().length > 0) {
						regimen.setPromoId(plan.getPromotions()[0].getId() + "");
						regimen.setDescPromo(plan.getPromotions()[0].getDescription());
						regimen.setPrecioSinPromo(plan.getNormal());
					}
					// room.setCantidad(1);

					regimen.setIncluded("N");
					RegimenBean regSelect = room.getRegimenSeleccionado();
					if (regSelect == null) {
						regimen.setIncluded("Y");
						room.setRegimenSeleccionado(regimen);
					} else if (regSelect.getPrecioPublico() > regimen.getPrecioPublico()) {
						regSelect.setIncluded("N");
						regimen.setIncluded("Y");
						room.setRegimenSeleccionado(regimen);

					}
					room.getRegimenes().put(
							BasicFunctions.removeTildes(regimen.getDescPlanComida()) + "-" + regimen.getCodeReg(),
							regimen);
				}
			} else {
				continue;
			}

			room.setDescripcion(roomWs.getDescription());
			roomtype.getRooms().add(room);

			roomMap.put(room.getId(), roomtype);
		}

		RoomBean roomBeanLast = null;

		for (RoomTypeBean type : roomMap.values()) {
			RoomBean roomBean = type.getRooms().get(0);

			if (roomBeanLast == null) {
				roomBean.setCantidad(1);
				roomBeanLast = roomBean;
			} else if (roomBean.getRegimenSeleccionado().getPrecioPublico() < roomBeanLast.getRegimenSeleccionado()
					.getPrecioPublico()) {
				roomBean.setCantidad(1);
				roomBeanLast.setCantidad(0);
				roomBeanLast = roomBean;
			} else {
				roomBean.setCantidad(0);
			}
		}

		return roomMap;
	}

	public Double getCategory(String category) {
		if ("S1".equalsIgnoreCase(category)) {
			return 1.0;
		} else if ("S15".equalsIgnoreCase(category)) {
			return 1.5;
		} else if ("S2".equalsIgnoreCase(category)) {
			return 2.0;
		} else if ("S25".equalsIgnoreCase(category)) {
			return 2.5;
		} else if ("S3".equalsIgnoreCase(category)) {
			return 3.0;
		} else if ("S35".equalsIgnoreCase(category)) {
			return 3.5;
		} else if ("S4".equalsIgnoreCase(category)) {
			return 4.0;
		} else if ("S45".equalsIgnoreCase(category)) {
			return 4.5;
		} else if ("S5".equalsIgnoreCase(category)) {
			return 5.0;
		} else if ("S55".equalsIgnoreCase(category)) {
			return 5.5;
		} else if ("S6".equalsIgnoreCase(category)) {
			return 6.0;
		}
		return 1.0;

	}

	public static void asignaPrecioPublico(RegimenBean regimen,
			org.tempuri.xml.hd.quotehotels.hotel.room.mealplan.ratedetail.RateDetail detail,
			DatosGeneralesManaged datosGenerales) {
//		Double comisionAgencia = datosGenerales.getComisionHoteldo();
//		Double comisionHoteldoDefault = VariablesApp.getComisionAgenciaDefault();
//		
//		//Double comisionDefault = VariablesApp.getComisionAgenciaDefault();
//		Double comisionContravel = VariablesApp.getComsionContravel();
//		
//		
//		Double comisionTotal = BasicFunctions.getDecimal(2, (((detail.getTotal() / detail.getAgencyPublic().getAgencyPublic())-1)*(-100)));
//		
////		if(h.getName().indexOf("Estefa")>0){
////			System.out.println();
////		}
//		
////		if(comisionTotal.intValue() > ((comisionContravel.intValue()-3)+comisionDefault.intValue())){
////			comisionContravel = comisionTotal - comisionDefault;
////		}else{
////			comisionContravel = comisionContravel-3;
////		}
//		
//		if(comisionTotal.intValue() > comisionHoteldoDefault.intValue()+2){
//			comisionContravel = comisionTotal - comisionHoteldoDefault;
//		}else{
//			comisionContravel = 2d;
//		}
//		
//		/*Calculo de comsion contravel*/
//		
//			comisionContravel = comisionContravel(comisionContravel);
//		
//		/* Fin de Calculo de comsion contravel*/	
//			
//			
//		/**              Neto * 100
//		 * Publico = ----------------
//		 *            PorcentajeNeto
//		 */
//		
//		Double precioDefault = detail.getTotal()*100/(100-(comisionHoteldoDefault+comisionContravel));
//			//Double precioDefault = plan.getAgencyPublic().getAgencyPublic();
//		Double precioAgencia = detail.getTotal()+((precioDefault*comisionContravel)/100);
//			
//		regimen.setPrecioNetoAgencia(BasicFunctions.getDecimal(2,precioAgencia/detail.getRoomsCount()));
//			
//		regimen.setPrecioPublico(BasicFunctions.getDecimal(2, (precioAgencia/detail.getRoomsCount())*100/(100 - comisionAgencia)));
//		
//		//return BasicFunctions.getDecimal(2,  ((detail.getTotal()/detail.getRoomsCount())*100/(100 - (comisionContravel+comisionAgencia) )));

		regimen.setPrecioNetoAgencia(
				RateService.addCommission(regimen.getPrecioNeto(), datosGenerales.getComisionContravel()));
		// regimen.setPrecioPublico(RateService.publicRateAgency(regimen.getPrecioNetoAgencia(),
		// datosGenerales.getComisionHoteldo()));
		regimen.setPrecioPublico(RateService.addBankCharge(
				RateService.publicRateAgency(regimen.getPrecioNetoAgencia(), datosGenerales.getComisionHoteldo()),
				datosGenerales.getCargoServicioElegido()));

	}

	/**
	 * Metodo creado para obtener el precio publico de RateRules realiza lo mismo
	 * que obtienePrecioPublico()
	 * 
	 * @param detail
	 * @param datosGenerales
	 */
	public static void asignaPrecioPublicoRateRules(RegimenBean regimen, RateDetail detail,
			DatosGeneralesManaged datosGenerales) {

//		Double comisionAgencia = datosGenerales.getComisionHoteldo();
//		Double comisionHoteldoDefault = VariablesApp.getComisionAgenciaDefault();
//		
//		//Double comisionDefault = VariablesApp.getComisionAgenciaDefault();
//		Double comisionContravel = VariablesApp.getComsionContravel();
//		
//		
//		Double comisionTotal = BasicFunctions.getDecimal(2, (((detail.getTotal() / detail.getAgencyPublic().getAgencyPublic())-1)*(-100)));
//		
////		if(h.getName().indexOf("Estefa")>0){
////			System.out.println();
////		}
//		
////		if(comisionTotal.intValue() > ((comisionContravel.intValue()-3)+comisionDefault.intValue())){
////			comisionContravel = comisionTotal - comisionDefault;
////		}else{
////			comisionContravel = comisionContravel-3;
////		}
//		
//		if(comisionTotal.intValue() > comisionHoteldoDefault.intValue()+2){
//			comisionContravel = comisionTotal - comisionHoteldoDefault;
//		}else{
//			comisionContravel = 2d;
//		}
//		
//		/*Calculo de comsion contravel*/
//		
//			comisionContravel = comisionContravel(comisionContravel);
//		
//		/* Fin de Calculo de comsion contravel*/	
//			
//			
//		/**              Neto * 100
//		 * Publico = ----------------
//		 *            PorcentajeNeto
//		 */
//		
//		Double precioDefault = detail.getTotal()*100/(100-(comisionHoteldoDefault+comisionContravel));
//			//Double precioDefault = plan.getAgencyPublic().getAgencyPublic();
//		Double precioAgencia = detail.getTotal()+((precioDefault*comisionContravel)/100);
//			
//		regimen.setPrecioNetoAgencia(BasicFunctions.getDecimal(2,precioAgencia/detail.getRoomsCount()));
//		
//		regimen.setPrecioPublico(BasicFunctions.getDecimal(2, (precioAgencia/detail.getRoomsCount())*100/(100 - comisionAgencia)));
//		
////		Double comisionAgencia = datosGenerales.getComisionHoteldo();
////		
////		Double comisionDefault = VariablesApp.getComisionAgenciaDefault();
////		Double comisionContravel = VariablesApp.getComsionContravel();
////		
////		Double comisionTotal = BasicFunctions.getDecimal(2, (((detail.getTotal() / detail.getAgencyPublic().getAgencyPublic())-1)*(-100)));
////		
////		if(comisionTotal.intValue() > ((comisionContravel.intValue()-3)+comisionDefault.intValue())){
////			comisionContravel = comisionTotal - comisionDefault;
////		}else{
////			comisionContravel = comisionContravel-3;
////		}
////		
////		/*Calculo de comsion contravel*/
////		
////			comisionContravel = comisionContravel(comisionContravel);
////	
////		/* Fin de Calculo de comsion contravel*/	
////		
////		
////		return  BasicFunctions.getDecimal(2, ((detail.getTotal()/detail.getRoomsCount())*100/(100 - (comisionContravel+comisionAgencia) )));
		if (detail.getRoomCount() > 0) {
			regimen.setPrecioNetoAgencia(
					RateService.addCommission(regimen.getPrecioNeto(), datosGenerales.getComisionContravel())
							/ detail.getRoomCount());
		} else {
			regimen.setPrecioNetoAgencia(
					RateService.addCommission(regimen.getPrecioNeto(), datosGenerales.getComisionContravel()));
		}
		regimen.setPrecioPublico(RateService.addBankCharge(
				RateService.publicRateAgency(regimen.getPrecioNetoAgencia(), datosGenerales.getComisionHoteldo()),
				datosGenerales.getCargoServicioElegido()));
	}

//	private static Double comisionContravel(Double comisionContravel){
//		
//		Double residuo = comisionContravel % Math.floor(comisionContravel);
//		if(comisionContravel >= 22){
//			comisionContravel = 20.0;
//		}else if(comisionContravel >= 16){
//			comisionContravel = 15.0;
//		}else if(comisionContravel >= 10){
//			comisionContravel = 8.0;
//		}else if(comisionContravel >= 5){
//			if(residuo > 0.98){
//				comisionContravel = Math.round(comisionContravel)*1.0;
//			}else{
//				comisionContravel = Math.floor(comisionContravel);
//			}
//		}
//		
//		return comisionContravel;
//	}

//	public static Double obtienePrecioPublicoDelNeto(Double precioNeto, Double precioPublicoOld, Double comisionAgencia, Double modificaComisionAgencia) {
//		
//		Double comisionTotal = BasicFunctions.getDecimal(2, (((precioNeto / precioPublicoOld)-1)*(-100)));
//		
//		Double comisionContravel = comisionTotal - comisionAgencia;
//
//		if(modificaComisionAgencia != null){
//			return  BasicFunctions.getDecimal(2, ((precioNeto)*100/(100 - (comisionContravel+modificaComisionAgencia) )));
//		}
//		
//		return precioPublicoOld;
//	}

//	public List<RegimenBean> extractRegimen(Boards boards){
//		List<RegimenBean> regimenes = new ArrayList<RegimenBean>();
//		
//		for(InclBoardTypeTypeB board:boards.getBoard()){
//			RegimenBean reg = new RegimenBean();
//			Double precio = board.getPrice() == null ? 0d :Double.parseDouble(BasicFunctions.changeStringDecimalFormat(board.getPrice()));
//			reg.setPrecio(precio);
//			reg.setIncluded(board.getIncluded());
//			reg.setIdAdults(board.getAdults().getID());
//			reg.setDescAdultos(board.getAdults().getDescription());
//			reg.setDiasAdultos(board.getAdults().getDays());
//			
//			reg.setIdChildren(board.getChildren().getID());
//			reg.setDescChildren(board.getChildren().getDescription());
//			reg.setDiasChildren(board.getChildren().getDays());
//			
//			regimenes.add(reg);
//		}
//		
//		return regimenes;
//	}
}