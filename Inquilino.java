public class Inquilino {
    String nome;
    String cpf;
    String telefone;

    public Inquilino(String nome, String cpf, String telefone) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }

    public String toString() {
        return nome + " | CPF: " + cpf + " | Tel: " + telefone;
    }
}