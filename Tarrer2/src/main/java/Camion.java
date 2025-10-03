public class Camion extends Vehiculo implements Transportable {
    private final double capacidadToneladas;

    public Camion(String marca, String modelo, int anio, double capacidadToneladas) {
        super(marca, modelo, anio);
        this.capacidadToneladas = capacidadToneladas;
    }

    @Override
    public void arrancar() {
        System.out.println("El camión " + marca + " está encendiendo su motor diésel.");
    }

    @Override
    public void detener() {
        System.out.println("El camión " + marca + " ha parado por completo.");
    }

    @Override
    public int capacidadTransporte() {
        return (int) capacidadToneladas;
    }
}
