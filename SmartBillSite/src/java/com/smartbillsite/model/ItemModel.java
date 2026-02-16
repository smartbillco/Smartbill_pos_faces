/**
 * 
 */
package com.smartbillsite.model;

import java.io.Serializable;

/**
 * @author Daniel Castro S.
 * 15/03/2018
 */
public class ItemModel implements Serializable {
	
    private static final long serialVersionUID = 1L;

    private String precio;
    private String impuesto;
    private String valorTotal;
    private String producto;
    private String cantidad;
    private String idProducto;
    
    public ItemModel() {
        super();
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public String getImpuesto() {
        return impuesto;
    }

    public void setImpuesto(String impuesto) {
        this.impuesto = impuesto;
    }

    public String getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(String valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public String getCantidad() {
        return cantidad;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    public String getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(String idProducto) {
        this.idProducto = idProducto;
    }
}
