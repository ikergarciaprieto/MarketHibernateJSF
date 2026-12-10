package bean.eredua;

import java.io.Serializable;

import businessLogic.BLFacade;
import domain.Seller;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;
/* usa @SessionScoped solo para lo que debe durar toda la sesión (por ejemplo, el usuario logueado), 
 * @ViewScoped para formularios y pantallas interactivas, y @RequestScoped para cosas sencillas sin estado.
 */
@Named("LoginBean")
@SessionScoped
public class LoginBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private String korreoa;
    private String pasahitza;
    private Seller erabiltzailea;  

    public String sartu() {
        BLFacade facade = FacadeBean.getBusinessLogic();   
        Seller s = facade.login(korreoa, pasahitza);

        if (s == null) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                                 "Korreoa edo pasahitza okerra.", null));
            return null;                 
        }
        erabiltzailea = s;
        pasahitza = null;             
        return "index";
        
    }

    public String irten() {
        erabiltzailea = null;
        korreoa = null;
        pasahitza = null;
        return "Login";                 
    }

    public boolean isLogeatuta() {
        return erabiltzailea != null;
    }
    

    public String getKorreoa() { return korreoa; }
    public void setKorreoa(String korreoa) { this.korreoa = korreoa; }

    public String getPasahitza() { return pasahitza; }
    public void setPasahitza(String pasahitza) { this.pasahitza = pasahitza; }

    public Seller getErabiltzailea() { return erabiltzailea; }
}