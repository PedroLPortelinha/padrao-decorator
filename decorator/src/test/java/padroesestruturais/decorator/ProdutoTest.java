package padroesestruturais.decorator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProdutoTest {

    @Test
    void deveRetornarPrecoProdutoSemAdicionais() {
        Produto produto = new ProdutoFisico("Notebook", 2000.0f);

        assertEquals(2000.0f, produto.getPreco());
    }

    @Test
    void deveRetornarPrecoProdutoComEmbrulhoPresente() {
        Produto produto = new EmbrulhoPresente(new ProdutoFisico("Notebook", 2000.0f));

        assertEquals(2010.0f, produto.getPreco());
    }

    @Test
    void deveRetornarPrecoProdutoComSeguroProduto() {
        Produto produto = new SeguroProduto(new ProdutoFisico("Notebook", 2000.0f));

        assertEquals(2015.0f, produto.getPreco());
    }

    @Test
    void deveRetornarPrecoProdutoComEntregaExpresso() {
        Produto produto = new EntregaExpresso(new ProdutoFisico("Notebook", 2000.0f));

        assertEquals(2020.0f, produto.getPreco());
    }

    @Test
    void deveRetornarPrecoProdutoComEmbrulhoMaisSeguro() {
        Produto produto = new EmbrulhoPresente(new SeguroProduto(new ProdutoFisico("Notebook", 2000.0f)));

        assertEquals(2025.0f, produto.getPreco());
    }

    @Test
    void deveRetornarPrecoProdutoComEmbrulhoMaisEntregaExpresso() {
        Produto produto = new EmbrulhoPresente(new EntregaExpresso(new ProdutoFisico("Notebook", 2000.0f)));

        assertEquals(2030.0f, produto.getPreco());
    }

    @Test
    void deveRetornarPrecoProdutoComSeguroMaisEntregaExpresso() {
        Produto produto = new SeguroProduto(new EntregaExpresso(new ProdutoFisico("Notebook", 2000.0f)));

        assertEquals(2035.0f, produto.getPreco());
    }

    @Test
    void deveRetornarPrecoProdutoComTodosAdicionais() {
        Produto produto = new EmbrulhoPresente(new SeguroProduto(new EntregaExpresso(new ProdutoFisico("Notebook", 2000.0f))));

        assertEquals(2045.0f, produto.getPreco());
    }

    @Test
    void deveRetornarDescricaoProdutoSemAdicionais() {
        Produto produto = new ProdutoFisico("Notebook", 2000.0f);

        assertEquals("Notebook", produto.getDescricao());
    }

    @Test
    void deveRetornarDescricaoProdutoComEmbrulhoPresente() {
        Produto produto = new EmbrulhoPresente(new ProdutoFisico("Notebook", 2000.0f));

        assertEquals("Notebook + Embrulho de Presente", produto.getDescricao());
    }

    @Test
    void deveRetornarDescricaoProdutoComSeguroProduto() {
        Produto produto = new SeguroProduto(new ProdutoFisico("Notebook", 2000.0f));

        assertEquals("Notebook + Seguro de Produto", produto.getDescricao());
    }

    @Test
    void deveRetornarDescricaoProdutoComEntregaExpresso() {
        Produto produto = new EntregaExpresso(new ProdutoFisico("Notebook", 2000.0f));

        assertEquals("Notebook + Entrega Expresso", produto.getDescricao());
    }

    @Test
    void deveRetornarDescricaoProdutoComEmbrulhoMaisSeguro() {
        Produto produto = new EmbrulhoPresente(new SeguroProduto(new ProdutoFisico("Notebook", 2000.0f)));

        assertEquals("Notebook + Seguro de Produto + Embrulho de Presente", produto.getDescricao());
    }

    @Test
    void deveRetornarDescricaoProdutoComTodosAdicionais() {
        Produto produto = new EmbrulhoPresente(new SeguroProduto(new EntregaExpresso(new ProdutoFisico("Notebook", 2000.0f))));

        assertEquals("Notebook + Entrega Expresso + Seguro de Produto + Embrulho de Presente", produto.getDescricao());
    }

}
