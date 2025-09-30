public class Retangulo extends FormaGeometrica{

    private double largura;
    private double altura;

    Retangulo(double largura, double altura) {
        this.altura = altura;
        this.largura = largura;
    }

    @Override
    public double calculcarArea() {
        return largura * altura;
    }

}
