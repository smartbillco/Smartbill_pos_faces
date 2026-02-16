/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.smartbillsite.controller;

import com.smartbillsite.comun.Constantes;
import com.smartbillsite.model.UsuarioModel;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.io.Writer;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 *
 * @author 
 * @date 
 */
@ManagedBean
@SessionScoped
public class HomeController implements Serializable {
       
    private UsuarioModel sessionData;
    
    /**
     * Constructor de la Clase
     */
    public HomeController(){        
        
    }

    /**
     * PostConstructor de la Clase
     */
    @PostConstruct
    public void init() {	
        try{            
                        
            
        }catch (Exception ex) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
            
        }
    }
    
    /**
     * Obtiene informacion de la session
     * @return 
     */
public UsuarioModel getSessionData() {

    HttpSession session = (HttpSession) FacesContext.getCurrentInstance()
            .getExternalContext()
            .getSession(false);

    if(session == null){
        return null;
    }

    UsuarioModel dataSession = (UsuarioModel) session.getAttribute(Constantes.USER_SESSION);

    if(dataSession != null){
        return dataSession;
    }

    return sessionData;
}


    /**
     * 
     * @param sessionData 
     */
    public void setSessionData(UsuarioModel sessionData) {
        this.sessionData = sessionData;
    }
    
    /**
     * Redirecciona a Home
     * @return 
     */
    public String toHome(){
        
        FacesContext context = FacesContext.getCurrentInstance();
        HttpServletRequest origRequest = (HttpServletRequest)context.getExternalContext().getRequest();
        String contextPath = origRequest.getContextPath();
        
        try{
            FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath  + "/home.xhtml");
        }catch (Exception ex){
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
        }
        return "";
    }
}

