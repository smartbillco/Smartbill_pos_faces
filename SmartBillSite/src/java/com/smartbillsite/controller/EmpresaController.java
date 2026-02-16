/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.smartbillsite.controller;

import com.smartbillsite.comun.Constantes;
import com.smartbillsite.comun.Session;
import com.smartbillsite.model.EmpresaModel;
import com.smartbillsite.model.MensajeModel;
import com.smartbillsite.model.UsuarioModel;
import com.smartbillsite.service.EmpresaService;
import java.io.IOException;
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
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;

/** 
 * @author 
 * @date 
 */
@ManagedBean
@SessionScoped
public class EmpresaController implements Serializable {
       
    private EmpresaModel empresa;
    private EmpresaModel empresaReg;
    private EmpresaModel empresaEdit;
    private EmpresaService empresaSrv;
    private MensajeModel mensaje;
       
    /**
     * Constructor de la Clase
     */
    public EmpresaController(){        
        empresa = new EmpresaModel();
        empresaReg = new EmpresaModel();
        empresaEdit = new EmpresaModel();
        empresaSrv = new EmpresaService();
        mensaje = new MensajeModel();
    }

    public EmpresaModel getEmpresa() {
        return empresa;
    }

    public void setEmpresa(EmpresaModel empresa) {
        this.empresa = empresa;
    }

    public EmpresaModel getEmpresaReg() {
        return empresaReg;
    }

    public void setEmpresaReg(EmpresaModel empresaReg) {
        this.empresaReg = empresaReg;
    }

    public EmpresaModel getEmpresaEdit() {
        return empresaEdit;
    }

    public void setEmpresaEdit(EmpresaModel empresaEdit) {
        this.empresaEdit = empresaEdit;
    }

    public MensajeModel getMensaje() {
        return mensaje;
    }

    public void setMensaje(MensajeModel mensaje) {
        this.mensaje = mensaje;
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
     * Permite el acceso al sistema a una empresa
     * @return 
     */
    public String loginEmpresa(){
        FacesContext context = FacesContext.getCurrentInstance();
        HttpServletRequest origRequest = (HttpServletRequest)context.getExternalContext().getRequest();
        String contextPath = origRequest.getContextPath();
        mensaje = new MensajeModel();
        try{            
            if(empresa.getNit() != null && empresa.getEmail()!= null && empresa.getPassword() != null){                
                
                JSONObject jsonRespuesta = empresaSrv.loginEmpresa(empresa);
                if(jsonRespuesta.get("code").equals("1")){
                    // Se Redirecciona    
                    FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath  + "/empresa/homeEmpresa.xhtml");

                    //Consultar Empresa por nit
                    empresa.setToken(jsonRespuesta.get("msg").toString());
                    
                    EmpresaModel emp = empresaSrv.consultarEmpresa(empresa);                                        
                    UsuarioModel user = new UsuarioModel();
                    user.setToken(empresa.getToken());
                    user.setEmail(emp.getEmail());
                    user.setNombre(emp.getNombre());
                    user.setNit(emp.getNit());
                    user.setLogo(emp.getLogo());
                    user.setTipo(Constantes.EMPRESA);
                    
                    //Crear Sesion
                    this.putUserSession(user);
                    mensaje = new MensajeModel("Bienvenido!", Constantes.success);
                }else{
                    mensaje = new MensajeModel(jsonRespuesta.get("msg").toString(), Constantes.warning);
                }
                return "";                                
            }else{
                mensaje = new MensajeModel(Constantes.camposObligatorios, Constantes.danger);
                return "";
            }
        }
        catch (ParseException e) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            e.printStackTrace(printWriter);
            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        catch (Exception ex){
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        return ""; 
    }
    
    /**
     * Registrar Empresa
     * @return 
     */
    public String toRegistrarEmpresa(){
        FacesContext context = FacesContext.getCurrentInstance();
        HttpServletRequest origRequest = (HttpServletRequest)context.getExternalContext().getRequest();
        String contextPath = origRequest.getContextPath();
        try{
            empresaReg = new EmpresaModel();
            mensaje = new MensajeModel();
            FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath  + "/empresa/registrarEmpresa.xhtml");
        }catch (Exception ex){
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);

            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        return "";
    }
    
