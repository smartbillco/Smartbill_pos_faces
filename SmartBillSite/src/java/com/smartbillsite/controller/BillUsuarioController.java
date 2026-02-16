/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.smartbillsite.controller;

import com.smartbillsite.comun.Constantes;
import com.smartbillsite.comun.Session;
import com.smartbillsite.model.EmpresaModel;
import com.smartbillsite.model.EncabezadoModel;
import com.smartbillsite.model.FacturaModel;
import com.smartbillsite.model.UsuarioModel;
import com.smartbillsite.service.EmpresaService;
import com.smartbillsite.service.UsuarioService;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.servlet.http.HttpSession;

/**
 *
 * @author 
 * @date 
 */
@ManagedBean
@SessionScoped
public class BillUsuarioController implements Serializable {
    
    UsuarioModel usuario;
    FacturaModel facturaSel;
    EmpresaModel empresaSel;
    UsuarioService usuarioSrv;
    EmpresaService empresaSrv;
    
    /**
     * Constructor de la Clase
     */
    public BillUsuarioController(){        
        usuario = new UsuarioModel();
        facturaSel = new FacturaModel();
        empresaSel = new EmpresaModel();
        usuarioSrv = new UsuarioService();
        empresaSrv = new EmpresaService();
    }

    public UsuarioModel getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioModel usuario) {
        this.usuario = usuario;
    }

    public FacturaModel getFacturaSel() {
        return facturaSel;
    }

    public void setFacturaSel(FacturaModel facturaSel) {
        this.facturaSel = facturaSel;
    }

    public EmpresaModel getEmpresaSel() {
        return empresaSel;
    }

    public void setEmpresaSel(EmpresaModel empresaSel) {
        this.empresaSel = empresaSel;
    }
    
    /**
     * PostConstructor de la Clase
     */
    @PostConstruct
    public void init() {	
        try{            
            HttpSession session = Session.getSession();                    
            UsuarioModel userSession = (UsuarioModel)session.getAttribute(Constantes.USER_SESSION);
            usuario.setToken(userSession.getToken());
            consultarFacturas();
            consultarFacturasRecientes();
        }catch (Exception ex) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);            
        }
    }
    
    /**
     * Consulta las Facturas para un usuario     
     */
    public void consultarFacturas(){
        
        try{
            if(usuario.getToken()!= null){                
                usuario.setFacturas(usuarioSrv.consultarFacturas(usuario));
                
                // Se obtienen las empresas
                List<EmpresaModel> listaEmpresas = new ArrayList<>();                
                for(FacturaModel factura : usuario.getFacturas()){
                    
                    EmpresaModel empresa = new EmpresaModel();
                    empresa.setNit(factura.getEncabezado().getNit());
                    
                    if(!existeEmpresa(listaEmpresas, empresa)){
                        empresa = empresaSrv.consultarEmpresa(empresa);
                        listaEmpresas.add(empresa);
                    }
                }
                                
                // Se obtiene información de cada empresa
                for(EmpresaModel empresa : listaEmpresas){
                    List<FacturaModel> listaFacturas = this.obtenerFacturasEmpresa(empresa);
                    empresa.setCantFacturas(String.valueOf(listaFacturas.size()));
                    double total = 0;
                    for(FacturaModel factura : listaFacturas){
                        total = total + factura.getPie().getValorTotal();
                    }
                    empresa.setValorTotal(total);
                }                                                                
                usuario.setEmpresas(listaEmpresas);
            }
        }
        catch(Exception ex){
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
        }
    }
    
    /**
     * Consulta las Facturas Recientes para un usuario     
     */
    public void consultarFacturasRecientes(){
        
        try{
            if(usuario.getToken()!= null){
                
                List<FacturaModel> listaFacturas = new ArrayList<>();
                for(FacturaModel factura : usuarioSrv.consultarFacturasRecientes(usuario)){
                    
                    FacturaModel fac = new FacturaModel();
                    
                    EmpresaModel empresa = new EmpresaModel();
                    empresa.setNit(factura.getEncabezado().getNit());                    
                    empresa = empresaSrv.consultarEmpresa(empresa);                        
                    
                    EncabezadoModel encabezado = new EncabezadoModel();
                    encabezado.setNit(empresa.getNit());
                    encabezado.setNombre(empresa.getNombre());
                    encabezado.setLogo(empresa.getLogo());
                    
                    fac.setEncabezado(encabezado);
                    fac.setItems(factura.getItems());                    
                    fac.setPie(factura.getPie());
                    
                    listaFacturas.add(fac);                    
                }
                
                usuario.setFacturasRecientes(listaFacturas);
            }
        }
        catch(Exception ex){
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
        }
    }
    
    /**
     * Seleccionar Factura     
     * @param indice
     * @return 
     */
    public String seleccionarFactura(int indice){
        
        try{
            facturaSel = new FacturaModel();
            FacturaModel facturaSelececcionada = usuario.getFacturas().get(indice);            
            facturaSel = facturaSelececcionada;            
            return "";
        }        
        catch (Exception ex){
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
        }
        return "";
    }
    
    /**
     * Consultar las facturas de una empresa
     * @param empresa
     * @return 
     */
    public List<FacturaModel> obtenerFacturasEmpresa(EmpresaModel empresa){
        List<FacturaModel> listaFacturas = new ArrayList<>();
        for(FacturaModel factura : usuario.getFacturas()){
            if(factura.getEncabezado().getNit().equals(empresa.getNit()))
                listaFacturas.add(factura);
        }
        return listaFacturas;
    }
    
    /**
     * Consultar las facturas de una empresa determinada
     * @param nit 
     * @return  
     */
    public String consultarFacturasEmpresa(String nit){
        
        if(nit.equals("")) return "";
        
        List<FacturaModel> listaFacturas = new ArrayList<>();
        
        if(nit.equals("-1")){
            listaFacturas = usuario.getFacturas();
            empresaSel.setNit("");
            empresaSel.setNombre(null);
            
        }else{
            for(FacturaModel factura : usuario.getFacturas()){
                if(factura.getEncabezado().getNit().equals(nit))
                    listaFacturas.add(factura);
            }
            
            for(EmpresaModel empresa : usuario.getEmpresas()){
                if(empresa.getNit().equals(nit)){
                    empresaSel = empresa;
                    break;
                }
            }
        }
        usuario.setFacturasEmpresa(listaFacturas);
        
        return "/usuario/detalleUsuario?faces-redirect=true";
    }
    
    /**
     * Cambia la empresa del combo Empresa en Detalle Usuario
     * @return 
     */
    public String changeEmpresa( ){
        EmpresaModel emp = this.empresaSel;
        if(emp.getNit().equals("")){
            return consultarFacturasEmpresa("-1");
        }else{
            return consultarFacturasEmpresa(emp.getNit());
        }
    }
    
    /**
     * Valida si existe la empresa en la lista de empresas
     * @param lstEmpresas
     * @param empresa
     * @return 
     */
    private boolean existeEmpresa(List<EmpresaModel> lstEmpresas, EmpresaModel empresa) {
        for(EmpresaModel emp : lstEmpresas){
            if(emp.getNit().equals(empresa.getNit())){
                return true;
            }
        }
        return false;
    }
    
    /**
     * Redirecciona a Home
     * @return 
     */
    public String toHome(){        
        try{
            consultarFacturas();
            consultarFacturasRecientes();
            return "/usuario/homeUsuario?faces-redirect=true";
        }catch (Exception ex){
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
        }
        return "";
    }
}

