package beans.backing;

import beans.model.Candidato;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.component.UIInput;
import jakarta.faces.component.UIViewRoot;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ActionEvent;
import jakarta.faces.event.ValueChangeEvent;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author SaulMansilla
 */
@Named("vacanteForm")
@RequestScoped
public class VacanteForm {
    
    private static final Logger log = LoggerFactory.getLogger(VacanteForm.class);

    @Inject
    private Candidato candidato;

    private boolean comentarioEnviado;

    public void setCandidato(Candidato candidato){
        this.candidato = candidato;
    }

    public String enviar(){
        log.info("Procesando solicitud para : " + this.candidato.getNombre());

        // Verificación simple de datos (puedes personalizarla)
        if("Saul".equals(this.candidato.getNombre()) && "Mansilla".equals(this.candidato.getApellido())){
            String msg = "Gracias Saul Mansilla, te has registrado correctamente";
            FacesMessage facesMessage = new FacesMessage(FacesMessage.SEVERITY_INFO, msg, null);
            FacesContext.getCurrentInstance().addMessage(null, facesMessage);
            log.info("Usuario registrado correctamente");

            // Actualizamos el estado de 'comentarioEnviado' para mostrar el mensaje
            this.comentarioEnviado = true;

            // Retornamos null para mantenernos en la misma página
            return null;
        } else {
            log.info("Datos de usuario inválidos");
            return "fallo?faces-redirect=true"; // Redirige si hay error
        }
    }

    public void codigoPostalListener(ValueChangeEvent valueChangeEvent){
        FacesContext facesContext = FacesContext.getCurrentInstance();
        UIViewRoot uiViewRoot = facesContext.getViewRoot();
        String nuevoCodigoPostal = (String) valueChangeEvent.getNewValue();

        if("03810".equals(nuevoCodigoPostal)){
            UIInput coloniaInputText = (UIInput) uiViewRoot.findComponent("vacanteForm:colonia");
            String nuevaColonia = "Napoles";
            coloniaInputText.setValue(nuevaColonia);
            coloniaInputText.setSubmittedValue(nuevaColonia);

            UIInput ciudadInputText = (UIInput) uiViewRoot.findComponent("vacanteForm:ciudad");
            String nuevaCiudad = "Ciudad de Mexico";
            ciudadInputText.setValue(nuevaCiudad);
            ciudadInputText.setSubmittedValue(nuevaCiudad);

            facesContext.renderResponse();
        }
    }

    public void ocultarComentario(ActionEvent actionEvent){
        this.comentarioEnviado = !this.comentarioEnviado;
    }

    public boolean isComentarioEnviado() {
        return comentarioEnviado;
    }

    public void setComentarioEnviado(boolean comentarioEnviado) {
        this.comentarioEnviado = comentarioEnviado;
    }
}
