/**
 * 
 */
package com.smartbillsite.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartbillsite.comun.Constantes;
import com.smartbillsite.comun.Mail;
import com.smartbillsite.model.FacturaModel;
import com.smartbillsite.model.UsuarioModel;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

/**
 * @author Daniel Castro S.
 * 15/03/2018
 */
public class UsuarioService implements Serializable{
	
    private static final long serialVersionUID = 1L;
    
    private PoliticaSeguridadService politicaSrv;    
    private Mail mail;

    /**
     * Constructor de la Clase
     */
    public UsuarioService(){                
        politicaSrv = new PoliticaSeguridadService();        
        mail = new Mail();
    }
    
    /**
     * Permite recuperar la contraseña del usuario, generan una Aleatoria     
     * @param usuario
     * @return 
     * @throws Exception 
     */
    public boolean recuperarPassword(UsuarioModel usuario) throws Exception {
        
        // Validar Existencia Usuario
        if(existeUsuario(usuario)){            
                        
            // Generar Password
            String nuevaPwd = politicaSrv.obtenerContrasenaAleatoria();
            usuario.setPassword(nuevaPwd);
                        
            // Actualizar Usuario
            if(actualizarPasswordUsuario(usuario)){
                //Enviar notificacion de restablecimiento de la contraseña
                String notificacion = Constantes.MSG_RECUPERAR_PASSWD;
                String mensaje = notificacion.replace("{nom}", usuario.getEmail());
                mensaje = mensaje.replace("{username}", usuario.getEmail());
                mensaje = mensaje.replace("{pwdusu}", nuevaPwd);

                HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
                String url = request.getRequestURL().toString();        
                mensaje = mensaje.replace("{url}", url);

                mensaje = mail.preprocesarMensaje(mensaje);
                mail.sendEmail(usuario.getEmail(), null, Constantes.ASUNTO_RECUPERAR_PASSWD, mensaje);

                return true;
            }else{
                return false;
            }
        }
        return false;        
    }
    
    /**
     * Autenticar Usuario - Consumo del Api REST
     * @param usuario
     * @return 
     * @throws java.net.MalformedURLException 
     * @throws org.json.simple.parser.ParseException 
     */
    public boolean existeUsuario(UsuarioModel usuario) throws MalformedURLException, IOException, ParseException{
        
        URL url = new URL(Constantes.HOST + Constantes.GET_USER_EXIST);                
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("AuthorizationToken", "100");
        connection.setRequestProperty("Email", usuario.getEmail());
        connection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");

        int responseCode = connection.getResponseCode();                
        if (responseCode == HttpURLConnection.HTTP_OK) {             
            
            StringBuffer response;
            try ( // success
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                String inputLine;
                response = new StringBuffer();
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
            }
            JSONParser parser = new JSONParser();
            JSONObject jsonRespuesta = (JSONObject) parser.parse(response.toString());
            
            return jsonRespuesta.get("code").equals("1");
            
        } else {            
            return false;
        }
    }
    
    /**
     * Autenticar Usuario - Consumo del Api REST
     * @param usuario
     * @return 
     * @throws java.net.MalformedURLException 
     * @throws org.json.simple.parser.ParseException 
     */
    public boolean actualizarPasswordUsuario(UsuarioModel usuario) throws MalformedURLException, IOException, ParseException{
        // Construye el json con parametros
        JSONObject json = new JSONObject();
        json.put("email", usuario.getEmail());
        json.put("password", usuario.getPassword());

        URL url = new URL(Constantes.HOST + Constantes.POST_CHANGE_PWD);                
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.setRequestProperty("strUsuario", json.toJSONString());                
        connection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");

        int responseCode = connection.getResponseCode();                
        if (responseCode == HttpURLConnection.HTTP_OK) {             
            
            StringBuffer response;
            try ( // success
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                String inputLine;
                response = new StringBuffer();
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
            }
            JSONParser parser = new JSONParser();
            JSONObject jsonRespuesta = (JSONObject) parser.parse(response.toString());
            return jsonRespuesta.get("code").equals("1");
        } else {
            return false;
        }
    }
    
