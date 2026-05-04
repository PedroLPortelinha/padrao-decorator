package padroesestruturais.decorator;

public abstract class ProdutoDecorator implements Produto {

    private Produto produto;

    public ProdutoDecorator(Produto produto) {
        this.produto = produto;
    }

    public Produto getProduto() {
        return produto;
    }

    public abstract float getValorAdicional();

    public abstract String getNomeAdicional();

    public float getPreco() {
        return this.produto.getPreco() + this.getValorAdicional();
    }

    public String getDescricao() {
        return this.produto.getDescricao() + " + " + this.getNomeAdicional();
    }

}
