/**
 * 
 */
package com.smartbillsite.filter;

import com.smartbillsite.comun.Session;
import javax.faces.context.FacesContext;
import javax.faces.event.PhaseEvent;
import javax.faces.event.PhaseId;
import javax.faces.event.PhaseListener;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

/**
 * @author Daniel Castro S
 * 19/03/2018
 */
public class AuthPhaseListener implements PhaseListener {
	
    private static final long serialVersionUID = 1L;    

    @Override
    public void afterPhase(PhaseEvent event) {
        try{
            FacesContext context = event.getFacesContext();
            String currentPage = context.getViewRoot().getViewId();

            if (!context.isPostback()) {
                if(!Session.checkPermisoUrlAcceso(currentPage)){
                    
                    // Acceso no autorizado
                    //context.addMessage("growldos", new FacesMessage(FacesMessage.SEVERITY_WARN, Constantes.TITLE_MSJ_ACC_NA_ADMIN_GENERAL,  Constantes.BODY_MSJ_ACC_NA_ADMIN_GENERAL));
                    //context.getExternalContext().getFlash().setKeepMessages(true);

                    context.getApplication().getNavigationHandler().handleNavigation(context, null, "/home?faces-redirect=true");
               }
            }
        }catch(Exception ex){
            Writer writer = new StringWriter();
            PrintWriter printWriter = new PrintWriter(writer);
            ex.printStackTrace(printWriter);
        }        
    }

    @Override
    public void beforePhase(PhaseEvent event) {
        
    }

    @Override
    public PhaseId getPhaseId() {
        return PhaseId.RESTORE_VIEW;
    }
}
