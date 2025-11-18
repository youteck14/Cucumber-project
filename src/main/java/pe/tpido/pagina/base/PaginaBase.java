package pe.tpido.pagina.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import pe.tpido.menu.MenuPrincipal;

public class PaginaBase {
	
	protected WebDriver driver;
	protected WebDriverWait driverWait;
	protected MenuPrincipal menuPrincipal;
	
	public PaginaBase(WebDriver driver) {
		this.driver = driver;
		this.driverWait = new WebDriverWait(driver, Duration.ofSeconds(30));
		this.menuPrincipal = new MenuPrincipal(driver);
		PageFactory.initElements(driver, this);
	}
	
	
}
