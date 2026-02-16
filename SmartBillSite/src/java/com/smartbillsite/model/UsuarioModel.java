/**
 * 
 */
package com.smartbillsite.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.List;

/**
 * @author Daniel Castro S.
 * 15/03/2018
 */
public class UsuarioModel implements Serializable {
	
    private static final long serialVersionUID = 1L;

    private String nombre;
    private String celular;
    private String email;
    private String password;
    private String token;
    
    @JsonProperty("tipoidentificacion")
    private String tipo;
    
    private String nit;
    private String logo;
    private List<FacturaModel> facturas;
    private List<FacturaModel> facturasEmpresa;
    private List<EmpresaModel> empresas;
    private List<FacturaModel> facturasRecientes;
            
    public UsuarioModel() {
        super();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }
    
    public List<FacturaModel> getFacturas() {
        return facturas;
    }

    public void setFacturas(List<FacturaModel> facturas) {
        this.facturas = facturas;
    }

    public List<FacturaModel> getFacturasEmpresa() {
        return facturasEmpresa;
    }

    public void setFacturasEmpresa(List<FacturaModel> facturasEmpresa) {
        this.facturasEmpresa = facturasEmpresa;
    }

    public List<EmpresaModel> getEmpresas() {
        return empresas;
    }

    public void setEmpresas(List<EmpresaModel> empresas) {
        this.empresas = empresas;
    }

    public List<FacturaModel> getFacturasRecientes() {
        return facturasRecientes;
    }

    public void setFacturasRecientes(List<FacturaModel> facturasRecientes) {
        this.facturasRecientes = facturasRecientes;
    }    
}