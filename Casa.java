public class Casa extends Imovel {
    boolean quintal;

    public Casa(String endereco, double valor, boolean quintal) {
        super(endereco, valor);
        this.quintal = quintal;
    }

    public void exibir() {
        System.out.println("Casa | " + endereco + " | " + valor + " | Quintal: " + (quintal ? "Sim" : "Não"));
    }
}