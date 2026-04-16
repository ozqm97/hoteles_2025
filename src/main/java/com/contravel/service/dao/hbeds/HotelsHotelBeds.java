package com.contravel.service.dao.hbeds;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import org.apache.log4j.Logger;

import com.contravel.common.utils.GenericResponse;
import com.contravel.db.daos.HbedsHotelesDao;
import com.contravel.db.daos.HbedsHotelesVo;
import com.contravel.db.daos.HbedsServiciosDao;
import com.contravel.exceptions.DBDataAccessException;
import com.contravel.globalizer.hotelbeds.hotels.Hotel;
import com.contravel.globalizer.hotelbeds.hotels.HotelsRS;
import com.contravel.globalizer.hotelbeds.hotels.Image;
import com.contravel.lang.ConnectionData;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;

public class HotelsHotelBeds extends ConnectionHttps {

	private FileHelperXML fileXml = null;
	private ConnectionData connection;
	private int from = 1;
	private int to = 1000;
	private int total = 0;

	public static final Logger logger = Logger.getLogger(HotelsHotelBeds.class);

	public HotelsHotelBeds() {
		fileXml = new FileHelperXML(VariablesApp.getRutaXML() + "xmlHotelBeds/HotelMaps/");
	}

	public List<String> getHotels() {

		try {
			if (connection == null) {
				connection = VariablesApp.getConnectHbContent();
			}

			do {
				logger.debug("Actualizando hoteles de: " + from +  "to" + to);
				String urlHttps = connection.getIp() + connection.getSID() + "/hotels?fields=all&language=CAS&from="
						+ from + "&to=" + to;
				GenericResponse response = invoke(urlHttps, "", "", METHOD_GET, null);

				String fileResponse = "Hotels_RS" + ".xml";
				fileXml.archivoBedsListXML(response.getResponseMessage(), fileResponse, true);

				if (response.getCodeError() == 200) {
					HotelsRS hoteles = (HotelsRS) TranslateXML.xmlToClass(response.getResponseMessage(),
							HotelsRS.class);
					total = Integer.parseInt(hoteles.getTotal());
					List<Hotel> hotelesList = new ArrayList<Hotel>();
					hotelesList.addAll(hoteles.getHotels().getHotel());
					for (int i = 0; i < hotelesList.size(); i++) {
						saveHotel(hotelesList.get(i));
						saveDescription(hotelesList.get(i));
						saveImagesBeds(hotelesList.get(i));
					}

					int residuo = total - to;
					if (residuo > 999) {
						from += 1000;
						to += 1000;
					} else if (to == total) {
						to = total + 1;
					} else {
						from += 1000;
						to = total;
					}

				}
			} while (to != (total + 1));
			System.out.println("SE GUARDARON TODOS LOS HOTELES EXITOSAMENTE");

		} catch (Exception e) {
			System.out.println("Error al procesar los hoteles: " + e.getMessage());
			logger.debug("Error al procesar los hoteles: " + e.getMessage());
		}
		return null;
	}

	public void saveHotel(Hotel hotel) {
		try {
			if (hotel != null) {
				String number = null;
				Integer roomNumber = null;
				HbedsHotelesVo hotelVo = HbedsHotelesDao.searchHotel(hotel.getCode());
				if (hotel.getPhones().getPhone().size() <= 0) {
					number = null;
				} else {
					if (hotel.getPhones().getPhone().size() > 2) {
						number = hotel.getPhones().getPhone().get(1).getPhoneNumber();
					} else {
						number = hotel.getPhones().getPhone().get(0).getPhoneNumber();
					}
				}

				if (hotel.getRooms() == null) {
					roomNumber = null;
				} else {
					roomNumber = hotel.getRooms().getRoom().size();
				}
				HbedsHotelesDao.insertHotel(hotel.getCode(), hotel.getName(), hotel.getCategoryCode(),
						hotel.getDestinationCode(), hotel.getZoneCode(), hotel.getCity(), hotel.getChainCode(),
						hotel.getLicense(), hotel.getCoordinates().getLatitude(), hotel.getCoordinates().getLongitude(),
						hotel.getAddress(), number, roomNumber);
			}
		} catch (DBDataAccessException e) {
			System.out.println(
					"Error al guardar el hotel " + hotel.getCode() + " - " + hotel.getName() + ": " + e.getMessage());
			logger.debug(
					"Error al guardar el hotel " + hotel.getCode() + " - " + hotel.getName() + ": " + e.getMessage());
		}
	}

	public void saveDescription(Hotel hotel) {
		try {
			if (hotel != null) {
				HbedsHotelesDao.insertDescripcion(hotel.getCode(), "CAS", hotel.getDescription());
			}
		} catch (Exception e) {
			logger.debug("Error al guardar Descripcion del Hotel " + hotel.getCode() + " - " + hotel.getName() + ": "
					+ e.getMessage());
		}
	}

	public void saveImagesBeds(Hotel hotel) {
		try {
			if (hotel != null) {
				if (hotel.getImages() != null) {
					int limit = 0;
					if (hotel.getImages().getImage().size() >= 10) {
						String startingWord = "GEN";
						Collections.sort(hotel.getImages().getImage(), new Comparator<Image>() {
							@Override
							public int compare(Image img1, Image img2) {
								String nombre1 = img1.getImageTypeCode();
								String nombre2 = img2.getImageTypeCode();
								if (nombre1.startsWith(startingWord) && !nombre2.startsWith(startingWord)) {
									return -1;
								} else if (!nombre1.startsWith(startingWord) && nombre2.startsWith(startingWord)) {
									return 1;
								} else {
									return nombre1.compareTo(nombre2);
								}
							}
						});
						limit = 10;
					} else {
						limit = hotel.getImages().getImage().size();
					}
					for (int i = 0; i < limit; i++) {

						HbedsServiciosDao.insertImage(hotel.getCode(),
								hotel.getImages().getImage().get(i).getImageTypeCode(),
								hotel.getImages().getImage().get(i).getOrder(),
								hotel.getImages().getImage().get(i).getVisualOrder(),
								hotel.getImages().getImage().get(i).getPath());
					}
				}
			}
		} catch (Exception e) {
			logger.debug("Error al guardar imagen del Hotel " + hotel.getCode() + " - " + hotel.getName() + ": "
					+ e.getMessage());
		}
	}

}
