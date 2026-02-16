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
public class FacturaModel implements Serializable {
	
    private static final long serialVersionUID = 1L;

    private EncabezadoModel encabezado;
    private List<ItemModel> items;
    private PieModel pie;
    
    public FacturaModel() {
        super();
        encabezado = new EncabezadoModel();
    }

    public EncabezadoModel getEncabezado() {
        return encabezado;
    }

    public void setEncabezado(EncabezadoModel encabezado) {
        this.encabezado = encabezado;
    }

    public List<ItemModel> getItems() {
        return items;
    }

    public void setItems(List<ItemModel> items) {
        this.items = items;
    }

    public PieModel getPie() {
        return pie;
    }

    public void setPie(PieModel pie) {
        this.pie = pie;
    }
}
