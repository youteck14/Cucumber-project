package pe.tpido.usuario.registrar;

import static org.assertj.core.api.Assertions.assertThat;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import pe.tpido.driver.TpidoDriver;
import pe.tpido.driver.TpidoDriver.Navegador;
import pe.tpido.pagina.login.PaginaLogin;
import pe.tpido.pagina.usuario.PaginaRegistrarCliente;

public class RegistrarClienteStep {

	WebDriver driver;
	PaginaLogin paginaLogin;
	PaginaRegistrarCliente paginaRegistrarCliente;

	@Before
	public void configuracionInicial() {
		driver = TpidoDriver.getDriver(Navegador.CHROME);

		paginaLogin = new PaginaLogin(driver);
		paginaRegistrarCliente = new PaginaRegistrarCliente(driver);
	}

	@After
	public void cerrarDriver() {
		if (driver != null) {
			driver.quit();
		}
	}

	@Dado("que cargo la página de inicio de TPido")
	public void cargarPaginaInicio() {
		paginaLogin.cargarPagina();

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Y("inicio sesión con el usuario {string} y clave {string}")
	public void iniciarSesion(String usuario, String clave) {
		paginaLogin.iniciarSesion(usuario, clave);

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Cuando("hago clic en registrar nuevo usuario")
	public void hacerClicEnRegistrarNuevoUsuario() {
		paginaRegistrarCliente = new PaginaRegistrarCliente(driver);

		paginaRegistrarCliente.cargarPagina();
	}

	@Y("ingreso el nombre {string}")
	public void ingresarNombre(String nombre) {
		paginaRegistrarCliente.ingresarNombre(nombre);
	}

	@Y("ingreso el apellido {string}")
	public void ingresarApellido(String apellido) {
		paginaRegistrarCliente.ingresarApellido(apellido);
	}

	@Y("ingreso el correo {string}")
	public void ingresarCorreo(String correo) {
		paginaRegistrarCliente.ingresarCorreo(correo);
	}

	@Y("ingreso la clave {string}")
	public void ingresarClave(String clave) {
		paginaRegistrarCliente.ingresarClave(clave);
	}

	@Y("hago clic en el botón guardar")
	public void hacerClicEnGuardar() {
		paginaRegistrarCliente.hacerClicEnGuardar();
	}

	@Entonces("el sistema muestra el mensaje {string}")
	public void verificarMensaje(String mensajeEsperado) {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		String mensajeReal = paginaRegistrarCliente.getMensajeRespuesta();
		assertThat(mensajeReal)
			.as("Verificar que el mensaje mostrado sea el esperado")
			.isEqualTo(mensajeEsperado);		
	}
}
