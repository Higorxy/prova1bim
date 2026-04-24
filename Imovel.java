public abstract class Imovel {
    String endereco;
    double valor;

    public Imovel(String endereco, double valor) {
        this.endereco = endereco;
        this.valor = valor;
    }

    public abstract void exibir();
}