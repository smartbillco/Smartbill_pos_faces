/**
 *
 */
package com.smartbillsite.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.smartbillsite.comun.Constantes;
import com.smartbillsite.facturacionElectronica.AcuseRecibo;
import com.smartbillsite.facturacionElectronica.EnvioFacturaElectronica;
import com.smartbillsite.facturacionElectronica.FacturaElectronicaPortNameService;
import com.smartbillsite.facturacionElectronica.ObjectFactory;
import com.smartbillsite.model.EmpresaModel;
import com.smartbillsite.model.FacturaModel;
import com.sun.org.apache.xerces.internal.jaxp.datatype.XMLGregorianCalendarImpl;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import javax.xml.namespace.QName;
import javax.xml.transform.Source;
import javax.xml.ws.Dispatch;
import javax.xml.transform.stream.StreamSource;
import javax.xml.ws.Service;
import java.io.StringReader;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import javax.activation.DataHandler;
import javax.xml.datatype.XMLGregorianCalendar;
//import org.apache.tomcat.util.codec.binary.Base64;
import java.util.Base64;
import org.json.simple.JSONArray;

/**
 * @author Daniel Castro S. 15/03/2018
 */
public class EmpresaService implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Constructor de la Clase
     */
    public EmpresaService() {
    }

    /**
     * Autenticar Empresa - Consumo del Api REST
     *
     * @param empresa
     * @return
     * @throws java.net.MalformedURLException
     * @throws org.json.simple.parser.ParseException
     */
    public JSONObject loginEmpresa(EmpresaModel empresa) throws MalformedURLException, IOException, ParseException {

        // Construye el json con parametros
        JSONObject json = new JSONObject();
        json.put("nit", empresa.getNit());
        json.put("email", empresa.getEmail());
        json.put("password", empresa.getPassword());

        URL url = new URL(Constantes.HOST + Constantes.POST_LOGIN_EMP);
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
     *
     * @param empresaReg
     * @return
     * @throws MalformedURLException
     * @throws IOException
     * @throws ParseException
     */
    public JSONObject registrarEmpresa(EmpresaModel empresaReg) throws MalformedURLException, IOException, ParseException {
        // Construye el json con parametros
        JSONObject json = new JSONObject();
        json.put("nit", empresaReg.getNit());
        json.put("nombre", empresaReg.getNombre());
        json.put("direccion", empresaReg.getDireccion());
        json.put("email", empresaReg.getEmail());
        json.put("pais", empresaReg.getPais());
        json.put("contacto", empresaReg.getContacto());
        json.put("telefono", empresaReg.getTelefono());
        json.put("password", empresaReg.getPassword());
        json.put("logo", empresaReg.getLogo() == null ? "" : empresaReg.getLogo());

        URL url = new URL(Constantes.HOST + Constantes.POST_REGISTER_EMP);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.setRequestProperty("AuthorizationToken", "8da050432b2790c10a7da61824a6f98e1a3835ad");
        connection.setRequestProperty("strEmpresa", json.toJSONString());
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
     * Consumo de API REST de Consulta de Empresa por Nit
     *
     * @param empresa
     * @return
     * @throws MalformedURLException
     * @throws IOException
     * @throws ParseException
     */
    public EmpresaModel consultarEmpresa(EmpresaModel empresa) throws MalformedURLException, IOException, ParseException {

        EmpresaModel empresaRespuesta = new EmpresaModel();

        URL url = new URL(Constantes.HOST + Constantes.GET_OBTENER_EMP);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("strNit", empresa.getNit());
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

            if (jsonRespuesta.get("code").toString().equals("1") && !jsonRespuesta.get("msg").toString().equals("{}")) {
                ObjectMapper mapper = new ObjectMapper();
                empresaRespuesta = mapper.readValue(jsonRespuesta.get("msg").toString(), EmpresaModel.class);
                return empresaRespuesta;
            }
            return empresaRespuesta;

        } else {
            JSONObject jsonRespuesta = new JSONObject();
            jsonRespuesta.put("code", "0");
            jsonRespuesta.put("msg", "POST request not worked");
        }
        return empresaRespuesta;
    }

    /**
     * Consultar Facturas Enviadas de un usuario (empresa)
     *
     * @param empresa
     * @return
     * @throws MalformedURLException
     * @throws ProtocolException
     * @throws IOException
     * @throws org.json.simple.parser.ParseException
     */
    public List<FacturaModel> consultarFacturasEnviadas(EmpresaModel empresa) throws MalformedURLException, ProtocolException, IOException, ParseException {
        URL url = new URL(Constantes.HOST + Constantes.GET_EMP_SEND_BILL);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("CompanyToken", empresa.getToken());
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
            JSONArray facts = (JSONArray) parser.parse(jsonRespuesta.get("msg").toString());

            JSONArray facturasUnificadas = new JSONArray();
            for (Object obj : facts) {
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
     * Consultar Facturas Recibidas de un usuario (empresa)
     *
     * @param empresa
     * @return
     * @throws MalformedURLException
     * @throws ProtocolException
     * @throws IOException
     * @throws org.json.simple.parser.ParseException
     */
    public List<FacturaModel> consultarFacturasRecibidas(EmpresaModel empresa) throws MalformedURLException, ProtocolException, IOException, ParseException {
        URL url = new URL(Constantes.HOST + Constantes.GET_EMP_REC_BILL);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("CompanyToken", empresa.getToken());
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
            JSONArray facts = (JSONArray) parser.parse(jsonRespuesta.get("msg").toString());

            JSONArray facturasUnificadas = new JSONArray();
            for (Object obj : facts) {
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
     * Consultar Facturas Recientes de un usuario
     *
     * @param empresa
     * @return
     * @throws MalformedURLException
     * @throws ProtocolException
     * @throws IOException
     * @throws org.json.simple.parser.ParseException
     */
    public List<FacturaModel> consultarFacturasRecientes(EmpresaModel empresa) throws MalformedURLException, ProtocolException, IOException, ParseException {
        URL url = new URL(Constantes.HOST + Constantes.GET_USER_BILL_RECENT);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setRequestProperty("UserToken", empresa.getToken());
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
            JSONArray facts = (JSONArray) parser.parse(jsonRespuesta.get("msg").toString());

            JSONArray facturasUnificadas = new JSONArray();
            for (Object obj : facts) {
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

    public void envioFacturaElectronica() throws Exception {
        AcuseRecibo acuse;
        try {
            ObjectFactory of = new ObjectFactory();

            // Call Web Service Operation
            EnvioFacturaElectronica factura = new EnvioFacturaElectronica();
            factura.setNIT("1234");

            // En caso de que se deba realizar con ReceivedInvoice
//            ReceivedInvoice ri = new ReceivedInvoice();
//            ri.setNumeroFactura("1234");
//            ri.setResponse(1);
//            ri.setUUID("1088");
//            ri.setComments("Hola");
//            
//            OutputStream s = new Base64EncoderStream(null);            
//            JAXBContext jaxbContext = JAXBContext.newInstance(ReceivedInvoice.class);
//            Marshaller jaxbMarshaller = jaxbContext.createMarshaller();
//            jaxbMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
//            jaxbMarshaller.marshal(ri, s);                                   
//            DataHandler handler = new DataHandler(s.toString(), "text/xml");
//            DataSource fds = new FileDataSource("C:/Temp/dos.zip");
//            DataHandler handler = new DataHandler(fds);
            String file = encodeFileToBase64Binary("C:/Temp/dos.zip");
            DataHandler handler = new DataHandler(file, "text/text");

            factura.setDocument(handler);
            factura.setInvoiceNumber("1234");

            XMLGregorianCalendar fecha = new XMLGregorianCalendarImpl();
            fecha.setYear(2018);
            fecha.setMonth(1);
            fecha.setDay(31);

            factura.setIssueDate(fecha);

            FacturaElectronicaPortNameService srv = new FacturaElectronicaPortNameService();

//            HeaderHandlerResolver handlerResolver = new HeaderHandlerResolver();
//            srv.setHandlerResolver(handlerResolver);
            acuse = srv.getFacturaElectronicaPortNameSoap11().envioFacturaElectronica(factura);

        } catch (Exception ex) {
            throw ex;
        }
    }

    private String encodeFileToBase64Binary(String fileName) throws IOException {

        File file = new File(fileName);
        byte[] bytes = loadFile(file);

        String encodedString = Base64.getEncoder().encodeToString(bytes);

        return encodedString;
    }

    private static byte[] loadFile(File file) throws IOException {
        InputStream is = new FileInputStream(file);

        long length = file.length();
        if (length > Integer.MAX_VALUE) {
            // File is too large
        }
        byte[] bytes = new byte[(int) length];

        int offset = 0;
        int numRead = 0;
        while (offset < bytes.length
                && (numRead = is.read(bytes, offset, bytes.length - offset)) >= 0) {
            offset += numRead;
        }

        if (offset < bytes.length) {
            throw new IOException("Could not completely read file " + file.getName());
        }

        is.close();
        return bytes;
    }

    public void envioFacturaElectronica_1() {
        com.smartbillsite.facturacionElectronica.FacturaElectronicaPortNameService service = new com.smartbillsite.facturacionElectronica.FacturaElectronicaPortNameService();

//        HeaderHandlerResolver handlerResolver = new HeaderHandlerResolver();
//        service.setHandlerResolver(handlerResolver);
        QName portQName = new QName("http://www.dian.gov.co/servicios/facturaelectronica/ReportarFactura", "facturaElectronicaPortNameSoap11");
        String req = "<EnvioFacturaElectronica  xmlns=\"http://www.dian.gov.co/servicios/facturaelectronica/ReportarFactura\"><envioFacturaElectronicaPeticion>ENTER VALUE</envioFacturaElectronicaPeticion></EnvioFacturaElectronica>";
        Source result = null;
        try {

            EnvioFacturaElectronica factura = new EnvioFacturaElectronica();
            factura.setNIT("1234");

            String file = encodeFileToBase64Binary("C:/Temp/dos.zip");
            DataHandler handler = new DataHandler(file, "text/text");

            factura.setDocument(handler);
            factura.setInvoiceNumber("1234");

            XMLGregorianCalendar fecha = new XMLGregorianCalendarImpl();
            fecha.setYear(2018);
            fecha.setMonth(1);
            fecha.setDay(31);

            factura.setIssueDate(fecha);

            ObjectFactory of = new ObjectFactory();
            req = req.replaceAll("ENTER VALUE", of.createEnvioFacturaElectronicaPeticion(factura).toString());

            // Call Web Service Operation
            Dispatch<Source> sourceDispatch = null;
            sourceDispatch = service.createDispatch(portQName, Source.class, Service.Mode.PAYLOAD);
            result = sourceDispatch.invoke(new StreamSource(new StringReader(req)));
        } catch (Exception ex) {
            // TODO handle custom exceptions here
        }
    }

}
