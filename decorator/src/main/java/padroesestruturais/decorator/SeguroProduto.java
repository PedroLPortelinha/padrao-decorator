package padroesestruturais.decorator;

public class SeguroProduto extends ProdutoDecorator {

    public SeguroProduto(Produto produto) {
        super(produto);
    }

    public float getValorAdicional() {
        return 15.0f;
    }

    public String getNomeAdicional() {
        return "Seguro de Produto";
    }

}
