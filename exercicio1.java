public class Principal {
    public static void main(String[] args) {
        Pessoa p1 = new Pessoa("Roberta", 30, "F");
        Aluno a1 = new Aluno("Pedro", 20, "M", "A1234", "Direito");
        Professor prof1 = new Professor("Lúcia", 50, "F", "História", 6500.00);
        Funcionario f1 = new Funcionario("Marcelo", 35, "M", "Secretaria", true);

        System.out.println("--- Dados Iniciais ---");
        System.out.println(p1);
        System.out.println("Aluno: " + a1.getNome() + " | Curso: " + a1.getCurso());
        System.out.println("Professor: " + prof1.getNome() + " | Salário: R$" + String.format("%.2f", prof1.getSalario()));
        
        System.out.println("\n--- Teste de Métodos ---");
        
        a1.fazerAniv(); 
        
        prof1.receberAum(450.75); 
        
        f1.mudarTrabalho(); 
        
        a1.cancelarMatr(); 
    }
}

// ----------------------------------------------------
// 1. CLASSE BASE: PESSOA
// ----------------------------------------------------
class Pessoa {
    private String nome;
    private int idade;
    private String sexo;

    public Pessoa(String nome, int idade, String sexo) {
        this.nome = nome;
        this.idade = idade;
        this.sexo = sexo;
    }

    public void fazerAniv() {
        this.idade++;
        System.out.println("Parabéns, " + this.nome + "! Você agora tem " + this.idade + " anos.");
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }
    public String getSexo() { return sexo; }
    public void setSexo(String sexo) { this.sexo = sexo; }
    
    @Override
    public String toString() {
        return "Pessoa{" + "nome=" + nome + ", idade=" + idade + ", sexo=" + sexo + '}';
    }
}

// ----------------------------------------------------
// 2. SUBCLASSE: PROFESSOR (extends Pessoa)
// ----------------------------------------------------
class Professor extends Pessoa {
    private String especialidade;
    private double salario;

    public Professor(String nome, int idade, String sexo, String especialidade, double salario) {
        super(nome, idade, sexo); 
        this.especialidade = especialidade;
        this.salario = salario;
    }

    public void receberAum(double aumento) {
        this.salario += aumento;
        System.out.println("O salário de " + this.getNome() + " foi ajustado para R$" + String.format("%.2f", this.salario));
    }

    public String getEspecialidade() { return especialidade; }
    public void setEspecialidade(String especialidade) { this.especialidade = especialidade; }
    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
}

// ----------------------------------------------------
// 3. SUBCLASSE: FUNCIONARIO (extends Pessoa)
// ----------------------------------------------------
class Funcionario extends Pessoa {
    private String setor;
    private boolean trabalhando;

    public Funcionario(String nome, int idade, String sexo, String setor, boolean trabalhando) {
        super(nome, idade, sexo);
        this.setor = setor;
        this.trabalhando = trabalhando;
    }

    public void mudarTrabalho() {
        this.trabalhando = !this.trabalhando;
        String status = this.trabalhando ? "ativo" : "de folga";
        System.out.println("O status de trabalho de " + this.getNome() + " (Setor: " + this.setor + ") foi alterado para: " + status + ".");
    }

    public String getSetor() { return setor; }
    public void setSetor(String setor) { this.setor = setor; }
    public boolean isTrabalhando() { return trabalhando; }
    public void setTrabalhando(boolean trabalhando) { this.trabalhando = trabalhando; }
}

// ----------------------------------------------------
// 4. SUBCLASSE: ALUNO (extends Pessoa)
// ----------------------------------------------------
class Aluno extends Pessoa {
    private String matr;
    private String curso;

    public Aluno(String nome, int idade, String sexo, String matr, String curso) {
        super(nome, idade, sexo);
        this.matr = matr;
        this.curso = curso;
    }

    public void cancelarMatr() {
        System.out.println("A matrícula " + this.matr + " do aluno " + this.getNome() + " no curso de " + this.curso + " foi cancelada.");
    }

    public String getMatr() { return matr; }
    public void setMatr(String matr) { this.matr = matr; }
    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }
}