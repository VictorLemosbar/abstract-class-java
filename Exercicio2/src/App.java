public class App {
    public static void main(String[] args) throws Exception {

        Circulo redondo = new Circulo(20, 3.14);
        Retangulo retangular = new Retangulo(53, 80);

        System.out.println("A area do circulo é: " + redondo.calculcarArea());
        System.out.println("A area do retangulo é: " + retangular.calculcarArea());


    }
}
