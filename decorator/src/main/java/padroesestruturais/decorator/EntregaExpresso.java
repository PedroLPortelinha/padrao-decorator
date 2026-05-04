package padroesestruturais.decorator;

public class EntregaExpresso extends ProdutoDecorator {

    public EntregaExpresso(Produto produto) {
        super(produto);
    }

    public float getValorAdicional() {
        return 20.0f;
    }

    public String getNomeAdicional() {
        return "Entrega Expresso";
    }

}
