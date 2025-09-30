public abstract class Funcionario {

    private String nome;
    private double salario;

    Funcionario(String nome, double salario) {
        this.salario = salario;
        this.nome = nome;

    }

    public abstract double calcularBonus();

    public double getSalario() {
        return salario;
    }
    
}