    /**
     * Autenticar Usuario - Consumo del Api REST
     * @param usuario
     * @return 
     * @throws java.net.MalformedURLException 
     * @throws org.json.simple.parser.ParseException 
     */
    public JSONObject loginUsuario(UsuarioModel usuario) throws MalformedURLException, IOException, ParseException{
        // Construye el json con parametros
        JSONObject json = new JSONObject();
        json.put("email", usuario.getEmail());
        json.put("password", usuario.getPassword());

        URL url = new URL(Constantes.HOST + Constantes.POST_LOGIN_USER);                
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.setRequestProperty("strLogin", json.toJSONString());                
        connection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");

        int responseCode = connection.getResponseCode();                
        if (responseCode == HttpURLConnection.HTTP_OK) {             
            
            StringBuffer response;
            try ( // success
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                String inputLine;
                response = new StringBuffer();
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
            }
            JSONParser parser = new JSONParser();
            JSONObject jsonRespuesta = (JSONObject) parser.parse(response.toString());
            return jsonRespuesta;
        } else {
            JSONObject jsonRespuesta = new JSONObject();
            jsonRespuesta.put("code", "0");
            jsonRespuesta.put("msg", "POST request not worked");
            return jsonRespuesta;
        }
    }
    
    /**
     * Consumo de API REST de Registro de Usuario
     * @param usuarioReg
     * @return
     * @throws MalformedURLException
     * @throws IOException
     * @throws ParseException 
     */
    public JSONObject registrarUsuario(UsuarioModel usuarioReg) throws MalformedURLException, IOException, ParseException{
        // Construye el json con parametros
        JSONObject json = new JSONObject();
        json.put("nombre", usuarioReg.getNombre());
        json.put("celular", usuarioReg.getCelular());
        json.put("email", usuarioReg.getEmail());
        json.put("password", usuarioReg.getPassword());

        URL url = new URL(Constantes.HOST + Constantes.POST_REGISTER_USER);                
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.setRequestProperty("strUsuario", json.toJSONString());
        connection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");

        int responseCode = connection.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_OK) {             
            
            StringBuffer response;
            try ( // success
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                String inputLine;
                response = new StringBuffer();
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
            }
            JSONParser parser = new JSONParser();
            JSONObject jsonRespuesta = (JSONObject) parser.parse(response.toString());
            return jsonRespuesta;
        } else {
            JSONObject jsonRespuesta = new JSONObject();
            jsonRespuesta.put("code", "0");
            jsonRespuesta.put("msg", "POST request not worked");
            return jsonRespuesta;
        }
    }
    
    /**
     * Consultar Facturas de un usuario
     * @param usuario
     * @return
     * @throws MalformedURLException
     * @throws ProtocolException
     * @throws IOException 
     * @throws org.json.simple.parser.ParseException 
     */
    public List<FacturaModel> consultarFacturas(UsuarioModel usuario) throws MalformedURLException, ProtocolException, IOException, ParseException{
        URL url = new URL(Constantes.HOST + Constantes.GET_USER_BILL);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("UserToken", usuario.getToken());
        connection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");

        int responseCode = connection.getResponseCode();                
        if (responseCode == HttpURLConnection.HTTP_OK) { 
            StringBuffer response;
            try ( // success
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                String inputLine;
                response = new StringBuffer();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
            }

            JSONParser parser = new JSONParser();
            JSONObject jsonRespuesta = (JSONObject) parser.parse(response.toString());
            JSONArray facts = (JSONArray)parser.parse(jsonRespuesta.get("msg").toString());
            
            JSONArray facturasUnificadas = new JSONArray();
            for(Object obj : facts){
                JSONObject fac = (JSONObject) parser.parse(obj.toString());
                facturasUnificadas.add(fac.get("jsonfactura"));
            }
            
            List<FacturaModel> listaFacturas1 = new ArrayList<>();
            ObjectMapper mapper = new ObjectMapper();
            for (Object factura : facturasUnificadas) {                
                FacturaModel fact = mapper.readValue(factura.toString(), FacturaModel.class); 
                listaFacturas1.add(fact);
            }
                        
            JSONArray lstFacturas = new JSONArray();

            // Se crea un json de ejemplo
            JSONObject factura1 = new JSONObject();
            JSONObject factura2 = new JSONObject();
            JSONObject factura3 = new JSONObject();

            JSONObject encabezado1 = new JSONObject();
            encabezado1.put("cliente", "1234");
            encabezado1.put("fecha", "2018-03-07 00.17.25");
            encabezado1.put("numero_factura", 2023);
            encabezado1.put("resolucion", "RES001 2015");
            encabezado1.put("tipo_documento", "CC");
            encabezado1.put("nit", 900234);
            encabezado1.put("nombre", "Falabella");
            encabezado1.put("numero_documento", 1);
            encabezado1.put("celular", 314);

            JSONObject encabezado2 = new JSONObject();
            encabezado2.put("cliente", "1234");
            encabezado2.put("fecha", "2018-03-07 00.17.25");
            encabezado2.put("numero_factura", 2008);
            encabezado2.put("resolucion", "RES001 2015");
            encabezado2.put("tipo_documento", "CC");
            encabezado2.put("nit", 900098);
            encabezado2.put("nombre", "Exito");
            encabezado2.put("numero_documento", 1);
            encabezado2.put("celular", 31423423);

            JSONObject encabezado3 = new JSONObject();
            encabezado3.put("cliente", "134544");
            encabezado3.put("fecha", "2018-03-15 00.17.25");
            encabezado3.put("numero_factura", 1027);
            encabezado3.put("resolucion", "RES001 2015");
            encabezado3.put("tipo_documento", "CC");
            encabezado3.put("nit", 900000000);
            encabezado3.put("nombre", "Claro");
            encabezado3.put("numero_documento", 1);
            encabezado3.put("celular", 31434567);

            JSONArray items1 = new JSONArray();
            JSONArray items2 = new JSONArray();
            JSONArray items3 = new JSONArray();

            JSONObject item1 = new JSONObject();
            item1.put("precio", 1200);
            item1.put("impuesto", 120);
            item1.put("valorTotal", 2400);
            item1.put("producto", "Producto 1");
            item1.put("cantidad", 2);
            item1.put("idProducto", 1);

            JSONObject item2 = new JSONObject();
            item2.put("precio", 34200);
            item2.put("impuesto", 340);
            item2.put("valorTotal", 34200);
            item2.put("producto", "Producto 24");
            item2.put("cantidad", 1);
            item2.put("idProducto", 24);

            JSONObject item3 = new JSONObject();
            item3.put("precio", 4200);
            item3.put("impuesto", 40);
            item3.put("valorTotal", 8400);
            item3.put("producto", "Producto 14");
            item3.put("cantidad", 2);
            item3.put("idProducto", 14);

            items1.add(item1);
            items1.add(item2);
            items1.add(item3);

            items2.add(item1);
            items2.add(item2);

            items3.add(item3);
            items3.add(item1);

            JSONObject pie = new JSONObject();                    
            pie.put("impuesto", 240);
            pie.put("valorTotal", 2400);
            pie.put("cantidad", 3);

            factura1.put("encabezado", encabezado1);
            factura1.put("items", items1);
            factura1.put("pie", pie);

            factura2.put("encabezado", encabezado2);
            factura2.put("items", items2);
            factura2.put("pie", pie);

            factura3.put("encabezado", encabezado3);
            factura3.put("items", items3);
            factura3.put("pie", pie);

            lstFacturas.add(factura1);
            lstFacturas.add(factura2);
            lstFacturas.add(factura3);

            List<FacturaModel> listaFacturas = new ArrayList<>();

            for (Object factura : lstFacturas) {
                JSONObject obj = (JSONObject)factura;
                FacturaModel fact = mapper.readValue(obj.toString(), FacturaModel.class);
                listaFacturas.add(fact);
            }

            return listaFacturas1;

        } else {
            return new ArrayList<>();
        }  
    }

    /**
     * Consultar Facturas Recientes de un usuario
     * @param usuario
     * @return
     * @throws MalformedURLException
     * @throws ProtocolException
     * @throws IOException 
     * @throws org.json.simple.parser.ParseException 
     */
    public List<FacturaModel> consultarFacturasRecientes(UsuarioModel usuario) throws MalformedURLException, ProtocolException, IOException, ParseException{
        URL url = new URL(Constantes.HOST + Constantes.GET_USER_BILL_RECENT);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("UserToken", usuario.getToken());
        connection.setRequestProperty("numFacturas", "10");
        connection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");

        int responseCode = connection.getResponseCode();                
        if (responseCode == HttpURLConnection.HTTP_OK) { 
            StringBuffer response;
            try ( // success
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                String inputLine;
                response = new StringBuffer();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
            }

            JSONParser parser = new JSONParser();
            JSONObject jsonRespuesta = (JSONObject) parser.parse(response.toString());
            JSONArray facts = (JSONArray)parser.parse(jsonRespuesta.get("msg").toString());
            
            JSONArray facturasUnificadas = new JSONArray();
            for(Object obj : facts){
                JSONObject fac = (JSONObject) parser.parse(obj.toString());
                facturasUnificadas.add(fac.get("jsonfactura"));
            }
            
            List<FacturaModel> listaFacturas = new ArrayList<>();
            ObjectMapper mapper = new ObjectMapper();
            for (Object factura : facturasUnificadas) {                
                FacturaModel fact = mapper.readValue(factura.toString(), FacturaModel.class); 
                listaFacturas.add(fact);
            }
            
            return listaFacturas;

        } else {
            return new ArrayList<>();
        }  
    }
    
    /**
     * Consultar Usuario por Token
     * @param usuario
     * @return
     * @throws ProtocolException
     * @throws IOException
     * @throws ParseException 
     */
    public UsuarioModel consultarUsuarioToken(UsuarioModel usuario) throws ProtocolException, IOException, ParseException {

    UsuarioModel usuarioRespuesta = new UsuarioModel();

    URL url = new URL(Constantes.HOST + Constantes.GET_USER_TOKEN);
    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
    connection.setRequestMethod("GET");
    connection.setRequestProperty("strToken", usuario.getToken());
    connection.setRequestProperty("Content-Type", "application/json;charset=UTF-8");

    int responseCode = connection.getResponseCode();

    if (responseCode == HttpURLConnection.HTTP_OK) {

        BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        String inputLine;
        StringBuilder response = new StringBuilder();

        while ((inputLine = in.readLine()) != null) {
            response.append(inputLine);
        }
        in.close();

        System.out.println("RESPUESTA RAW: " + response.toString());

        JSONParser parser = new JSONParser();
        Object obj = parser.parse(response.toString());

        if (!(obj instanceof JSONObject)) {
            System.out.println("❌ La respuesta no es JSON válido");
            return usuarioRespuesta;
        }

        JSONObject jsonRespuesta = (JSONObject) obj;

        if ("1".equals(jsonRespuesta.get("code").toString())
                && jsonRespuesta.get("msg") != null
                && !jsonRespuesta.get("msg").toString().equals("{}")) {

            ObjectMapper mapper = new ObjectMapper();
            usuarioRespuesta = mapper.readValue(jsonRespuesta.get("msg").toString(), UsuarioModel.class);

            return usuarioRespuesta;
        }

    }

    return usuarioRespuesta;
}

    
    /**
     * Envia notificación de mail en la creación de usuario
     * @param usuario 
     * @throws java.lang.Exception 
     */
    public void enviarMailCreacionUsuario(UsuarioModel usuario) throws Exception{
        //Enviar notificacion de restablecimiento de la contraseña
        String notificacion = Constantes.MSG_CREAR_USUARIO;
        String mensaje = notificacion.replace("{nom}", usuario.getNombre());
        mensaje = mensaje.replace("{username}", usuario.getEmail());
        
        HttpServletRequest request = (HttpServletRequest) FacesContext.getCurrentInstance().getExternalContext().getRequest();
        String url = request.getRequestURL().toString();        
        mensaje = mensaje.replace("{url}", url);

        mensaje = mail.preprocesarMensaje(mensaje);
        mail.sendEmail(usuario.getEmail(), null, Constantes.ASUNTO_CREAR_USUARIO, mensaje);
    }
}
