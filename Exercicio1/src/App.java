public class App {

    
    public static void main(String[] args) throws Exception {

        Desenvolvedor dev = new Desenvolvedor("Thiago", 1500, 400, 200);

        Gerente chefe = new Gerente("Lucas", 5000, 200);

        System.out.println("O valor do bonus do desenvolvedor é: " + dev.calcularBonus());
        System.out.println("O valor do bonus do gerente é: " + chefe.calcularBonus());

    }
}
