public class Main {

    public static void main(String[] args){

        Vehiculo vehiculo1 = new Vehiculo("CL-254800");
        HuellaDigital huellaDigital1 = new HuellaDigital("HD-001");

        Persona persona1 = new Persona("Amanda", vehiculo1, huellaDigital1);
        Impresora impresora1 = new Impresora("Imagen");


        persona1.imprimir("Imagen", impresora1);
        persona1.informacionVehiculo();
        persona1.mostrarInformacion();
    }
}
