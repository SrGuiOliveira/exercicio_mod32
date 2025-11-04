package gui;

import static org.junit.Assert.assertNotNull;

import org.junit.Test;

import gui.dao.IProdutoDAO;
import gui.dao.ProdutoDAO;
import gui.domain.Produto;

public class ProdutoTest {
	
	private IProdutoDAO produtoDAO;
	
	public ProdutoTest() {
		produtoDAO = new ProdutoDAO();
	}
	
	@Test
	public void cadastrar() {
		Produto produto = new Produto();
		produto.setNome("Smartphone");
		produto.setDescricao("Android 16 256GB 12GB RAM");
		
		produtoDAO.cadastrar(produto);
		
		assertNotNull(produto);
		assertNotNull(produto.getId());

	}
}
