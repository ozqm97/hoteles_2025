package com.contravel.iris;

import com.as.gds.web.service.LoginServiceException_Exception;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.lang.UserRoleEnum;
import com.contravel.utils.CallXMLs;

//LoginServiceException_Exception;
import java.math.BigDecimal;

/**
 *
 * @author Gaby
 */
public class CreditoDaoJdbc extends CallXMLs
{
    private com.as.gds.web.service.creditmanagement.CreditManagementService portCredito = null;
    com.as.gds.web.service.LoginService portLogin = null;

    private String loginIris(String usua, String contra)
    {

        String uuid = "";
        Boolean pasa = false;

        /* start web service invocation --*/
        try {
            //SOP System.out.println("antes del try1");
        	if(portLogin==null){
	            com.as.gds.web.service.LoginServiceService service = new com.as.gds.web.service.LoginServiceService();
	            //SOP System.out.println("antes del try2");
	            portLogin = service.getLoginServicePort();
        	}
            //SOP
            System.out.println("antes del try3" + portLogin.toString());
            //initialize WS operation arguments here
            com.as.gds.web.service.LoginRequest arg0 = null;
            //SOP System.out.println("antes del try4");
            arg0 = new com.as.gds.web.service.LoginRequest();
            //SOP System.out.println("antes del try5");
            arg0.setLogin(usua);
            //SOP System.out.println("antes del try6");
            arg0.setPassword(contra);
            //SOP System.out.println("antes del try7");
            //process result here
            //SOP
            System.out.println("Arg0 = " + arg0.toString());
            //SOP System.out.println("antes del try8");
            com.as.gds.web.service.LoginResponse result = portLogin.doLogin(arg0);
            uuid = result.getUuid();

        } catch (Exception ex) {
            //SOP
            System.out.println("fallo-1 " + ex.getMessage());
            portLogin = null;
            pasa = false;
            //handle custom exceptions here
            }
        /* end web service invocation --*/

        return uuid;
    }

    /**
     * 
     * @param usuario
     * @param contrasena
     * @return
     */
    public UsuarioSesion loginIris1(String usuario, String contrasena)
    {
        String uuid = "";
        UsuarioSesion usu = new UsuarioSesion();
        usu.setUsuario(usuario);
        usu.setPassword(contrasena);
        /* start web service invocation --*/
        try {
            //SOP System.out.println("antes del try1");

        	if(portLogin==null){
	            com.as.gds.web.service.LoginServiceService service = new com.as.gds.web.service.LoginServiceService();
	            //SOP System.out.println("antes del try2");
	            portLogin = service.getLoginServicePort();
        	}
            //SOP 
            //initialize WS operation arguments here
            com.as.gds.web.service.LoginRequest arg0 = null;
            //SOP System.out.println("antes del try4");
            arg0 = new com.as.gds.web.service.LoginRequest();
            //SOP System.out.println("antes del try5");
            arg0.setLogin(usu.getUsuario());
            //SOP System.out.println("antes del try6");
            arg0.setPassword(usu.getPassword());
            //SOP System.out.println("antes del try7");
            //process result here
            //SOP
            //System.out.println("Arg0 = " + arg0.getLogin() + " " + arg0.getPassword());
            //SOP System.out.println("antes del try8");
            com.as.gds.web.service.LoginResponse result = portLogin.doLogin(arg0);
            uuid = result.getUuid();

          //SOP
			System.out.println("Uuid= " + result.getUuid());
			usu.setUuid(result.getUuid());
			//SOP
			usu.getAgencia().setEmail(result.getAgency().getEmail());
			//SOP
			usu.getAgencia().setNombre(result.getAgency().getName());
			//SOP
			System.out.println("Agencia Referencia= " + result.getAgency().getReference());
			usu.getAgencia().setReferencia(result.getAgency().getReference());
			//SOP
			/*System.out.println("Expirity= " + result.getExpirity().toString());
			usu.setExpira(result.getExpirity().toString());*/
			//SOP
			System.out.println("Nombre Vendedor= " + result.getUser().getFirstName() + " " + result.getUser().getLastName1());
			usu.setNombre(result.getUser().getFirstName());
			//SOP
			usu.setApellido(result.getUser().getLastName1());
			//SOP
			//System.out.println("Apellido2 Vendedor= " + response.getUser().getLastName2());
			//usu.getUsuario().setApellido2(response.getUser().getLastName2());
			//SOP
			System.out.println("Email Vendedor= " + result.getUser().getEmail());
			usu.getAgencia().setEmail(result.getUser().getEmail());
			//SOP System.out.println("antes del try9");
			


			if("100100".equals(result.getAgency().getReference())){
				usu.setInitRole(UserRoleEnum.TYPE_USUARIO_CONTRAVEL.toString());
			}else{
				usu.setInitRole(UserRoleEnum.TYPE_USUARIO_AGENCIA.toString());
			}
            
			usu.setPasa(true);
        } catch (LoginServiceException_Exception ex) {
            //SOP
            System.out.println("fallo0 " + ex.getMessage());
            //SOP
            System.out.println(usu.getUsuario());
            usu.setPasa(false);
            usu.setError(ex.getMessage());
            usu.setUsuario("");
            //SOP
            System.out.println(usu.getError());
            portLogin = null;
            //handle custom exceptions here
            }catch (Exception e) {
				e.printStackTrace();
				portLogin = null;
			}
        /* end web service invocation --*/
        return usu;
    }

