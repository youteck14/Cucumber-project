package pe.tpido.usuario.registrar;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import io.cucumber.core.options.Constants;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features/usuario")
@ConfigurationParameter(
	key = Constants.GLUE_PROPERTY_NAME,
	value = "pe.tpido.usuario.registrar"
)
@ConfigurationParameter(
	key = Constants.PLUGIN_PROPERTY_NAME,
	value = "io.cucumber.core.plugin.SerenityReporterParallel,pretty,html:target/cucumber-reports/cucumber.html,json:target/cucumber-reports/cucumber.json"
)
@ConfigurationParameter(
	key = Constants.FILTER_TAGS_PROPERTY_NAME,
	value = ""
)
public class RegistrarClienteTest {
	
}
