public class Gerente extends Funcionario{

    private double alimentação;

    Gerente(String nome, double salario, double alimentação){
        super(nome, salario);
        this.alimentação = alimentação;
    }

    @Override
    public double calcularBonus() {
        return getSalario() + alimentação;
    }
    


}
