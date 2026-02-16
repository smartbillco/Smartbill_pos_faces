/**
 * 
 */
package com.smartbillsite.model;

import java.io.Serializable;
import java.util.List;

/**
 * @author Daniel Castro S.
 * 15/03/2018
 */
public class EmpresaModel implements Serializable {
	
    private static final long serialVersionUID = 1L;

    private String idempresa;
    private String nit;
    private String nombre;
    private String direccion;
    private String pais;    
    private String telefono;
    private String contacto;
    private String logo;
    private String email;
    private String password;
    private String token;
    private String cantFacturas;
    private Double valorTotal;
    private List<FacturaModel> facturasEnviadas;
    private List<FacturaModel> facturasRecibidas;
    private List<EmpresaModel> empresasEnviadas;
    private List<EmpresaModel> empresasRecibidas;
    private List<FacturaModel> facturasEmpresa;
    private List<FacturaModel> facturasRecientes; 
    private int tipo;
        
    public EmpresaModel() {
        super();
    }

    public String getIdempresa() {
        return idempresa;
    }

    public void setIdempresa(String idempresa) {
        this.idempresa = idempresa;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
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

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    } 

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getCantFacturas() {
        return cantFacturas;
    }

    public void setCantFacturas(String cantFacturas) {
        this.cantFacturas = cantFacturas;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public List<FacturaModel> getFacturasEnviadas() {
        return facturasEnviadas;
    }

    public void setFacturasEnviadas(List<FacturaModel> facturasEnviadas) {
        this.facturasEnviadas = facturasEnviadas;
    }

    public List<FacturaModel> getFacturasRecibidas() {
        return facturasRecibidas;
    }

    public void setFacturasRecibidas(List<FacturaModel> facturasRecibidas) {
        this.facturasRecibidas = facturasRecibidas;
    }

    public List<EmpresaModel> getEmpresasEnviadas() {
        return empresasEnviadas;
    }

    public void setEmpresasEnviadas(List<EmpresaModel> empresasEnviadas) {
        this.empresasEnviadas = empresasEnviadas;
    }

    public List<EmpresaModel> getEmpresasRecibidas() {
        return empresasRecibidas;
    }

    public void setEmpresasRecibidas(List<EmpresaModel> empresasRecibidas) {
        this.empresasRecibidas = empresasRecibidas;
    }

    public List<FacturaModel> getFacturasEmpresa() {
        return facturasEmpresa;
    }

    public void setFacturasEmpresa(List<FacturaModel> facturasEmpresa) {
        this.facturasEmpresa = facturasEmpresa;
    }

    public int getTipo() {
        return tipo;
    }

    public void setTipo(int tipo) {
        this.tipo = tipo;
    }

    public List<FacturaModel> getFacturasRecientes() {
        return facturasRecientes;
    }

    public void setFacturasRecientes(List<FacturaModel> facturasRecientes) {
        this.facturasRecientes = facturasRecientes;
    }
}