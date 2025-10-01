package ex1;

public class TransporteTerrestreFactory extends TransporteFactory {
    @Override
    public Transporte criarTransporte(double valor) {
        return new TransporteTerrestre(valor);
    }
}