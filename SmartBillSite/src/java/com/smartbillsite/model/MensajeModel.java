/**
 * 
 */
package com.smartbillsite.model;

import java.io.Serializable;

/**
 * @author Daniel Castro S.
 * 15/04/2018
 */
public class MensajeModel implements Serializable {
	
    private static final long serialVersionUID = 1L;

    private String texto;
    private String tipo;
    private boolean visible;
        
    public MensajeModel() {
        super();
        texto = null;
        tipo = null;
        visible = false;
    }
    
    public MensajeModel(String mensaje, String tipo) {
        this.texto = mensaje;
        this.tipo = tipo;
        visible = true;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }
}
