package com.contravel.data.app;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import org.apache.axis.encoding.Base64;

import com.contravel.database.logic.config.HtsNotificacionesDao;
import com.contravel.database.logic.config.HtsNotificacionesVo;

public class UsuarioSesion implements Serializable
{

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
    private String uuid = null;
    private String nombre = null;
    private String apellido = null;
    private String expira = null;
    private String usuario = "";
    private String password = "";
    private String homo = "";
    private boolean pasa = false;
    private String error = "";
    private String ipLocal = "";
    private String ipRemote = "";
    
    private CataAgencia agencia = new CataAgencia();
    
    private List<String> roles = new ArrayList<String>();


    private String initRole;
    
    private List<HtsNotificacionesVo> notificaciones;
    
    private boolean infoImportante;


    /**
     *
     * @return
     */
    public String getError()
    {
        return error;
    }

    /**
     *
     * @param error
     */
    public void setError(String error)
    {
        this.error = error;
    }

    /**
     *
     * @return
     */
    public boolean isPasa()
    {
        return pasa;
    }

    /**
     * 
     * @param pasa
     */
    public void setPasa(boolean pasa)
    {
        this.pasa = pasa;
    }

    /**
     * 
     * @return
     */


    /**
     *
     * @return
     */
    public String getExpira()
    {
        return expira;
    }

    /**
     * 
     * @param expira
     */
    public void setExpira(String expira)
    {
        this.expira = expira;
    }

    /**
     *
     * @return
     */
    public CataAgencia getAgencia()
    {
        return agencia;
    }

    /**
     *
     * @param agencia
     */
    public void setAgencia(CataAgencia agencia)
    {
        this.agencia = agencia;
    }

    /**
     *
     * @return
     */
    public String getNombre()
    {
        return nombre;
    }

    /**
     *
     * @param nombre
     */
    public void setHomo(String homo)
    {
        this.homo = homo;
    }
    
    /**
    *
    * @return
    */
   public String getHomo()
   {
       return homo;
   }

   /**
    *
    * @param nombre
    */
   public void setNombre(String nombre)
   {
       this.nombre = nombre;
   }

 
    public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	
	public String getName(){
		return (nombre + " " +(apellido!=null?apellido:""));
	}
	
	public void setName(String name){
		
	}

	/**
     *
     * @return
     */
    public String getUuid()
    {
        return uuid;
    }

    /**
     *
     * @param uuid
     */
    public void setUuid(String uuid)
    {
        this.uuid = uuid;
    }

     /**
     *
     */
    public UsuarioSesion()
    {
        super();
    }

	public String getIpLocal() {
		return ipLocal;
	}

	public void setIpLocal(String ipLocal) {
		this.ipLocal = ipLocal;
	}

	public String getIpRemote() {
		return ipRemote;
	}

	public void setIpRemote(String ipRemote) {
		this.ipRemote = ipRemote;
	}

	public List<HtsNotificacionesVo> getNotificaciones() {
		return notificaciones;
	}

	public void setNotificaciones(List<HtsNotificacionesVo> notificaciones) {
		this.notificaciones = notificaciones;
	}
	
	public int getNumNotificaciones(){
		if(notificaciones != null){
			int numNotificaciones = 0;
			for(HtsNotificacionesVo notificacion:notificaciones){
				if(notificacion.getEstatus() == HtsNotificacionesDao.NotifiyStatusEnum.TYPE_NUEVO.toInt()){
					numNotificaciones++;
				}
			}
			
			return numNotificaciones;
			
		}
		return 0;
	}

	public boolean isInfoImportante() {
		return infoImportante;
	}

	public void setInfoImportante(boolean infoImportante) {
		this.infoImportante = infoImportante;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String pasword) {
		this.password = pasword;
	}

	public List<String> getRoles() {
		return roles;
	}

	public void setRoles(List<String> roles) {
		this.roles = roles;
	}

	public String getInitRole() {
		return initRole;
	}

	public void setInitRole(String initRole) {
		this.initRole = initRole;
	}
	
	@Override
	public String toString() {
		return usuario;
	}
	
	public String getUsuarioEncode() {
		
		String usr = "rxsjtoslki"+usuario;
		usr = Base64.encode(usr.getBytes());
		
		return usr;
	}
	
	public String getPasswordEncode() {
		
		String psw = "xmjkfieyug"+password;
		psw = Base64.encode(psw.getBytes());
		return psw;
	}
}
   
