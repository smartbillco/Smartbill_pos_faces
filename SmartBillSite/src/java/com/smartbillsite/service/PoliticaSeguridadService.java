/**
 * 
 */
package com.smartbillsite.service;

import com.smartbillsite.comun.Constantes;
import java.io.Serializable;

/**
 * @author Daniel Castro S.
 * Created: 15/03/2018
 */
public class PoliticaSeguridadService implements Serializable{
	
    private static final long serialVersionUID = 1L;
    
    /**
     * Constructor de la Clase
     */
    public PoliticaSeguridadService(){
        
    }

    /**
     * Metodo para obtener una contraseña aleatoria para un usuario Reestablecer.     
     * @return string
     * @throws Exception 
     */
    public String obtenerContrasenaAleatoria() throws Exception {   
    	String claveAleatoria = null;
        try{
            int longitudMinima = 4;
            boolean requiereCaracteresEspeciales = false;
            boolean requiereMayusculasMinusculas = true;
            boolean requiereNumeros = true;

            String ESPECIALES = Constantes.ESPECIALES_PERMITIDOS;
            String MAYUSCULASMINUSCULAS = Constantes.MAYUSCULAS_PERMITIDAS + Constantes.MINUSCULAS_PERMITIDAS;
            String NUMEROSLETRAS = Constantes.NUMEROS_PERMITIDOS + Constantes.MAYUSCULAS_PERMITIDAS + Constantes.MINUSCULAS_PERMITIDAS;

            //CaracteresEspeciales sin MayucusulasMinusuculas y numerosLetras
            if(requiereCaracteresEspeciales && !requiereMayusculasMinusculas && !requiereNumeros){
                claveAleatoria = this.getPassword(ESPECIALES, longitudMinima);
            }
            //MayucusulasMinusuculas sin CaracteresEspeciales y numerosLetras
            if(!requiereCaracteresEspeciales && requiereMayusculasMinusculas && !requiereNumeros){
                claveAleatoria = this.getPassword(MAYUSCULASMINUSCULAS, longitudMinima);
            }
            //numerosLetras sin CaracteresEspeciales y MayucusulasMinusuculas
            if(!requiereCaracteresEspeciales && !requiereMayusculasMinusculas && requiereNumeros){
                claveAleatoria = this.getPassword(NUMEROSLETRAS, longitudMinima);
            }     
            //CaracteresEspeciales  y MayucusulasMinusuculas sin numerosLetras
            if(requiereCaracteresEspeciales && requiereMayusculasMinusculas && !requiereNumeros){
                claveAleatoria = this.getPassword(ESPECIALES + MAYUSCULASMINUSCULAS, longitudMinima);
            }     
            //CaracteresEspeciales  y numerosLetras sin MayucusulasMinusuculas
            if(requiereCaracteresEspeciales && !requiereMayusculasMinusculas && requiereNumeros){
                claveAleatoria = this.getPassword(ESPECIALES + NUMEROSLETRAS, longitudMinima);
            }     
            //MayucusulasMinusuculas  y numerosLetras sin CaracteresEspeciales
            if(!requiereCaracteresEspeciales && requiereMayusculasMinusculas && requiereNumeros){
                claveAleatoria = this.getPassword(MAYUSCULASMINUSCULAS + NUMEROSLETRAS, longitudMinima);
            }
            //TODOS
            if((requiereCaracteresEspeciales && requiereMayusculasMinusculas && requiereNumeros) ||
            (!requiereCaracteresEspeciales && !requiereMayusculasMinusculas && !requiereNumeros)){
                claveAleatoria = this.getPassword(MAYUSCULASMINUSCULAS + NUMEROSLETRAS + ESPECIALES, longitudMinima);
            }     

            return claveAleatoria;
        }catch(Exception ex){
            throw ex;
        }        
    }
    
    /**
     * Metodo para general la contraseña aleatoria
     * @param key, politicas de seguridad aplicadas
     * @param length, longitud contraseña
     * @return nueva contraseña
     */
    private String getPassword(String key, int length) {
    	String pswd = "";
	 
    	for (int i = 0; i < length; i++) {
            pswd+=(key.charAt((int)(Math.random() * key.length())));
    	} 
    	return pswd;
    }    
}
