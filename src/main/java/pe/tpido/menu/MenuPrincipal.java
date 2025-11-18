package pe.tpido.menu;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import pe.tpido.pagina.categoria.PaginaMantenimientoPedido;

public class MenuPrincipal {
	
	@FindBy(xpath ="//div[@class='btn-show active']")
	WebElement menu;
	
	@FindBy(xpath = "//span[contains(@class, 'list-collapse') and not(contains(@class, 'active')) and contains(text(), 'Pedido')]")
	WebElement spanPedido;
	
	@FindBy(xpath = "//a[contains(text(), 'Registrar Pedido')]")
	WebElement linkRegistrarPedido;
	
	WebDriver driver;
	
	public MenuPrincipal(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public PaginaMantenimientoPedido cargarPaginaMantenimientoPedido() {
		menu.click();
		spanPedido.click();
		linkRegistrarPedido.click();		
		return new PaginaMantenimientoPedido(driver);
	}
}

