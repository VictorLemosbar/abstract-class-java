public class Circulo  extends FormaGeometrica{

    private double raio;
    private double phi;

    Circulo(double raio, double phi) {
        this.raio = raio;
        this.phi = phi;
    }

    @Override
    public double calculcarArea() {
        return raio  * phi * 2;
    }
    
}
