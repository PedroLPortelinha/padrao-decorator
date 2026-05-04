package padroesestruturais.decorator;

public class ProdutoFisico implements Produto {

    private String nome;
    private float preco;

    public ProdutoFisico(String nome, float preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public float getPreco() {
        return preco;
    }

    public String getDescricao() {
        return nome;
    }

}