    /**
     *
     * @param usua
     * @param contra
     * @param costo
     * @return
     */
    public boolean verificarCredito(String usua, String contra, java.math.BigDecimal costo)
    {
        Boolean res = false;
        String uuid = loginIris(usua, contra);

        System.out.println(uuid);
        /* start web service invocation --*/
        try {
        	if(portCredito == null){
	            com.as.gds.web.service.creditmanagement.CreditManagementServiceService service = new com.as.gds.web.service.creditmanagement.CreditManagementServiceService();
	            portCredito = service.getCreditManagementServicePort();
        	}
            //initialize WS operation arguments here
            com.as.gds.web.service.creditmanagement.ViewCreditRequestType viewCreditRequest = null;
            viewCreditRequest = new com.as.gds.web.service.creditmanagement.ViewCreditRequestType();
            viewCreditRequest.setUuid(uuid);
            //process result here
            com.as.gds.web.service.creditmanagement.ViewCreditResponseType result = portCredito.viewCredit(viewCreditRequest);

            //SOP System.out.println("ResultCredito = " + result.getCreditAmount());
            if (costo.compareTo(result.getCreditAmount()) == -1) {
                res = true;
            } else {
                res = false;
            }
        } catch (Exception ex) {
            //SOP
            System.out.println("fallo1 " + ex.getMessage());
            logger.debug("Falló al leer el credio"+usua);
            portCredito = null;
            res = false;
            //handle custom exceptions here
            }
        /* end web service invocation --*/

        return res;
    }
    
