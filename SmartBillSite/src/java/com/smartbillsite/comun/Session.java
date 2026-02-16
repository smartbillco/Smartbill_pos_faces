/**
 * 
 */
package com.smartbillsite.comun;

import com.smartbillsite.model.UsuarioModel;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.Serializable;

/**
 * @author Daniel Castro S.
 * 15/03/2018
 */
public class Session implements Serializable {

    /**
     * Obtener la sesion del sistema
     * @return HttpSession
     */
    public static HttpSession getSession() {
        return (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(false);
    }
       
    /**
     * Obtener request al sistema
     * @return HttpServletRequest
     */
    public static HttpServletRequest getRequest() {
        return (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
    }

    /**
     * Obtener datos del usuario en sesion
     * @return UsuarioDto
     */
    public static UsuarioModel getSessionData(){
        UsuarioModel usuSes;

        HttpSession session = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(false);
        usuSes = (UsuarioModel)session.getAttribute(Constantes.USER_SESSION);

        if(usuSes != null){
            return usuSes;
        }

        return null;
    }

    /**
     * Comprueba la existencia de un permiso para el usuario en sesion por el Codigo de Permiso
     * @param codigoPermiso
     * @return
     */
    public static boolean checkPermisoCodigo(String codigoPermiso){
         
        HttpSession session = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(false);
        UsuarioModel usuSes = (UsuarioModel)session.getAttribute(Constantes.USER_SESSION);

//        if(usuSes != null){
//            for(UsuarioXRol usuarioXRol : usuSes.getUsuario().getUsuarioXRolList()){
//                for(RolXPermiso rolXPrm : usuarioXRol.getIdRol().getRolXPermisoList()){
//                    if(rolXPrm.getIdPermiso().getCodigo().compareTo(codigoPermiso) == 0){
//                        return true;
//                    }
//                }
//            }
//        }
        return false;
    }

    /**
     * Comprueba la existencia de un permiso para el usuario en sesion por la Url de Acceso
     * @param urlAcceso
     * @return
     */
    public static boolean checkPermisoUrlAcceso(String urlAcceso){
        UsuarioModel usuSes;

        HttpSession session = (HttpSession) FacesContext.getCurrentInstance().getExternalContext().getSession(false);

        //Excluir Urls sin validacion de autorizacion
        if("/login.xhtml".compareTo(urlAcceso) == 0 || "/cambiarPassword.xhtml".compareTo(urlAcceso) == 0 || "/home.xhtml".compareTo(urlAcceso) == 0){
            return true;
        }

        if(session != null){
            usuSes = (UsuarioModel)session.getAttribute(Constantes.USER_SESSION);

            if(usuSes != null){
//                urlAcceso = urlAcceso.substring(0, urlAcceso.length()-6);
//                for(UsuarioXRol usuarioXRol : usuSes.getUsuario().getUsuarioXRolList()){
//                    for(RolXPermiso rolXPrm : usuarioXRol.getIdRol().getRolXPermisoList()){                        
//                        String urlPermiso = rolXPrm.getIdPermiso().getUrlAcceso();
//                        if(urlPermiso!=null && !urlPermiso.isEmpty()){
//                            if(urlPermiso.substring(0, urlAcceso.length()).compareToIgnoreCase(urlAcceso) == 0){
//                                return true;
//                            }
//                        }
//                    }                    
//                }
            }
        }
        return false;
    }
}