public class Main {

    public static void main(String[] args) {

        PedirDatos datos = new PedirDatos();

        int opcion;

        do {

            System.out.println("1. Crear Auto");
            System.out.println("2. Crear Camión");
            System.out.println("3. Mostrar total de vehículos");
            System.out.println("4. Salir");

            opcion = datos.pedirEntero("Selecciona una opción",1,4);

            switch (opcion) {

                case 1:

                    String marca = datos.pedirCadena("Marca del auto");
                    String modelo = datos.pedirCadena("Modelo del auto");
                    int anio = datos.pedirEntero("Año del auto");
                    double precio = datos.pedirDecimal("Precio del auto");
                    int puertas = datos.pedirEntero("Número de puertas");
                    String combustible = datos.pedirCadena("Tipo de combustible");

                    Auto auto = new Auto(marca, modelo, anio, precio, puertas, combustible);

                    auto.mostrarInfo();
                    auto.encender();
                    auto.tocarClaxon();
                    auto.mostrarPuertas();
                    auto.aplicarDescuento();

                    break;

                case 2:

                    String marcaC = datos.pedirCadena("Marca del camión");
                    String modeloC = datos.pedirCadena("Modelo del camión");
                    int anioC = datos.pedirEntero("Año del camión");
                    double precioC = datos.pedirDecimal("Precio del camión");
                    int carga = datos.pedirEntero("Capacidad de carga (kg)");
                    int ejes = datos.pedirEntero("Número de ejes");

                    Camiion camion = new Camiion(marcaC, modeloC, anioC, precioC, carga, ejes);

                    camion.mostrarInfo();
                    camion.encender();
                    camion.cargarMercancia();
                    camion.mostrarCapacidad();
                    camion.aplicarDescuento();

                    break;

                case 3:

                    System.out.println("Total de vehículos creados: " + Vehiculo.totalVehiculos);

                    break;
            }

        } while (opcion != 4);

        System.out.println("Programa terminado.");

    }
}