    /**
    *
    * @param usua
    * @param contra
    * @param costo
    * @return
    */
   public VerificaCredito verificarCredito(String usua, String contra, double costo)
   {
       String uuid = loginIris(usua, contra);
       VerificaCredito verifica = new VerificaCredito();

       /* start web service invocation --*/
       try {
	       	if(portCredito == null){
	            com.as.gds.web.service.creditmanagement.CreditManagementServiceService service = new com.as.gds.web.service.creditmanagement.CreditManagementServiceService();
	            portCredito = service.getCreditManagementServicePort();
	    	}
           //initialize WS operation arguments here
           com.as.gds.web.service.creditmanagement.ViewCreditRequestType viewCreditRequest = null;
           viewCreditRequest = new com.as.gds.web.service.creditmanagement.ViewCreditRequestType();
           viewCreditRequest.setUuid(uuid);
           //process result here
           com.as.gds.web.service.creditmanagement.ViewCreditResponseType result = portCredito.viewCredit(viewCreditRequest);

           //SOP System.out.println("ResultCredito = " + result.getCreditAmount());
           Double monto = result.getCreditAmount().doubleValue();
           System.out.println("Cuenta con monto credito: " + monto);
           if (costo > monto) {
        	   verifica.setCreditoSuficiente(false);
           } else {
        	   verifica.setCreditoSuficiente(true);
           }
           verifica.setCantidad(monto);
       } catch (Exception ex) {
           //SOP
           System.out.println("fallo1 " + ex.getMessage());
           logger.debug("Falló al leer el credio"+usua);
           portCredito = null;
           //handle custom exceptions here
        }
       /* end web service invocation --*/

       return verifica;
   }
   

    /**
     * 
     * @param usua
     * @param big
     * @return
     */
    public boolean reduceCredito(String usua, String contra, java.math.BigDecimal big, String identificador)
    {

        String uuid = loginIris(usua, contra);
        java.math.BigDecimal negativo = new BigDecimal("-1");
        big = big.multiply(negativo);
        /* start web service invocation --*/
        try {
        	if(portCredito == null){
	            com.as.gds.web.service.creditmanagement.CreditManagementServiceService service = new com.as.gds.web.service.creditmanagement.CreditManagementServiceService();
	            portCredito = service.getCreditManagementServicePort();
	    	}
            //initialize WS operation arguments here
            com.as.gds.web.service.creditmanagement.AddCreditRequestType addCreditRequest = null;
            addCreditRequest = new com.as.gds.web.service.creditmanagement.AddCreditRequestType();
            addCreditRequest.setAmount(big);
            addCreditRequest.setConcept("PAGO HOTEL No " + identificador);
            addCreditRequest.setUuid(uuid);
            //process result here
            com.as.gds.web.service.creditmanagement.AddCreditResponseType result = portCredito.addCredit(addCreditRequest);
            //SOP System.out.println("ResultCreditodespues de restar = " + result.getCreditAmount());
            //SOP
            System.out.println("ResultCreditodespues de restar = ");
        } catch (Exception ex) {
            //handle custom exceptions here
            //SOP
            System.out.println("fallo2 " + ex.getMessage());
            portCredito = null;
            return false;
            
        }
        /* end web service invocation --*/
        return true;
    }

    public boolean regresaCredito(String usua, String contra, java.math.BigDecimal big, String identificador)
    {
        String uuid = loginIris(usua, contra);
        /* start web service invocation --*/
        try {
        	if(portCredito == null){
	            com.as.gds.web.service.creditmanagement.CreditManagementServiceService service = new com.as.gds.web.service.creditmanagement.CreditManagementServiceService();
	            portCredito = service.getCreditManagementServicePort();
	    	}
            //initialize WS operation arguments here
            com.as.gds.web.service.creditmanagement.AddCreditRequestType addCreditRequest = null;
            addCreditRequest = new com.as.gds.web.service.creditmanagement.AddCreditRequestType();
            addCreditRequest.setAmount(big);
            addCreditRequest.setConcept("AJUSTA CREDITO PAGO HOTEL "+identificador);
            addCreditRequest.setUuid(uuid);

            //process result here
            com.as.gds.web.service.creditmanagement.AddCreditResponseType result = portCredito.addCredit(addCreditRequest);
            //SOP System.out.println("ResultCreditodespues de sumar = " + result.getCreditAmount());
            //SOP
            System.out.println("ResultCreditodespues de agrega = ");
        } catch (Exception ex) {
            //handle custom exceptions here
            //SOP
        	logger.debug(ex.getCause(),ex);
            System.out.println("fallo3 " + ex.getMessage());
            portCredito = null;
            return false;
        }
        /* end web service invocation --*/
        return true;
    }
}
