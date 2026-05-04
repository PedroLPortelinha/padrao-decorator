package padroesestruturais.decorator;

public class EmbrulhoPresente extends ProdutoDecorator {

    public EmbrulhoPresente(Produto produto) {
        super(produto);
    }

    public float getValorAdicional() {
        return 10.0f;
    }

    public String getNomeAdicional() {
        return "Embrulho de Presente";
    }

}
