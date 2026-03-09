public class Vehiculo {

    private String marca;
    private String modelo;
    private int anio;
    private double precio;

    public static int totalVehiculos = 0;

    // Constructor vacío
    public Vehiculo() {
        totalVehiculos++;
    }

    // Constructor con parámetros
    public Vehiculo(String marca, String modelo, int anio, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precio = precio;
        totalVehiculos++;
    }

    // Métodos
    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Año: " + anio);
        System.out.println("Precio: " + precio);
    }

    public void encender() {
        System.out.println("El vehículo " + marca + " ha sido encendido");
    }

    public void aplicarDescuento() {
        precio = precio * 0.9;
        System.out.println("Descuento aplicado. Nuevo precio: " + precio);
    }

    // Getters y Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}