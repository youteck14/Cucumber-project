package pe.tpido.pagina.usuario;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import pe.tpido.pagina.base.PaginaBase;

public class PaginaRegistrarCliente extends PaginaBase{
	
	@FindBy(linkText = "Registrar nuevo usuario")
	WebElement linkRegistrarUsuario;
	
	@FindBy(id="txtNombre")
	WebElement txtNombre;
	
	@FindBy(id="txtApellido")
	WebElement txtApellido;
	
	@FindBy(id="txtCorreo")
	WebElement txtCorreo;
	
	@FindBy(id = "txtClave")
	WebElement txtClave;	
	
	@FindBy(id="btnGuardar")
	WebElement btnGuardar;
	
	@FindBy(xpath="//div[@class='title-main']")
	WebElement lblMensaje;
	
	@FindBy(xpath="//span[@class='ui-messages-info-summary']")
	WebElement lblMensajeCorrecto;
	
	@FindBy(xpath="//span[@class='ui-messages-warn-summary']")
	WebElement lblMensajeCorreoExistente;
	
	@FindBy(xpath="//span[@class='ui-messages-error-summary']")
	WebElement lblMensajeCorreoNoValido;
	
	@FindBy(xpath = "//a[contains(text(), 'Volver a Inicio')]")
	WebElement linkVolverInicio;
	
	
	public PaginaRegistrarCliente(WebDriver driver) {
		super(driver);
	}

	public void cargarPagina() {
		linkRegistrarUsuario.click();

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	public void volverAPaginaPrincipal() {
		driver.get("http://localhost:8080/TPidoWeb");
	}

	public void ingresarNombre(String nombre) {
		txtNombre.clear();
		txtNombre.sendKeys(nombre);
	}

	public void ingresarApellido(String apellido) {
		txtApellido.clear();
		txtApellido.sendKeys(apellido);
	}

	public void ingresarCorreo(String correo) {
		txtCorreo.clear();
		txtCorreo.sendKeys(correo);
	}

	public void ingresarClave(String clave) {
		txtClave.clear();
		txtClave.sendKeys(clave);
	}

	public void hacerClicEnGuardar() {
		btnGuardar.click();
	}

	public String getMensaje() {
		return lblMensaje.getText();
	}

	public String getMensajeCorrecto() {
		try {
			return lblMensajeCorrecto.getText();
		} catch (Exception e) {
			return "";
		}
	}

	public String getMensajeCorreoExistente() {
		try {
			return lblMensajeCorreoExistente.getText();
		} catch (Exception e) {
			return "";
		}
	}

	public String getMensajeCorreoNoValido() {
		try {
			return lblMensajeCorreoNoValido.getText();
		} catch (Exception e) {
			return "";
		}
	}

	public String getMensajeRespuesta() {
		String mensaje = getMensajeCorrecto();
		if (!mensaje.isEmpty()) return mensaje;

		mensaje = getMensajeCorreoExistente();
		if (!mensaje.isEmpty()) return mensaje;

		mensaje = getMensajeCorreoNoValido();
		if (!mensaje.isEmpty()) return mensaje;

		return "";
	}
}
