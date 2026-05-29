public class Persona {

    // Atributos
    private String nombre;

    // Constructor
    public Persona(String nombre) {
        this.nombre = nombre;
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
}
