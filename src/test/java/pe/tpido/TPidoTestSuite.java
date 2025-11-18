package pe.tpido;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

import pe.tpido.pedido.RealizarPedidoTest;
import pe.tpido.usuario.registrar.RegistrarClienteTest;

@Suite
@SuiteDisplayName("TPido - Suite de Pruebas Completa")
@SelectClasses({
    RegistrarClienteTest.class,  
    RealizarPedidoTest.class     
})
public class TPidoTestSuite {
    
}
