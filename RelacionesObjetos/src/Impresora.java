public class Impresora {

    // DEPENDENCIA

    //Atributos
    private String documento;

    // Constructor
    public Impresora(String documento) {
        this.documento = documento;
    }

    // Getter
    public String getDocumento() {
        return documento;
    }

    // Métodos
    public void imprimirDocumento(String documentoRecibido) {
        documento = documentoRecibido;
    }
}
