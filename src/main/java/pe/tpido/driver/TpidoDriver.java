package pe.tpido.driver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TpidoDriver {
	
	public enum Navegador {
	    CHROME, FIREFOX, EDGE
	}

	    private TpidoDriver() {
	    }

		public static WebDriver getDriver(Navegador navegador) {

	        if (navegador == Navegador.FIREFOX) {
	            return getFirefoxDriver();

	        } else if (navegador == Navegador.EDGE) {
	            return getEdgeDriver();
	        }

	        return getChromeDriver();
	    }

	    // Crea un WebDriver para Chrome y aplica configuración común
	    private static WebDriver getChromeDriver() {
	        return aplicarConfiguracionComun(new ChromeDriver());
	    }

	    // Crea un WebDriver para Edge y aplica configuración común
	    private static WebDriver getEdgeDriver() {
	        return aplicarConfiguracionComun(new EdgeDriver());
	    }

	    // Crea un WebDriver para Firefox y aplica configuración común
	    private static WebDriver getFirefoxDriver() {
	        return aplicarConfiguracionComun(new FirefoxDriver());
	    }

	    public static WebDriver aplicarConfiguracionComun(WebDriver driver) {
	        driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	        return driver;
	    }
	}

