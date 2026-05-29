public class Persona {

    // Atributos
    private String nombre;
    private Vehiculo vehiculo;
    private HuellaDigital huellaDigital;

    // Constructor
    public Persona(String nombre, Vehiculo vehiculo, HuellaDigital huellaDigital) {
        this.nombre = nombre;
        this.vehiculo = vehiculo;
        this.huellaDigital = huellaDigital;
    }

    //Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    //Métodos
    // Relación de dependencia
    // La persona utiliza una impresora para imprimir
    public void imprimir(String documento, Impresora impresoraTemp){
        impresoraTemp.imprimirDocumento(documento);
        System.out.println("La persona " + nombre + " está imprimiendo el documento de: " + impresoraTemp.getDocumento());
    }
    // Relacion de Agregacion
    public void informacionVehiculo(){
        System.out.println("Nombre: " + nombre);
        System.out.println("Vehículo: " + vehiculo.getPlaca());
    }

    //Relacion de composicion
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Huella Digital: " + huellaDigital.getCodigo());
    }


}
