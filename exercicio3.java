package modelo;
// ----------------------------------------------------
// Fornecedor
// ----------------------------------------------------
public class Fornecedor extends Pessoa {
    private double valorCredito;
    private double valorDivida;

    public Fornecedor() {
        super(); 
    }

    public Fornecedor(String nome, String endereco, String telefone, 
                      double valorCredito, double valorDivida) {
        super(nome, endereco, telefone); 
        this.valorCredito = valorCredito;
        this.valorDivida = valorDivida;
    }

    public double getValorCredito() {
        return valorCredito;
    }

    public double getValorDivida() {
        return valorDivida;
    }

    public void setValorCredito(double valorCredito) {
        this.valorCredito = valorCredito;
    }

    public void setValorDivida(double valorDivida) {
        this.valorDivida = valorDivida;
    }

    public double obterSaldo() {
        return this.valorCredito - this.valorDivida;
    }
    
    @Override
    public String toString() {
        return "Fornecedor: " + getNome() + 
               "\n  Endereço: " + getEndereco() + 
               "\n  Telefone: " + getTelefone() +
               "\n  Crédito Máximo: R$" + String.format("%.2f", valorCredito) +
               "\n  Dívida Atual: R$" + String.format("%.2f", valorDivida) +
               "\n  Saldo (Crédito - Dívida): R$" + String.format("%.2f", obterSaldo());
    }
}

// ----------------------------------------------------
// TesteFornecedor
// ----------------------------------------------------
package modelo;

public class TesteFornecedor {

    public static void main(String[] args) {
        System.out.println("--- Teste da Classe Fornecedor ---");

        Fornecedor fornecedorA = new Fornecedor(
            "Distribuidora Alfa", 
            "Rua da Indústria, 45", 
            "(81) 9988-7766",
            10000.00, 
            4500.00
        );

        System.out.println("\n--- Fornecedor A (Inicializado) ---");
        System.out.println(fornecedorA);
        
        double saldoA = fornecedorA.obterSaldo();
        System.out.println("\n[Teste] Saldo calculado para Fornecedor A: R$" + String.format("%.2f", saldoA));
        
        System.out.println("\n--- Atualizações de Dados ---");
        
        fornecedorA.setEndereco("Rua da Indústria, 45 - Novo Endereço");
        System.out.println("Endereço atualizado: " + fornecedorA.getEndereco());

        fornecedorA.setValorDivida(5500.00); 
        System.out.println("Dívida atualizada: R$" + String.format("%.2f", fornecedorA.getValorDivida()));
        
        System.out.println("\n--- Novo Cálculo de Saldo ---");
        System.out.println("Novo Saldo: R$" + String.format("%.2f", fornecedorA.obterSaldo()));
        
        Fornecedor fornecedorB = new Fornecedor();
        
        fornecedorB.setNome("Fornecedora Beta");
        fornecedorB.setTelefone("(11) 5555-4444");
        
        fornecedorB.setValorCredito(5000.00);
        fornecedorB.setValorDivida(500.00);
        
        System.out.println("\n--- Fornecedor B (Padrão + Setters) ---");
        System.out.println(fornecedorB);
    }
}