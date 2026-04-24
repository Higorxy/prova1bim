public class Imobiliaria {
    public Contrato[] contratos = new Contrato[10];
    int qtd = 0;

    public void adicionar(Contrato c) {
        if (qtd < 10) {
            contratos[qtd++] = c;
        } else {
            System.out.println("Limite atingido!");
        }
    }

    public void listarAtivos() {
        for (int i = 0; i < qtd; i++) {
            if (contratos[i].ativo()) {
                System.out.println("Índice: " + i);
                contratos[i].mostrar();
            }
        }
    }
}