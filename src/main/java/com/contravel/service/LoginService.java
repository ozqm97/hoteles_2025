package com.contravel.service;

import java.util.List;

import org.apache.log4j.Logger;

import com.contravel.data.app.UsuarioSesion;
import com.contravel.database.logic.AdmAgenciaDao;
import com.contravel.database.logic.AdmAgenciaVo;
import com.contravel.database.logic.AdmUsuariosDao;
import com.contravel.database.logic.AdmUsuariosVo;
import com.contravel.exceptions.DBDataAccessException;

public class LoginService {
	
	public static final Logger logger = Logger.getLogger( LoginService.class );

	
	public static void addUserDB(UsuarioSesion usuario){
		try {
			//TODO recuperar infoImportante
			//HConUsuariosVo userVo = HConUsuariosDao.searchByUserName(usuario.getUsuario());
			
			List<AdmUsuariosVo> userList = AdmUsuariosDao.searchByUserName(usuario.getUsuario());
			
			if(userList==null){
				
				AdmUsuariosVo userInsert = new AdmUsuariosVo();
				userInsert.setCveUsuario(usuario.getUsuario());
				userInsert.setNomAgencia(usuario.getAgencia().getNombre());
				userInsert.setNomUsuario(usuario.getNombre());
				userInsert.setCveAgencia(usuario.getAgencia().getReferencia());
				userInsert.setCveRole(usuario.getInitRole());
				
				usuario.getRoles().add(usuario.getInitRole());
				
				AdmUsuariosDao.insertUser(userInsert);
				AdmUsuariosDao.insertRoleUser(userInsert);
				
				logger.info("Agregando usuario:"+usuario.getUsuario());
			}else{
				
				for(AdmUsuariosVo userVo:userList){
					usuario.getRoles().add(userVo.getCveRole());
				}
				
				//agrega bandera que activa icono informacion importante
				usuario.setInfoImportante(userList.get(0).getVistoInfImportante()==0);
			}
			
			// carga permisos de agencia
			List<AdmAgenciaVo> agencias = AdmAgenciaDao.searchByCve(usuario.getAgencia().getReferencia());
			if(agencias!=null){
				for(AdmAgenciaVo agencia:agencias){
					usuario.getRoles().add(agencia.getCveRole());
				}
			}
			
			//eliminar, se dejo temporalmente para evitar errores en soberon viajes
			if("100100".equals(usuario.getAgencia().getReferencia())){
				usuario.getAgencia().setAccesos(true);
        	}
			
		} catch (DBDataAccessException e) {
			logger.error(e.getMessage());
			e.printStackTrace();
		} catch (Exception e) {
			logger.error(e.getMessage());
			e.printStackTrace();
		}
	}
}
