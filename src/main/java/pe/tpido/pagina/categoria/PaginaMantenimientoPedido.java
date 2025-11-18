package pe.tpido.pagina.categoria;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pe.tpido.pagina.base.PaginaBase;

public class PaginaMantenimientoPedido extends PaginaBase{
	
	public PaginaMantenimientoPedido(WebDriver driver) {
		super(driver);
	}
	
	public PaginaRegistrarPedido cargarPaginaRegistrarPedido() {
		return new PaginaRegistrarPedido(driver);
	}
}
