/**
 * 
 */
package com.smartbillsite.filter;

import com.smartbillsite.comun.Constantes;
import com.smartbillsite.model.UsuarioModel;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * @author Daniel Castro S
 * 19/03/2018
 */
public class AuthInntegraFilter implements Filter {

    private String[] excludePatterns;

    @Override
    public void destroy() {
        // TODO Auto-generated method stub
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException{

        HttpServletRequest req = null;
        HttpServletResponse res = null;		
        HttpSession ses = null;

        try{
            req = (HttpServletRequest) request;
            res = (HttpServletResponse) response;
            ses = req.getSession(false);
            
            String url = req.getRequestURL().toString();

            //Se valida si la sesion existe
            if (ses != null){	
                UsuarioModel dataSes = (UsuarioModel)ses.getAttribute(Constantes.USER_SESSION);
                //System.out.println("DATA SESION: " + dataSes);

                if (dataSes != null){
                    //No realizar redireccion a una de las siguientes paginas si existe sesion
                    String[] noAuthPagesWithSes = Constantes.NO_AUTHORIZED_WITH_SESION.split("\\{\\|\\}");
                    for(String exc : noAuthPagesWithSes)
                    {
                        if(url.indexOf(exc) > 0){	
                            //Se redirecciona a la pagina de inicio
                            res.sendRedirect(req.getContextPath() + "/home.xhtml");
                        }
                    }
                    //Realizar Redireccion
                    chain.doFilter(request, response);
                }
                else{
                    //Excluir request permitidos sin sesion
                    for(String exc : this.excludePatterns){
                        if(url.indexOf(exc) > 0){
                            chain.doFilter(request, response);
                            return;
                        }
                    }

                    //Se redirecciona a la pagina de login si la sesion no ha sido iniciada
                    res.sendRedirect(req.getContextPath() + "/index.xhtml");                    
                }
            }
            else{
                //Excluir request permitidos sin sesion
                for(String exc : this.excludePatterns)
                {
                    if(url.indexOf(exc) > 0){
                        chain.doFilter(request, response);
                        return;
                    }
                }
                
                //Se redirecciona a la pagina de login si la sesion no ha sido iniciada                
                res.sendRedirect(req.getContextPath() + "/index.xhtml");                
            }
        }catch(IOException | ServletException ex){
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);            
        }
    }

    @Override
    public void init(FilterConfig cfg) throws ServletException
    {
        //Se obtienen las URL excluidas
        this.excludePatterns = cfg.getInitParameter("excludePatterns").split("\\{\\|\\}");
    }

}
