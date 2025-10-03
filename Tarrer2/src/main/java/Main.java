public class Main {
    public static void main(String[] args) {
        Vehiculo[] vehiculos = new Vehiculo[3];
        vehiculos[0] = new Coche("Mazda", "3", 2019, 4);
        vehiculos[1] = new Moto("Yamaha", "R15", 2021, "Deportiva");
        vehiculos[2] = new Camion("Mercedes", "Actros", 2020, 15);

        for (Vehiculo v : vehiculos) {
            v.arrancar();
            v.detener();
            System.out.println(v.getInfo());

            // Acceso a métodos específicos de Coche
            if (v instanceof Coche) {
                Coche c = (Coche) v;
                System.out.println("Detalles del coche: " + c.getInfo(true));
            }

            // Acceso a la interfaz Transportable
            if (v instanceof Transportable) {
                Transportable t = (Transportable) v;
                System.out.println("Capacidad de transporte: " + t.capacidadTransporte());
            }

            System.out.println("-----------------------------------");
        }
    }
}
