package pe.tpido.pagina.login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pe.tpido.pagina.base.PaginaBase;

public class PaginaLogin extends PaginaBase{
	
	@FindBy(id="txtUsuario")
	WebElement txtUsuario;	
		
	@FindBy(id="txtClave")
	WebElement txtClave;
	
	@FindBy(id="btnIniciarSesion")
	WebElement btnIniciarSesion;
	
	
	public PaginaLogin(WebDriver driver) {
		super(driver);
	}
	
	public void cargarPagina() {
		driver.get("http://localhost:8080/TPidoWeb/");
	}
	
	public void iniciarSesion(String usuario, String clave) {
		txtUsuario.clear();
		txtUsuario.sendKeys(usuario);
		
		txtClave.clear();
		txtClave.sendKeys(clave);
		
		btnIniciarSesion.click();
	}
	
}
