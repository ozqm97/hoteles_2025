package com.contravel.api.royal;

import org.apache.log4j.Logger;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import com.contravel.database.logic.HTSConexionesDao;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.managed.LoginManaged;

public class LoginService {
	public static final Logger logger = Logger.getLogger(LoginService.class);
	public LoginResponse login(String username, String password) {
		LoginResponse errorResponse = new LoginResponse();
		try {
			HTSConexionesVo conexion = HTSConexionesDao.searchByParametro("CONEXION_ROYAL");

			if (conexion == null) {
				errorResponse.setStatus(false);
				errorResponse.setMessage("No se encontró la configuración para la conexion de base de datos");
				return errorResponse;
			}
			String api = conexion.getParameters();

			RestTemplate resTemplate = new RestTemplate();
			LoginRequest request = new LoginRequest(username, password);

			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.APPLICATION_JSON);

			HttpEntity<LoginRequest> entity = new HttpEntity<LoginRequest>(request, headers);

			ResponseEntity<LoginResponse> response = resTemplate.exchange(api, HttpMethod.POST, entity,
					LoginResponse.class);
			return response.getBody();
		}catch (Exception e) {
			errorResponse.setStatus(false);
			errorResponse.setMessage(e.getMessage());
			logger.error("Error " + e.getMessage());
			return errorResponse;
		}

	}
}
