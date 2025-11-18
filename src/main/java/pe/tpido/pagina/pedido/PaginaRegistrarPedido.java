package pe.tpido.pagina.pedido;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

import pe.tpido.pagina.base.PaginaBase;

public class PaginaRegistrarPedido extends PaginaBase{
	
	@FindBy(id = "cboProducto")
	WebElement cboProducto;

	@FindBy(xpath = "(//div[contains(@id, 'cboProducto_panel')]//li)[1]")  // índice 0
	WebElement opcionIndice0;

	@FindBy(xpath = "(//div[contains(@id, 'cboProducto_panel')]//li)[2]")  // índice 1
	WebElement opcionIndice1;

	@FindBy(xpath = "(//div[contains(@id, 'cboProducto_panel')]//li)[3]")  // índice 2
	WebElement opcionIndice2;
	
	@FindBy(xpath = "//input[contains(@id, 'spCantidad_input')]")
	WebElement spCantidadInput;
	
	@FindBy(xpath = "//button[.//span[contains(text(), 'Guardar')]]")
	WebElement btnGuardar;
	
	
	public PaginaRegistrarPedido(WebDriver driver) {
		super(driver);
	}

}
