import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            Imobiliaria im = new Imobiliaria();

            // Vetores simples pra guardar dados
            Inquilino[] inquilinos = new Inquilino[10];
            Imovel[] imoveis = new Imovel[10];
            int qtdInq = 0;
            int qtdIm = 0;

            int op;

            do {
                System.out.println("\n--- MENU ---");
                System.out.println("1 - Cadastrar Inquilino");
                System.out.println("2 - Cadastrar Imóvel");
                System.out.println("3 - Cadastrar Contrato");
                System.out.println("4 - Encerrar Contrato");
                System.out.println("5 - Listar Contratos Ativos");
                System.out.println("6 - Demonstração");
                System.out.println("0 - Sair");

                op = sc.nextInt();
                sc.nextLine();

                switch (op) {

                    case 1:
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();
                        System.out.print("CPF: ");
                        String cpf = sc.nextLine();
                        System.out.print("Telefone: ");
                        String tel = sc.nextLine();

                        inquilinos[qtdInq++] = new Inquilino(nome, cpf, tel);
                        break;

                    case 2:
                        System.out.println("1 - Apartamento | 2 - Casa");
                        int tipo = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Endereço: ");
                        String end = sc.nextLine();
                        System.out.print("Valor: ");
                        double val = sc.nextDouble();

                        if (tipo == 1) {
                            System.out.print("Andar: ");
                            int andar = sc.nextInt();
                            imoveis[qtdIm++] = new Apartamento(end, val, andar);
                        } else {
                            System.out.print("Tem quintal? (true/false): ");
                            boolean q = sc.nextBoolean();
                            imoveis[qtdIm++] = new Casa(end, val, q);
                        }
                        break;

                    case 3:
                        System.out.println("Escolha o inquilino:");
                        for (int i = 0; i < qtdInq; i++) {
                            System.out.println(i + " - " + inquilinos[i]);
                        }
                        int iEscolhido = sc.nextInt();

                        System.out.println("Escolha o imóvel:");
                        for (int i = 0; i < qtdIm; i++) {
                            System.out.println(i);
                            imoveis[i].exibir();
                        }
                        int imEscolhido = sc.nextInt();

                        System.out.print("Meses: ");
                        int meses = sc.nextInt();

                        Contrato c = new Contrato(
                                inquilinos[iEscolhido],
                                imoveis[imEscolhido],
                                meses
                        );

                        im.adicionar(c);
                        break;

                    case 4:
                        System.out.print("Índice do contrato para encerrar: ");
                        int idx = sc.nextInt();
                        im.contratos[idx].encerrar();
                        break;

                    case 5:
                        im.listarAtivos();
                        break;

                    case 6:
                        // DEMONSTRAÇÃO
                        Inquilino i1 = new Inquilino("João", "111", "999");
                        Inquilino i2 = new Inquilino("Maria", "222", "888");

                        Imovel ap = new Apartamento("Centro", 1000, 2);
                        Imovel casa = new Casa("Bairro", 1500, true);

                        Contrato c1 = new Contrato(i1, ap, 12);
                        Contrato c2 = new Contrato(i2, casa, 6);

                        c1.encerrar();

                        im.adicionar(c1);
                        im.adicionar(c2);

                        im.listarAtivos();
                        break;
                }

            } while (op != 0);
        }
    }
}
// entrega
