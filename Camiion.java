public class Camiion extends Vehiculo {

    protected int capacidadCarga;
    protected int numeroEjes;

    public Camiion(String marca, String modelo, int anio, double precio,
                  int capacidadCarga, int numeroEjes) {

        super(marca, modelo, anio, precio);
        this.capacidadCarga = capacidadCarga;
        this.numeroEjes = numeroEjes;
    }

    public void cargarMercancia() {
        System.out.println("El camión " + getMarca() + " está cargando mercancía");
    }

    public void mostrarCapacidad() {
        System.out.println("Capacidad de carga: " + capacidadCarga + " kg");
    }
}