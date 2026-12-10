package bean.eredua;

import java.io.Serializable;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import domain.Sale;

@Named("eskaintzaIkusi")
@SessionScoped

public class EskaintzaIkusi implements Serializable {

	private static final long serialVersionUID = 1L;
	private Sale sale;
	
	/*public String getIrudia() {
	    if (sale == null || sale.getFile() == null || sale.getFile().length == 0) {
	        return null;
	    }
	    return java.util.Base64.getEncoder().encodeToString(sale.getImage());
	}*/

	public Sale getSale() {return sale;}
	public void setSale(Sale sale) {this.sale = sale;}
}