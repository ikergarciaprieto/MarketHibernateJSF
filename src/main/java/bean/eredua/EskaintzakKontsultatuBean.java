package bean.eredua;

import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Date;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.faces.view.ViewScoped;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.Part;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import businessLogic.BLFacade;
import domain.Sale;

@Named("eskaintzakKontsultatuBean")
@ViewScoped

public class EskaintzakKontsultatuBean implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<Sale> eskaintzak = new ArrayList<>();
	private String bilaketa;
	
	@PostConstruct
	public void init() {
		BLFacade facade = FacadeBean.getBusinessLogic();
		eskaintzak = facade.getSales("");
	}
	
	public void bilatu() {
		BLFacade facade = FacadeBean.getBusinessLogic();
		if (bilaketa == null || bilaketa.trim().isEmpty()) {
			eskaintzak = facade.getSales("");
		} else {
			eskaintzak = facade.getSales(bilaketa.trim());
		}
	}
	
	@Inject
	private EskaintzaIkusi eskaintzaIkusi;

	public String ikusiEskaintza(Sale hautatua) {
		
		eskaintzaIkusi.setSale(hautatua);
		return "EskaintzaIkusi"; 
	}
	
	public List<Sale> getEskaintzak() {return eskaintzak;}
    public void setEskaintzak(List<Sale> eskaintzak) {this.eskaintzak = eskaintzak;}
    
    public String getBilaketa() {return bilaketa;}
	public void setBilaketa(String bilaketa) {this.bilaketa = bilaketa;}
	
	
}