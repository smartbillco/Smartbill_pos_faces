/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.smartbillsite.controller;

import com.smartbillsite.comun.Constantes;
import com.smartbillsite.comun.Session;
import com.smartbillsite.model.MensajeModel;
import com.smartbillsite.model.UsuarioModel;
import com.smartbillsite.service.UsuarioService;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.io.Writer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;

/**
 *
 * @author @date
 */
@ManagedBean
@SessionScoped
public class UsuarioController implements Serializable {

    private UsuarioModel usuario;
    private UsuarioModel usuarioReg;
    private UsuarioModel usuarioEdit;
    private UsuarioService usuarioSrv;
    private MensajeModel mensaje;

    /**
     * Constructor de la Clase
     */
    public UsuarioController() {
        usuario = new UsuarioModel();
        usuarioReg = new UsuarioModel();
        usuarioEdit = new UsuarioModel();
        usuarioSrv = new UsuarioService();
        mensaje = new MensajeModel();
    }

    public UsuarioModel getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioModel usuario) {
        this.usuario = usuario;
    }

    public UsuarioModel getUsuarioReg() {
        return usuarioReg;
    }

    public void setUsuarioReg(UsuarioModel usuarioReg) {
        this.usuarioReg = usuarioReg;
    }

    public UsuarioModel getUsuarioEdit() {
        return usuarioEdit;
    }

    public void setUsuarioEdit(UsuarioModel usuarioEdit) {
        this.usuarioEdit = usuarioEdit;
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
        try {

        } catch (Exception ex) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);

        }
    }

    /**
     * Acceder al Sistema
     *
     * @return
     */
    public String loginUsr() {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpServletRequest origRequest = (HttpServletRequest) context.getExternalContext().getRequest();
        String contextPath = origRequest.getContextPath();
        mensaje = new MensajeModel();

        try {
            if (usuario.getEmail() != null && usuario.getPassword() != null) {

                JSONObject jsonRespuesta = usuarioSrv.loginUsuario(usuario);

                if (jsonRespuesta.get("code").equals("1")) {

                    // 1️⃣ TOKEN
                    usuario.setToken(jsonRespuesta.get("msg").toString());
                    System.out.println("token: " + usuario.getToken());

                    // 2️⃣ CONSULTAR USUARIO REAL
                    UsuarioModel user = usuarioSrv.consultarUsuarioToken(usuario);

                    // 3️⃣ LLENAR OBJETO USUARIO
                    usuario.setNombre(user.getNombre());
                    usuario.setCelular(user.getCelular());
                    usuario.setEmail(user.getEmail());
                    usuario.setTipo(user.getTipo()); // viene como tipoidentificacion

                    // 4️⃣ AHORA SÍ CREAR SESIÓN
                    this.putUserSession(usuario);

                    mensaje = new MensajeModel("Bienvenido!", Constantes.success);

                    // 5️⃣ REDIRECCIONAR AL FINAL
                    FacesContext.getCurrentInstance()
                            .getExternalContext()
                            .redirect(contextPath + "/usuario/homeUsuario.xhtml");

                } else {
                    mensaje = new MensajeModel(jsonRespuesta.get("msg").toString(), Constantes.warning);
                }
            } else {
                mensaje = new MensajeModel(Constantes.camposObligatorios, Constantes.danger);
            }
        } catch (Exception e) {
            e.printStackTrace();
            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }

        return "";
    }

    /**
     * Cerrar Sesion
     *
     * @return
     */
    public String logoutUsr() {

        FacesContext context = FacesContext.getCurrentInstance();
        HttpServletRequest origRequest = (HttpServletRequest) context.getExternalContext().getRequest();
        String contextPath = origRequest.getContextPath();
        try {
            mensaje = new MensajeModel();
            HttpSession session = Session.getSession();
            session.invalidate();
            //return "/index?faces-redirect=true";
            FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath + "/index.xhtml");

        } catch (Exception ex) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);

            //context.addMessage("growldos", new FacesMessage(FacesMessage.SEVERITY_FATAL, Constantes.TITLE_MSJ_FATAL_ADMIN_GENERAL,  Constantes.BODY_MSJ_FATAL_ADMIN_GENERAL));
        }
        return "";
    }

    /**
     * Metodo encargado de realizar la Recuperacion de la Contraseña
     *
     * @return String
     */
    public String recuperarPassword() {
        try {
            mensaje = new MensajeModel();
            if (usuario.getEmail() != null) {

                if (usuarioSrv.recuperarPassword(usuario)) {
                    FacesContext context = FacesContext.getCurrentInstance();
                    HttpServletRequest origRequest = (HttpServletRequest) context.getExternalContext().getRequest();
                    String contextPath = origRequest.getContextPath();
                    FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath + "/index.xhtml");
                    mensaje = new MensajeModel("Restablecimiento de contraseña éxitoso.", Constantes.success);
                } else {
                    mensaje = new MensajeModel("Error al restablecer contraseña.", Constantes.danger);
                }
            } else {
                mensaje = new MensajeModel(Constantes.camposObligatorios, Constantes.success);
            }
        } catch (Exception ex) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);

            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        return "";
    }

    /**
     * Crea la sesion de usuario y establece el tiempo de session
     *
     * @param userSession
     */
    private void putUserSession(UsuarioModel userSession) {

        HttpSession session = (HttpSession) FacesContext
                .getCurrentInstance()
                .getExternalContext()
                .getSession(true);

        session.setAttribute(Constantes.USER_SESSION, userSession);

        System.out.println("=== SESION CREADA ===");
        System.out.println("ID SESION: " + session.getId());
        System.out.println("NOMBRE: " + userSession.getNombre());
        System.out.println("EMAIL: " + userSession.getEmail());
        System.out.println("TIPO: " + userSession.getTipo());
    }

    /**
     * Realiza las validaciones antes de realizar el cambio de contraseña
     *
     * @return
     */
    public String toCambioPassword() {
        try {
            mensaje = new MensajeModel();
            return "/usuario/cambiarPassword?faces-redirect=true";
        } catch (Exception ex) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        return "";
    }

    /**
     * Redirecciona a Login
     *
     * @return
     */
    public String login() {
        try {
            FacesContext context = FacesContext.getCurrentInstance();
            HttpServletRequest origRequest = (HttpServletRequest) context.getExternalContext().getRequest();
            String contextPath = origRequest.getContextPath();
            mensaje = new MensajeModel();
            FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath + "/index.xhtml");
        } catch (Exception ex) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);

            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        return "";
    }

    /**
     * Redirecciona a Registrar Usuario
     *
     * @return
     */
    public String toRegistrarUsuario() {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpServletRequest origRequest = (HttpServletRequest) context.getExternalContext().getRequest();
        String contextPath = origRequest.getContextPath();
        try {
            mensaje = new MensajeModel();
            usuarioReg = new UsuarioModel();
            FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath + "/usuario/registrarUsuario.xhtml");
            //return "/usuario/registrarUsuario?faces-redirect=true";
        } catch (Exception ex) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);

            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        return "";
    }

    /**
     * Registrar Usuario
     *
     * @return
     */
    public String registrarUsuario() {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpServletRequest origRequest = (HttpServletRequest) context.getExternalContext().getRequest();
        String contextPath = origRequest.getContextPath();

        try {
            mensaje = new MensajeModel();
            if (usuarioReg.getNombre() != null && usuarioReg.getCelular() != null && usuarioReg.getEmail() != null && usuarioReg.getPassword() != null) {

                JSONObject jsonRespuesta = usuarioSrv.registrarUsuario(usuarioReg);
                if (jsonRespuesta.get("code").equals("1")) {
                    // Envia mail de creación de usuario
                    usuarioSrv.enviarMailCreacionUsuario(usuarioReg);

                    // Se Redirecciona
                    usuarioReg = new UsuarioModel();
                    FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath + "/index.xhtml");
                    mensaje = new MensajeModel("Usuario registrado éxitosamente.", Constantes.success);
                } else {
                    // Se Redirecciona
                    FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath + "/usuario/registrarUsuario.xhtml");
                    mensaje = new MensajeModel(jsonRespuesta.get("msg").toString(), Constantes.danger);
                }
                return "";
            } else {
                return "";
            }
        } catch (ParseException | IOException e) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            e.printStackTrace(printWriter);
            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        } catch (Exception ex) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        return "";
    }

    /**
     * Redirecciona a Editar Usuario
     *
     * @return
     */
    public String toEditarUsuario() {
        try {
            mensaje = new MensajeModel();
            HttpSession session = Session.getSession();
            UsuarioModel userSession = (UsuarioModel) session.getAttribute(Constantes.USER_SESSION);

            if (userSession.getTipo().equals(Constantes.USUARIO)) {
                usuarioEdit = new UsuarioModel();
                usuarioEdit.setNombre(userSession.getNombre());
                usuarioEdit.setEmail(userSession.getEmail());
                usuarioEdit.setCelular(userSession.getCelular());
                usuarioEdit.setPassword(userSession.getPassword());
                return "/usuario/editarUsuario?faces-redirect=true";
            }
        } catch (Exception ex) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);

            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        return "";
    }

    /**
     * Editar Usuario
     *
     * @return
     */
    public String editarUsuario() {
        FacesContext context = FacesContext.getCurrentInstance();
        HttpServletRequest origRequest = (HttpServletRequest) context.getExternalContext().getRequest();
        String contextPath = origRequest.getContextPath();

        try {
            mensaje = new MensajeModel();
            if (usuarioEdit.getNombre() != null && usuarioEdit.getCelular() != null && usuarioEdit.getEmail() != null && usuarioEdit.getPassword() != null) {

                JSONObject jsonRespuesta = usuarioSrv.registrarUsuario(usuarioEdit);
                if (jsonRespuesta.get("code").equals("1")) {
                    // Se Redirecciona
                    FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath + "/usuario/editarUsuario.xhtml");
                    mensaje = new MensajeModel("Usuario modificado éxitosamente", Constantes.success);
                } else {
                    mensaje = new MensajeModel(jsonRespuesta.get("msg").toString(), Constantes.danger);
                }
                return "";
            } else {
                return "";
            }
        } catch (ParseException | IOException e) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            e.printStackTrace(printWriter);
            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        return "";
    }

    /**
     * Redirecciona a Home
     *
     * @return
     */
    public String toHome() {

        FacesContext context = FacesContext.getCurrentInstance();
        HttpServletRequest origRequest = (HttpServletRequest) context.getExternalContext().getRequest();
        String contextPath = origRequest.getContextPath();

        try {
            mensaje = new MensajeModel();
            //FacesContext.getCurrentInstance().getExternalContext().redirect(contextPath  + "/usuario/homeUsuario.xhtml");
            return "/usuario/homeUsuario.xhtml?faces-redirect=true";

        } catch (Exception ex) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
            mensaje = new MensajeModel(Constantes.errorInesperado, Constantes.danger);
        }
        return "";
    }
}
