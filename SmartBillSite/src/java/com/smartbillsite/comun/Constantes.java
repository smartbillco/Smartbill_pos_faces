/**
 * 
 */
package com.smartbillsite.comun;

/**
 * @author Daniel Castro S.
 * Created: 15/03/2018
 */
public class Constantes {

    //Variables de Session
    public static final String USER_SESSION = "sessionUsrData";    
    public static final String TIEMPO_SESSION = "60";
    public static String USUARIO = "1";
    public static String EMPRESA = "2";
    
    //Paginas no autorizadas cuando existe sesion
    public static String NO_AUTHORIZED_WITH_SESION="/index.xhtml{|}/cambiarPassword.xhtml{|}/registrarUsuario.xhtml{|}/registrarEmpresa.xhtml";
    
    public static final String EMPRESA_RUTA_IMAGEN = "C:/Temp/HeaderMails.png";
    
    // Constantes Password
    public static String NUMEROS_PERMITIDOS= "0123456789";
    public static String MINUSCULAS_PERMITIDAS="abcdefghyjklmnñopqrstuvwxyz";
    public static String MAYUSCULAS_PERMITIDAS="ABCDEFGHYJKLMNÑOPQRSTUVWXYZ";
    public static String ESPECIALES_PERMITIDOS="+*-=&%$#?!/()'ñÑ";
    
    // Notificaciones
    public static String MSG_RECUPERAR_PASSWD = "<table style=\"width: 100%;\"><tr><td><div style=\"{header}\"><p></p><hr style=\"height:10px; background-color: #303f9f; border: 0; border-radius: 5px\"></div></td></tr><tr><td><p>Señor(a): <strong> {nom}</strong>, <br /><br /> Se ha reestablecido la contraseña para el usuario <strong>{username}</strong> en nuestro sistema. <br />La nueva contraseña es: <strong>{pwdusu}</strong> <br /><br /> Por favor ingreses al siguiente enlace para acceder al sistema: <br /><br /> <a href=\"{url}\" >Acceso al Sistema</a> <br /><br /><br />Saludos<br /></p></td></tr><tr><td><div style=\"{footer}\">{infoEmpresa}</div></td></tr></table>";
    public static String MSG_CREAR_USUARIO = "<table style=\"width: 100%;\"><tr><td><div style=\"{header}\"><p></p><hr style=\"height:10px; background-color: #303f9f; border: 0; border-radius: 5px\"></div></td></tr><tr><td><p>Señor(a): <strong> {nom}</strong>, <br /><br /> Bienvendio a la plataforma Smartbill.<br /> Se ha creado su usuario exitosamente <strong>{username}</strong> en nuestro sistema. <br /><br /> Por favor ingreses al siguiente enlace para acceder al sistema: <br /><br /> <a href=\"{url}\" >Acceso al Sistema</a> <br /><br /><br />Saludos<br /></p></td></tr><tr><td><div style=\"{footer}\">{infoEmpresa}</div></td></tr></table>";
    public static String header = "padding-top:5px; width: 100%;";
    public static String footer = "height:90px; background:#00b05a; padding-left:20px; padding-top:15px; border-radius:2px 2px 20px 20px";
    public static String infoEmp = "<table style=\"width:100%\"><tr><td><p  style=\"text-align: center; \"><strong><font color=\"white\" size=\"4px\">{nit} {rs}</font></strong><br /><font color=\"white\">{mail}</font><br /><font color=\"white\">{tel}</font></p></td></tr></table>";
    public static String ASUNTO_RECUPERAR_PASSWD = "Recuperación de Contraseña éxitosa";
    public static String ASUNTO_CREAR_USUARIO = "Creación de Usuario éxitosa";
    
    // Api REST
    public static String HOST = "http://localhost:8080/"; // "http://smartbill.com.co:8080/";
    public static String POST_LOGIN_USER = "Smartbillpos/restwebservices/usuario/postLogin";
    public static String POST_REGISTER_USER = "Smartbillpos/restwebservices/usuario/postRegistrar";
    public static String GET_USER_BILL = "Smartbillpos/restwebservices/factura/getAllByUserToken";  
    public static String GET_USER_EXIST = "Smartbillpos/restwebservices/usuario/getCheckEmail";
    public static String POST_CHANGE_PWD = "Smartbillpos/restwebservices/usuario/posChangePassword";
    public static String GET_USER_TOKEN = "Smartbillpos/restwebservices/usuario/getUserByToken";
    public static String GET_USER_BILL_RECENT = "Smartbillpos/restwebservices/factura/getRecentByUserToken";
    
    public static String POST_LOGIN_EMP = "Smartbillpos/restwebservices/empresa/postLogin";
    public static String POST_REGISTER_EMP = "Smartbillpos/restwebservices/empresa/postRegistrar";
    public static String GET_OBTENER_EMP = "Smartbillpos/restwebservices/empresa/getByNit";    
    public static String GET_EMP_SEND_BILL = "Smartbillpos/restwebservices/factura/getAllSentByCompanyToken";
    public static String GET_EMP_REC_BILL = "Smartbillpos/restwebservices/factura/getAllByCompanyToken";
    
    // Mensajes
    public static String success = "success";
    public static String info = "info";
    public static String warning = "warning";
    public static String danger = "danger";
    
    public static String camposObligatorios = "Por favor ingrese los campos obligatorios.";
    public static String errorInesperado = "Ha ocurrido un error inesperado.";
}
