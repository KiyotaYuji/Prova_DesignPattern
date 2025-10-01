package ex1;

public class Main {
    public static void main(String[] args) {
        TransporteFactory terrestreFactory = new TransporteTerrestreFactory();
        TransporteFactory aereoFactory = new TransporteAereoFactory();
        TransporteFactory maritimoFactory = new TransporteMaritimoFactory();

        Transporte terrestre = terrestreFactory.criarTransporte(100.0);
        Transporte aereo = aereoFactory.criarTransporte(50.0);
        Transporte maritimo = maritimoFactory.criarTransporte(25.0);

        System.out.println("Transporte " + terrestre.getTipo() + ": R$ " + terrestre.calcularPreco());
        System.out.println("Transporte " + aereo.getTipo() + ": R$ " + aereo.calcularPreco());
        System.out.println("Transporte " + maritimo.getTipo() + ": R$ " + maritimo.calcularPreco());
    }
}
