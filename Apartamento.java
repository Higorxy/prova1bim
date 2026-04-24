public class Apartamento extends Imovel {
    int andar;

    public Apartamento(String endereco, double valor, int andar) {
        super(endereco, valor);
        this.andar = andar;
    }

    public void exibir() {
        System.out.println("Apartamento | " + endereco + " | " + valor + " | Andar: " + andar);
    }
}