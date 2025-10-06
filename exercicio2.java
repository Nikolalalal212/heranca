package modelo;

public class Pessoa {
    private String nome;
    private String endereco;
    private String telefone;

    public Pessoa() {
    }

    public Pessoa(String nome) {
        this.nome = nome;
    }

    public Pessoa(String nome, String endereco, String telefone) {
        this.nome = nome;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    @Override
    public String toString() {
        return "Pessoa [Nome=" + nome + ", Endereço=" + endereco + ", Telefone=" + telefone + "]";
    }
    
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa();
        p1.setNome("Ana Maria");
        p1.setTelefone("(11) 98765-4321");
        System.out.println("Pessoa 1 (Padrão): " + p1);

        Pessoa p2 = new Pessoa("João da Silva");
        p2.setEndereco("Rua das Flores, 100");
        System.out.println("Pessoa 2 (Apenas Nome): " + p2);

        Pessoa p3 = new Pessoa("Carlos Henrique", "Av. Principal, 500", "(21) 91234-5678");
        System.out.println("Pessoa 3 (Completo): " + p3);
    }
}