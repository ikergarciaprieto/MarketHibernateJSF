package bean.eredua;

import java.io.File;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Date;

import jakarta.faces.application.FacesMessage;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.faces.view.ViewScoped;
import jakarta.faces.context.FacesContext;
import jakarta.servlet.ServletContext;
import jakarta.servlet.http.Part;

import businessLogic.BLFacade;

@Named("eskaintzaSortuBean")
@ViewScoped
public class EskaintzaSortuBean implements Serializable {


	/**
	 * 
	 */
	@Inject
    private LoginBean loginBean;
	private static final long serialVersionUID = 1L;
	// Atributu orokorrak
	private String titulua;
	private String deskripzioa;
	private double prezioa;
	private String egoera = "Berria";
	private Date eguna;
	private Date minDate = new Date();
	int statusValue = 0;

	// Irudiaren inguruko atributuak
	private transient Part uploadedFile;
	private String imagenPath;


	public EskaintzaSortuBean() {
		this.eguna = new Date();
	}


	/**
	 * Exekutatu egiten da Sortu Eskaintza botoia sakatzean. 
	 * Data balidatzen du, hutsuneak dauden edo ez konprobatzen du eta BLfacade-rekin kontaktuan jartzen da.
	 */
	public String sortuEskaintza() {
		System.out.println("Se ha inicializado sortu eskaintza");
		boolean baliozkoa = true;

		// 1. Data egiaztapena: Ezin da lehenagokoa izan
		if (this.eguna != null) {
			java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyyMMdd");
			String gaurStr = sdf.format(new Date());
			String egunaStr = sdf.format(this.eguna);


			if (egunaStr.compareTo(gaurStr) < 0) {

				FacesContext.getCurrentInstance().addMessage("form:egunaInput", 
						new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ezin dira aurreko eguneko datak jarri", null));
				baliozkoa = false;
			}
		}

		if (!baliozkoa) {
			return null; // Balidazioek huts egin badute, gelditu
		}

		// 2. Informazioa datu basean gordeko da
		try {
			if (this.egoera.equals("Berria")) {
				statusValue = 0; 
			} else {
				statusValue = 1;
			}
			/*Adimen artifiziala erabili da*/
			if (this.uploadedFile != null && this.uploadedFile.getSize() > 0) {
				String fileName = this.uploadedFile.getSubmittedFileName();

				ServletContext ctx = (ServletContext) FacesContext.getCurrentInstance()
						.getExternalContext().getContext();
				String webRootPath = ctx.getRealPath("/");

				File uploads = new File(webRootPath, "resources/images/");
				if (!uploads.exists()) {
					uploads.mkdirs();
				}

				File file = new File(uploads, fileName);
				try (InputStream input = this.uploadedFile.getInputStream()) {
					Files.copy(input, file.toPath(), StandardCopyOption.REPLACE_EXISTING);
				}

				this.imagenPath = "resources/images/" + fileName;
			}

			BLFacade facade = FacadeBean.getBusinessLogic();

			File imageFile = (this.imagenPath != null && !this.imagenPath.isEmpty()) ? new File(FacesContext.getCurrentInstance().getExternalContext().getRealPath("/") + this.imagenPath) : null;

			facade.createSale(this.titulua, this.deskripzioa, statusValue, (float) this.prezioa, this.eguna, loginBean.getKorreoa(), imageFile);

			FacesContext.getCurrentInstance().getExternalContext().getFlash().setKeepMessages(true);

			FacesContext.getCurrentInstance().addMessage(null, 
					new FacesMessage(FacesMessage.SEVERITY_INFO, "Eskaintza sortuta", null));

			this.titulua = null;
			this.deskripzioa = null;
			this.prezioa = 0.0f;
			this.egoera = "Berria";
			this.eguna = new Date();
			this.uploadedFile = null;
			this.imagenPath = null;


			return null; 

		} catch (exceptions.SaleAlreadyExistException e) {
		    FacesContext.getCurrentInstance().addMessage(null,
		        new FacesMessage(FacesMessage.SEVERITY_ERROR, "Eskaintza hori jada existitzen da", null));
		    return null;
		} catch (exceptions.MustBeLaterThanTodayException e) {
		    FacesContext.getCurrentInstance().addMessage(null,
		        new FacesMessage(FacesMessage.SEVERITY_ERROR, e.getMessage(), null));
		    return null;
		} catch (Exception e) {
		    e.printStackTrace();
		    FacesContext.getCurrentInstance().addMessage(null,
		        new FacesMessage(FacesMessage.SEVERITY_ERROR, "Errorea: " + e, null));
		    return null;
		}
	}


	public String getTitulua() { return titulua; }
	public void setTitulua(String titulua) { this.titulua = titulua; }

	public String getDeskripzioa() { return deskripzioa; }
	public void setDeskripzioa(String deskripzioa) { this.deskripzioa = deskripzioa; }

	public double getPrezioa() { return prezioa; }
	public void setPrezioa(double prezioa) { this.prezioa = prezioa; }

	public String getEgoera() { return egoera; }
	public void setEgoera(String egoera) { this.egoera = egoera; }

	public Date getEguna() { return eguna; }
	public void setEguna(Date eguna) { this.eguna = eguna; }

	public Part getUploadedFile() { return uploadedFile; }
	public void setUploadedFile(Part uploadedFile) { this.uploadedFile = uploadedFile; }

	public String getImagenPath() { return imagenPath; }
	public void setImagenPath(String imagenPath) { this.imagenPath = imagenPath; }

	public Date getMinDate() {return minDate;}
	public void setMinDate(Date minDate) {this.minDate = minDate;}

}