    /**
     * Registrar Empresa
     * @return 
     */
    public String registrarEmpresa(){        
        FacesContext context = FacesContext.getCurrentInstance();
        HttpServletRequest origRequest = (HttpServletRequest)context.getExternalContext().getRequest();
        String contextPath = origRequest.getContextPath();
        
        try{      
            mensaje = new MensajeModel();
            if(empresaReg.getNit() != null && empresaReg.getNombre() != null && empresaReg.getDireccion() != null && 
                empresaReg.getPais() != null && empresaReg.getContacto() != null && empresaReg.getTelefono()!= null && 
                empresaReg.getEmail() != null && empresaReg.getPassword() != null){
                
                JSONObject jsonRespuesta = empresaSrv.registrarEmpresa(empresaReg);
                
                // TODO: Se debe solucionar la respuesta del api REST
                if(jsonRespuesta.get("code") != null && jsonRespuesta.get("code").equals("1")){
                    empresaReg = new EmpresaModel();
                    // Se Redirecciona
                    FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath  + "/index.xhtml");
                    mensaje = new MensajeModel("Empresa registrada éxitosamente.", Constantes.success);
                }else{
                    if(jsonRespuesta.get("msg") != null){                        
                        // Se Redirecciona
                        FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath  + "/empresa/registrarEmpresa.xhtml");
                        mensaje = new MensajeModel(jsonRespuesta.get("msg").toString(), Constantes.danger);
                    }
                }                
                return "";
                                
            }else{
                // Se Redirecciona
                FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath  + "/index.xhtml");
                return "";
            }
        }
        catch (ParseException | IOException e) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            e.printStackTrace(printWriter);
            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        return "";
    }
    
    /**
     * Crea la sesion de usuario y establece el tiempo de session
     * @param userSession 
     */
    private void putUserSession(UsuarioModel userSession) throws Exception {
        HttpSession session = Session.getSession();               
        session.setAttribute(Constantes.USER_SESSION, userSession);
        
        //Tiempo de Session
        String politica = Constantes.TIEMPO_SESSION;
        if(Integer.parseInt(politica) > 0){
            session.setMaxInactiveInterval(Integer.parseInt(politica) * 60);
        }    
    }
    
    /**
     * Redirecciona a Editar Empresa
     * @return 
     */
    public String toEditarEmpresa(){        
        try{
            mensaje = new MensajeModel();
            HttpSession session = Session.getSession();
            UsuarioModel userSession = (UsuarioModel)session.getAttribute(Constantes.USER_SESSION);
            
            if(userSession.getTipo().equals(Constantes.EMPRESA)){
                
                EmpresaModel emp = new EmpresaModel();
                emp.setNit(userSession.getNit());
                emp = empresaSrv.consultarEmpresa(emp);                
                empresaEdit = emp;
                
                return "/empresa/editarEmpresa?faces-redirect=true";
            }
        }catch (Exception ex){
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);

            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        return "";
    }
    
    /**
     * Editar Empresa
     * @return 
     */
    public String editarEmpresa(){        
        FacesContext context = FacesContext.getCurrentInstance();
        HttpServletRequest origRequest = (HttpServletRequest)context.getExternalContext().getRequest();
        String contextPath = origRequest.getContextPath();
        
        try{    
            mensaje = new MensajeModel();
            if(empresaEdit.getNit() != null && empresaEdit.getNombre() != null && empresaEdit.getDireccion() != null && 
                empresaEdit.getPais() != null && empresaEdit.getContacto() != null && empresaEdit.getTelefono()!= null && 
                empresaEdit.getEmail() != null && empresaEdit.getPassword() != null){
                
                JSONObject jsonRespuesta = empresaSrv.registrarEmpresa(empresaEdit);
                
                // TODO: Se debe solucionar la respuesta del api REST
                if(jsonRespuesta.get("code") != null && jsonRespuesta.get("code").equals("1")){                    
                    // Se Redirecciona
                    FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath  + "/empresa/editarEmpresa.xhtml");
                    mensaje = new MensajeModel("Empresa modificada éxitosamente", Constantes.success);
                }else{
                    if(jsonRespuesta.get("msg") != null){
                        mensaje = new MensajeModel(jsonRespuesta.get("msg").toString(), Constantes.danger);
                    }
                }                
                return "";
            }else{
                return "";
            }
        }
        catch (ParseException | IOException e) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            e.printStackTrace(printWriter);
            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        return "";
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
            mensaje = new MensajeModel();
            FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath  + "/empresa/homeEmpresa.xhtml");            
        }catch (Exception ex){
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        return "";
    }
    
    public void facturacion(){
        try{
            empresaSrv.envioFacturaElectronica();
            //empresaSrv.envioFacturaElectronica_1();
        }catch(Exception ex){
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
        }        
    }
}

