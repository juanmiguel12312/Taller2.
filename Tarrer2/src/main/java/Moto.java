public class Moto extends Vehiculo implements Transportable {

    public Moto(String marca, String modelo, int anio) {
        super(marca, modelo, anio);
    }

    public Moto(String marca, String modelo, int anio, String tipo) {
        super(marca, modelo, anio);
    }

    @Override
    public void arrancar() {
        System.out.println("La motocicleta " + marca + " arranca con un rugido.");
    }

    @Override
    public void detener() {
        System.out.println("La motocicleta " + marca + " se ha detenido.");
    }

    @Override
    public int capacidadTransporte() {
        return 2;
    }
}
