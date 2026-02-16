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
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import javax.servlet.http.HttpSession;
import org.json.simple.parser.ParseException;

/**
 *
 * @author 
 * @date 
 */
@ManagedBean
@SessionScoped
public class BillEmpresaController implements Serializable {
    
    EmpresaModel empresa;
    FacturaModel facturaSel;    
    EmpresaModel empresaSel;
    UsuarioService usuarioSrv;
    EmpresaService empresaSrv;
    
    /**
     * Constructor de la Clase
     */
    public BillEmpresaController(){        
        empresa = new EmpresaModel();
        facturaSel = new FacturaModel();
        empresaSel = new EmpresaModel();
        usuarioSrv = new UsuarioService();
        empresaSrv = new EmpresaService();
    }

    public EmpresaModel getEmpresa() {
        return empresa;
    }

    public void setEmpresa(EmpresaModel empresa) {
        this.empresa = empresa;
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
            empresa.setToken(userSession.getToken());
            consultarFacturasEnviadas();
            consultarFacturasRecibidas();
            consultarFacturasRecientes();
        }catch (Exception ex) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);            
        }
    }
    
    /**
     * Consulta las Facturas Enviadas de una Empresa     
     */
    public void consultarFacturasEnviadas(){
        
        try{
            if(empresa.getToken()!= null){                
                empresa.setFacturasEnviadas(empresaSrv.consultarFacturasEnviadas(empresa));
                
                // Se obtienen las empresas
                List<EmpresaModel> listaEmpresas = new ArrayList<>();                
                for(FacturaModel factura : empresa.getFacturasEnviadas()){
                    
                    EmpresaModel emp = new EmpresaModel();
                    emp.setNit(factura.getEncabezado().getNit());
                    
                    if(!existeEmpresa(listaEmpresas, emp)){
                        emp = empresaSrv.consultarEmpresa(emp);
                        listaEmpresas.add(emp);
                    }
                }
                                
                // Se obtiene información de cada empresa
                for(EmpresaModel emp : listaEmpresas){
                    List<FacturaModel> listaFacturas = this.obtenerFacturasEnviadasEmpresa(emp);
                    emp.setCantFacturas(String.valueOf(listaFacturas.size()));
                    double total = 0;
                    for(FacturaModel factura : listaFacturas){
                        total = total + factura.getPie().getValorTotal();
                    }
                    emp.setValorTotal(total);
                }                                                                
                empresa.setEmpresasEnviadas(listaEmpresas);
            }
        }
        catch (IOException e) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            e.printStackTrace(printWriter);
        } catch (ParseException ex) {
            Logger.getLogger(BillEmpresaController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    /**
     * Consulta las Facturas Recibidas de una Empresa
     */
    public void consultarFacturasRecibidas(){
        
        try{
            if(empresa.getToken()!= null){
                empresa.setFacturasRecibidas(empresaSrv.consultarFacturasRecibidas(empresa));
                
                // Se obtienen las empresas
                List<EmpresaModel> listaEmpresas = new ArrayList<>();                
                for(FacturaModel factura : empresa.getFacturasRecibidas()){
                    
                    EmpresaModel emp = new EmpresaModel();
                    emp.setNit(factura.getEncabezado().getNit());
                    
                    if(!existeEmpresa(listaEmpresas, emp)){
                        emp = empresaSrv.consultarEmpresa(emp);
                        listaEmpresas.add(emp);
                    }
                }
                                
                // Se obtiene información de cada empresa
                for(EmpresaModel emp : listaEmpresas){
                    List<FacturaModel> listaFacturas = this.obtenerFacturasRecibidasEmpresa(emp);
                    emp.setCantFacturas(String.valueOf(listaFacturas.size()));
                    double total = 0;
                    for(FacturaModel factura : listaFacturas){
                        total = total + factura.getPie().getValorTotal();
                    }
                    emp.setValorTotal(total);
                }                                                                
                empresa.setEmpresasRecibidas(listaEmpresas);
            }
        }
        catch (IOException e) {
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            e.printStackTrace(printWriter);
        } catch (ParseException ex) {
            Logger.getLogger(BillEmpresaController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    /**
     * Consulta las Facturas Recientes para un usuario     
     */
    public void consultarFacturasRecientes(){
        
        try{
            if(empresa.getToken()!= null){
                
                List<FacturaModel> listaFacturas = new ArrayList<>();
                for(FacturaModel factura : empresaSrv.consultarFacturasRecientes(empresa)){
                    
                    FacturaModel fac = new FacturaModel();
                    
                    EmpresaModel emp = new EmpresaModel();
                    emp.setNit(factura.getEncabezado().getNit());                    
                    emp = empresaSrv.consultarEmpresa(emp);
                    
                    EncabezadoModel encabezado = new EncabezadoModel();
                    encabezado.setNit(emp.getNit());
                    encabezado.setNombre(emp.getNombre());
                    encabezado.setLogo(emp.getLogo());
                    
                    fac.setEncabezado(encabezado);
                    fac.setItems(factura.getItems());                    
                    fac.setPie(factura.getPie());
                    
                    listaFacturas.add(fac);                    
                }
                
                empresa.setFacturasRecientes(listaFacturas);
            }
        }
        catch(IOException | ParseException ex){
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
        }
    }
    
    /**
     * Seleccionar Factura ya sea Enviada o Recibida     
     * @param indice
     * @return 
     */
    public String seleccionarFactura(int indice){
        
        try{
            facturaSel = new FacturaModel();
            FacturaModel facturaSelececcionada = empresa.getFacturasEmpresa().get(indice);            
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
     * Consultar las facturas enviadas de una empresa
     * @param emp
     * @return 
     */
    public List<FacturaModel> obtenerFacturasEnviadasEmpresa(EmpresaModel emp){
        List<FacturaModel> listaFacturas = new ArrayList<>();
        for(FacturaModel factura : empresa.getFacturasEnviadas()){
            if(factura.getEncabezado().getNit().equals(emp.getNit()))
                listaFacturas.add(factura);
        }
        return listaFacturas;
    }
    
    /**
     * Consultar las facturas enviadas de una empresa
     * @param emp
     * @return 
     */
    public List<FacturaModel> obtenerFacturasRecibidasEmpresa(EmpresaModel emp){
        List<FacturaModel> listaFacturas = new ArrayList<>();
        for(FacturaModel factura : empresa.getFacturasRecibidas()){
            if(factura.getEncabezado().getNit().equals(emp.getNit()))
                listaFacturas.add(factura);
        }
        return listaFacturas;
    }
    
    /**
     * Consultar las facturas enviadas de una empresa determinada
     * @param nit 
     * @return  
     */
    public String consultarFacturasEnviadasEmpresa(String nit){
        
        if(nit.equals("")) return "";
        
        List<FacturaModel> listaFacturas = new ArrayList<>();
        empresaSel.setTipo(1);
        
        if(nit.equals("-1")){
            listaFacturas = empresa.getFacturasEnviadas();
            empresaSel.setNit("");
            empresaSel.setNombre(null);
            
        }else{
            for(FacturaModel factura : empresa.getFacturasEnviadas()){
                if(factura.getEncabezado().getNit().equals(nit))
                    listaFacturas.add(factura);
            }
            
            for(EmpresaModel emp : empresa.getEmpresasEnviadas()){
                if(emp.getNit().equals(nit)){
                    empresaSel = emp;
                    break;
                }
            }
        }
        empresa.setFacturasEmpresa(listaFacturas);
        
        return "/empresa/detalleEmpresa?faces-redirect=true";
    }
    
    /**
     * Consultar las facturas recibidas de una empresa determinada
     * @param nit 
     * @return  
     */
    public String consultarFacturasRecibidasEmpresa(String nit){
        
        if(nit.equals("")) return "";
        
        List<FacturaModel> listaFacturas = new ArrayList<>();
        empresaSel.setTipo(2);
        
        if(nit.equals("-1")){
            listaFacturas = empresa.getFacturasEnviadas();
            empresaSel.setNit("");
            empresaSel.setNombre(null);
            
        }else{
            for(FacturaModel factura : empresa.getFacturasRecibidas()){
                if(factura.getEncabezado().getNit().equals(nit))
                    listaFacturas.add(factura);
            }
            
            for(EmpresaModel emp : empresa.getEmpresasRecibidas()){
                if(emp.getNit().equals(nit)){
                    empresaSel = emp;
                    break;
                }
            }
        }
        empresa.setFacturasEmpresa(listaFacturas);
        
        return "/empresa/detalleEmpresa?faces-redirect=true";
    }
    
    /**
     * Cambia la empresa del combo Empresa en Detalle Empresa
     * @return 
     */
    public String changeEmpresaEnviada( ){
        EmpresaModel emp = this.empresaSel;
        if(emp.getNit().equals("")){
            return consultarFacturasEnviadasEmpresa("-1");
        }else{
            return consultarFacturasEnviadasEmpresa(emp.getNit());
        }
    }
    
    /**
     * Cambia la empresa del combo Empresa en Detalle Empresa
     * @return 
     */
    public String changeEmpresaRecibida( ){
        EmpresaModel emp = this.empresaSel;
        if(emp.getNit().equals("")){
            return consultarFacturasRecibidasEmpresa("-1");
        }else{
            return consultarFacturasRecibidasEmpresa(emp.getNit());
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
            if(emp.getNit() != null && emp.getNit().equals(empresa.getNit())){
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
            consultarFacturasEnviadas();
            consultarFacturasRecibidas();
            consultarFacturasRecientes();
            return "/empresa/homeEmpresa?faces-redirect=true";
        }catch (Exception ex){
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
        }
        return "";
    }
}

