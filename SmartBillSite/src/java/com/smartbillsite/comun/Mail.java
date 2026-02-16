/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package com.smartbillsite.comun;

import java.io.Serializable;
import java.util.Properties;
import javax.mail.Address;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

/**
 *
 * @author Daniel Castro S.
 * @date 15/03/2018
 */
public class Mail implements Serializable {
    
    private final Properties properties;	
    private String user;
    private String passwd;
    
    /**
     * Constructor de la Clase
     */    
    public Mail() {
        properties = new Properties();	
        properties.put("mail.smtp.host", "smtp.gmail.com"); //SMTP Host
        properties.put("mail.smtp.port", "587"); //TLS Port
        properties.put("mail.smtp.auth", "true"); //enable authentication
        properties.put("mail.smtp.starttls.enable", "true"); //enable STARTTLS                
        user = "smartbill.co@gmail.com";
        passwd = "M4ndr4k3";
    }
    
    /**
     * Envia las diferentes notificaciones de mail de la aplicacion
     * @param toEmail
     * @param toEmailCC
     * @param asunto
     * @param mensaje
     * @throws Exception 
     */         
    public void sendEmail(String toEmail, String toEmailCC, String asunto, String mensaje) throws Exception{
        
        //create Authenticator object to pass in Session.getInstance argument
        Authenticator auth = new Authenticator() {
            
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(user, passwd);
            }
        };
                
        Session sessionMail = Session.getInstance(properties, auth);
        MimeMessage message = new MimeMessage(sessionMail);
        message.setFrom(new InternetAddress(user));        
        message.addRecipients(Message.RecipientType.TO, extraeDestinatarios(toEmail));
        
        if(toEmailCC != null)
            message.addRecipients(Message.RecipientType.CC, extraeDestinatarios(toEmailCC));
        
        message.setSubject(asunto);
                
        MimeMultipart multiParte = new MimeMultipart();

        MimeBodyPart texto = new MimeBodyPart();        
        texto.setContent(mensaje, "text/html");
                
        multiParte.addBodyPart(texto);
               
        message.setContent(multiParte);

        Transport.send(message);                
    }   

    /**
     * Extrae cada uno de los destinatarios del mail
     * @param toEmail
     * @return 
     */
    private Address[] extraeDestinatarios(String toEmail) throws AddressException {
        String[] toEmails = toEmail.split(";");        
        Address[] destinatarios = new Address[toEmails.length];
        
        for(int i=0; i < toEmails.length; i++){
            destinatarios[i] = new InternetAddress(toEmails[i]);
        }
        return destinatarios;
    }

    /**
     * Encargado de preprocesar la plantilla del mail     
     * @param mensaje
     * @return 
     */
    public String preprocesarMensaje(String mensaje) {
        
        mensaje = mensaje.replace("{header}", Constantes.header);
        mensaje = mensaje.replace("{footer}", Constantes.footer);
        mensaje = mensaje.replace("{infoEmpresa}", Constantes.infoEmp);
        
        // Remplazo los valores de la seccioón de Informacion de la Empresa
        mensaje = mensaje.replace("{rs}", "Smartbill");
        mensaje = mensaje.replace("{mail}", "smartbill.co@gmail.com");
        mensaje = mensaje.replace("{nit}", "900.254.256-1");
        mensaje = mensaje.replace("{tel}", "314 258 25 82");
        
        return mensaje;
    }
}
