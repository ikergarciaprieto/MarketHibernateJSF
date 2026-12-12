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

	public Sale getSale() {return sale;}
	public void setSale(Sale sale) {this.sale = sale;}
}