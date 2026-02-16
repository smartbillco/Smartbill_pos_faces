/**
 * 
 */
package com.smartbillsite.model;

import java.io.Serializable;

/**
 * @author Daniel Castro S.
 * 15/03/2018
 */
public class PieModel implements Serializable {
	
    private static final long serialVersionUID = 1L;

    private String impuesto;
    private Double valorTotal;
    private String cantidad;
    
    public PieModel() {
        super();
    }

    public String getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(String impuesto) {
        this.impuesto = impuesto;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getCantidad() {
        return cantidad;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }   
}
