package com.contravel.iris;

import org.apache.log4j.Logger;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.lang.UserRoleEnum;
import com.gi.consolidador.ws.login.LoginErrorInfo;
import com.gi.consolidador.ws.login.LoginRequest;
import com.gi.consolidador.ws.login.LoginResponse;
import com.gi.consolidador.ws.login.LoginService_ServiceLocator;

public class LoginDao {
	
	public static final Logger logger = Logger.getLogger( LoginDao.class );
	
	private com.gi.consolidador.ws.login.LoginService_PortType portLogin;
	
	public UsuarioSesion login(String usuario, String contrasena){
		UsuarioSesion usu = new UsuarioSesion();
		usu.setUsuario(usuario);
		usu.setPassword(contrasena);
		/* start web service invocation --*/
		try {
		
			if(portLogin==null){
			    LoginService_ServiceLocator service = new LoginService_ServiceLocator(); 
			    portLogin = service.getLoginServicePort();
			}
			
			LoginRequest request = new LoginRequest(usu.getUsuario(), usu.getPassword());
			
			LoginResponse response = portLogin.doLogin(request);
			
			
			//SOP
			usu.setUuid(response.getUuid());
			//SOP
			usu.getAgencia().setEmail(response.getAgency().getEmail());
			//SOP
			usu.getAgencia().setNombre(response.getUuid());
			//SOP
			usu.getAgencia().setReferencia(response.getAgency().getReference());
			//SOP
			usu.setExpira(response.getExpirity().toString());
			//SOP
			usu.setNombre(response.getUser().getFirstName());
			//SOP
			usu.setApellido(response.getUser().getLastName1());
			usu.getAgencia().setEmail(response.getUser().getEmail());
			
			if(response.getUser().isAdminUser()){
				usu.setInitRole(UserRoleEnum.TYPE_ADMIN.toString());
			}else{
				usu.setInitRole(UserRoleEnum.TYPE_USUARIO_AGENCIA.toString());
			}
			if("100100".equals(response.getAgency().getReference())){
				usu.setInitRole(UserRoleEnum.TYPE_USUARIO_CONTRAVEL.toString());
			}
			
			usu.setPasa(true);
		    
		} catch (LoginErrorInfo ex) {
		    //SOP
			logger.error("fallo " + ex.getErrorType());
			//SOP
			logger.error(usu.getUsuario());
			usu.setPasa(false);
			usu.setError(ex.getFaultString());
			usu.setPassword("");
			//SOP
			logger.error(usu.getError());
			portLogin = null;
			
		} catch (Exception e) {
			logger.error(e.getMessage());
			e.printStackTrace();
			portLogin = null;
		}
	
	    return usu;
	}

}
