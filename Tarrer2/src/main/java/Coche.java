public class Coche extends Vehiculo implements Transportable {
    private final int puertas;

    public Coche(String marca, String modelo, int anio, int puertas) {
        super(marca, modelo, anio);
        this.puertas = puertas;
    }

    @Override
    public void arrancar() {
        System.out.println("El auto " + marca + " está encendiendo su motor.");
    }

    @Override
    public void detener() {
        System.out.println("El auto " + marca + " se ha apagado.");
    }

    @Override
    public int capacidadTransporte() {
        return 5;
    }

    public String getInfo(boolean incluirDetalles) {
        if (incluirDetalles) {
            return super.getInfo() + ", Puertas=" + puertas;
        }
        return super.getInfo();
    }
}

