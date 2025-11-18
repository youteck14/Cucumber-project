package pe.tpido.pedido;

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
import pe.tpido.pagina.categoria.PaginaRegistrarPedido;
import pe.tpido.pagina.login.PaginaLogin;

public class RealizarPedidoStep {

	WebDriver driver;
	PaginaLogin paginaLogin;
	PaginaRegistrarPedido paginaRegistrarPedido;

	@Before
	public void configuracionInicial() {
		driver = TpidoDriver.getDriver(Navegador.CHROME);

		paginaLogin = new PaginaLogin(driver);
		paginaRegistrarPedido = new PaginaRegistrarPedido(driver);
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

	@Cuando("inicio sesión con el correo {string} y clave {string}")
	public void iniciarSesionConCorreo(String correo, String clave) {
		paginaLogin.iniciarSesion(correo, clave);

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Y("cargo la página de pedidos")
	public void cargarPaginaPedidos() {
		paginaRegistrarPedido = new PaginaRegistrarPedido(driver);
		paginaRegistrarPedido.cargarPagina();

		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	@Y("ingreso el producto {string}")
	public void ingresarProducto(String producto) {
		paginaRegistrarPedido.seleccionarProductoPorNombre(producto);
	}

	@Y("ingreso la cantidad {string}")
	public void ingresarCantidad(String cantidad) {
		paginaRegistrarPedido.ingresarCantidad(cantidad);
	}

	@Y("hago clic en guardar pedido")
	public void hacerClicEnGuardarPedido() {
		paginaRegistrarPedido.hacerClicEnGuardar();
	}

	@Entonces("el sistema muestra el mensaje de confirmación {string}")
	public void verificarMensajeConfirmacion(String mensajeEsperado) {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		String mensajeReal = paginaRegistrarPedido.getMensaje();
		assertThat(mensajeReal)
			.as("Verificar que el mensaje mostrado sea el esperado")
			.isEqualTo(mensajeEsperado);
	}
}
