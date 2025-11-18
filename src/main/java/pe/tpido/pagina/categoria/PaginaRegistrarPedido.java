package pe.tpido.pagina.categoria;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pe.tpido.menu.MenuPrincipal;
import pe.tpido.pagina.base.PaginaBase;

public class PaginaRegistrarPedido extends PaginaBase {
	
	@FindBy(id = "txtNombre")
	WebElement txtNombre;

	@FindBy(id = "txtProducto")
	WebElement txtProducto;

	@FindBy(id = "txtCantidad")
	WebElement txtCantidad;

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
	
	@FindBy(id= "j_idt41")
	WebElement btnGuardar;

	@FindBy(xpath ="//span[@class='ui-messages-info-summary'] | //span[@class='ui-messages-error-summary']")
	WebElement lblMensaje;
	
	public PaginaRegistrarPedido(WebDriver driver) {
		super(driver);
	}
	
	public void cargarPagina() {
		menuPrincipal
			.cargarPaginaMantenimientoPedido()
			.cargarPaginaRegistrarPedido();
	}

	public void seleccionarProductoPorNombre(String nombreProducto) {
	    cboProducto.click();
	    
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//div[contains(@id, 'cboProducto_panel')]")
	    ));
	    
	    WebElement opcion = driver.findElement(
	        By.xpath("//div[contains(@id, 'cboProducto_panel')]//li[contains(text(), '" + nombreProducto + "')]")
	    );
	    opcion.click();
	}

	public void ingresarCantidad(String cantidad) {
		spCantidadInput.clear();
		spCantidadInput.sendKeys(cantidad);
	}

	public void hacerClicEnGuardar() {
		btnGuardar.click();
	}

	public void guardar(String categoria) {
		txtNombre.clear();
		txtNombre.sendKeys(categoria);

		btnGuardar.click();
	}

	public String getMensaje() {

		String xpathMensaje = "//span[@class='ui-messages-info-summary'] | //span[@class='ui-messages-error-summary']";
		driverWait.until(ExpectedConditions.not(ExpectedConditions.textToBe(By.xpath(xpathMensaje), "")));

		return lblMensaje.getText();
	}
	
}
