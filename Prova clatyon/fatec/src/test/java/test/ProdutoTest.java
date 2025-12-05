package test;

import static org.junit.Assert.assertEquals;

import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import pageObject.ProdutoPO;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ProdutoTest extends BaseTest{
public static ProdutoPO ProdutoPage;
	
	@BeforeClass
	public static void prepararTestes() {
		ProdutoPage = new ProdutoPO(driver);
	}
	
	@Test
	public void TC001_TodosOsCamposVazios() {
		ProdutoPage.executarCliqueDuploParaAdicionar();
		ProdutoPage.executarAcaoDeCriarProduto("", "", "", "", "");
		
		String mensagem = ProdutoPage.obterMensagem();
		
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
	}
	
	@Test
	public void TC002_CodigoPreenchidoERestanteVazio() {
		ProdutoPage.executarAcaoDeCriarProduto("vasco", "", "", "", "");
		
		String mensagem = ProdutoPage.obterMensagem();
		
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
	}
	
	@Test
	public void TC003_CodigoENomePreenchidosERestanteVazio() {
		ProdutoPage.executarAcaoDeCriarProduto("vasco", "botafogo", "", "", "");
		
		String mensagem = ProdutoPage.obterMensagem();
		
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
	}
	
	@Test
	public void TC004_Codigo_NomeEQuantidadePreenchidosERestanteVazio() {
		ProdutoPage.executarAcaoDeCriarProduto("vasco", "botafogo", "flamengo", "", "");
		
		String mensagem = ProdutoPage.obterMensagem();
		
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
	}
	
	@Test
	public void TC005_Codigo_Nome_QuantidadeEValorPreenchidoERestanteVazio() {
		ProdutoPage.executarAcaoDeCriarProduto("vasco", "botafogo", "flamengo", "fluminense", "");
		
		String mensagem = ProdutoPage.obterMensagem();
		
		assertEquals(mensagem, "Todos os campos são obrigatórios para o cadastro!");
	}
	
	@Test
	public void TC006_DeveCadastrarProdutoComTodosOsCamposCorretos() {
		ProdutoPage.executarAcaoDeCriarProduto("vasco", "botafogo", "flamengo", "fluminense", "RJ");
	}
}
