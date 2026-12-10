package bean.eredua;

import java.io.Serializable;

import businessLogic.BLFacade;
import domain.Seller;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("ErregisterBean")
@SessionScoped
public class ErregisterBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private String korreoa;
    private String pasahitza;
    private Seller erabiltzailea;
    private String izena;
    private static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}$";

    public String erregistratu() {
        if (korreoa == null || korreoa.isBlank()
                || izena == null || izena.isBlank()
                || pasahitza == null || pasahitza.isBlank()) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Eremu guztiak bete behar dira", null));
            return null;
        }
        
        korreoa = korreoa.trim();
        if (!korreoa.matches(EMAIL_REGEX)) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Korreoaren formatua okerra da (adib. izena@domeinua.eus)", null));
            return null;
        }

        BLFacade facade = FacadeBean.getBusinessLogic();
        Seller s = facade.register(korreoa, izena, pasahitza);

        if (s == null) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_ERROR,
                    "Korreo hori jada erregistratuta dago", null));
            return null;
        }

        erabiltzailea = s;
        return "Login";
    }

    public boolean isLogeatuta() {
        return erabiltzailea != null;
    }

    public String getKorreoa() { return korreoa; }
    public void setKorreoa(String korreoa) { this.korreoa = korreoa; }

    public String getIzena() { return izena; }
    public void setIzena(String izena) { this.izena = izena; }

    public String getPasahitza() { return pasahitza; }
    public void setPasahitza(String pasahitza) { this.pasahitza = pasahitza; }

    public Seller getErabiltzailea() { return erabiltzailea; }
}