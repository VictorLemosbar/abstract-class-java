public class Desenvolvedor extends Funcionario {

     private double alimentação;
     private double passagenOnibus;

     Desenvolvedor(String nome, double salario, double alimentação, double passagenOnibus) {
        super(nome, salario);
        this.alimentação = alimentação;
        this.passagenOnibus = passagenOnibus;
     }

    @Override
    public double calcularBonus() {
        return getSalario() + alimentação + passagenOnibus;
    }
    
}
