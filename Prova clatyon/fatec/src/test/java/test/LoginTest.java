package test;

import static org.junit.Assert.assertEquals;

import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import pageObject.LoginPO;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class LoginTest extends BaseTest{
public static LoginPO LoginPage;
	
	@BeforeClass
	public static void prepararTestes() {
		LoginPage = new LoginPO(driver);
	}
	
	@Test
	public void TC001_NaoDeveLogarNoSistemaComEmailESenhaVazios() {
		LoginPage.executarAcaoDeLogar("", "");
		
		String mensagem = LoginPage.obterMensagem();
		
		assertEquals(mensagem, "Informe usuário e senha, os campos não podem ser brancos.");
	}
	
	@Test
	public void TC004_NaoDeveLogarNoSistemaComEmailVazioESenhaIncorreta() {
		LoginPage.executarAcaoDeLogar("", "teste");
		
		String mensagem = LoginPage.obterMensagem();
		
		assertEquals(mensagem, "Informe usuário e senha, os campos não podem ser brancos.");
	}
	
	@Test
	public void TC009_DeveLogarNoSistemaComEmailESenhaCorretos() {
		LoginPage.executarAcaoDeLogar("admin@admin.com", "admin@123");
		
		assertEquals(LoginPage.obterTituloPagina(), "Controle de Produtos");
	}
}
