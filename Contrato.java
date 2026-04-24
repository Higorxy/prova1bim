public class Contrato {
    Inquilino inquilino;
    Imovel imovel;
    int meses;
    boolean encerrado;

    public Contrato(Inquilino inquilino, Imovel imovel, int meses) {
        this.inquilino = inquilino;
        this.imovel = imovel;
        this.meses = meses;
        this.encerrado = false;
    }

    public void encerrar() {
        encerrado = true;
    }

    public boolean ativo() {
        return !encerrado;
    }

    public void mostrar() {
        System.out.println("\n--- CONTRATO ---");
        System.out.println(inquilino);
        imovel.exibir();
        System.out.println("Meses: " + meses);
        System.out.println("Total: R$ " + (meses * imovel.valor));
        System.out.println("Status: " + (encerrado ? "Encerrado" : "Ativo"));
    }
}