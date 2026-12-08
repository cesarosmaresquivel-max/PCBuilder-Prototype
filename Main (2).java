/** PC Builder con el patrón Abstract Factory. */
public class Main {

    // Datos comunes a todos los componentes
    interface Componente {
        String nombre();
        String socket();
    }

    // PRODUCTOS ABSTRACTOS
    interface Procesador extends Componente {}
    interface TarjetaMadre extends Componente {}

    // FÁBRICA ABSTRACTA: cada fábrica crea una familia de componentes
    interface FabricaPC {
        String familia();
        Procesador crearProcesador();
        TarjetaMadre crearTarjetaMadre();
    }

    // FAMILIA AMD
    record ProcesadorAMD() implements Procesador {
        public String nombre() { return "AMD Ryzen 7"; }
        public String socket() { return "AM5"; }
    }

    record TarjetaMadreAMD() implements TarjetaMadre {
        public String nombre() { return "ASUS AMD B650"; }
        public String socket() { return "AM5"; }
    }

    static class FabricaAMD implements FabricaPC {
        public String familia() { return "AMD"; }
        public Procesador crearProcesador() { return new ProcesadorAMD(); }
        public TarjetaMadre crearTarjetaMadre() { return new TarjetaMadreAMD(); }
    }

    // FAMILIA INTEL
    record ProcesadorIntel() implements Procesador {
        public String nombre() { return "Intel Core i7"; }
        public String socket() { return "LGA1700"; }
    }

    record TarjetaMadreIntel() implements TarjetaMadre {
        public String nombre() { return "MSI Intel B760"; }
        public String socket() { return "LGA1700"; }
    }

    static class FabricaIntel implements FabricaPC {
        public String familia() { return "INTEL"; }
        public Procesador crearProcesador() { return new ProcesadorIntel(); }
        public TarjetaMadre crearTarjetaMadre() { return new TarjetaMadreIntel(); }
    }

    // PRODUCTO ARMADO: valida la compatibilidad al construirse
    record PC(Procesador procesador, TarjetaMadre tarjetaMadre) {
        PC {
            if (!procesador.socket().equals(tarjetaMadre.socket())) {
                throw new IllegalArgumentException("Componentes incompatibles: "
                        + procesador.socket() + " y " + tarjetaMadre.socket());
            }
        }
    }

    // CLIENTE: solo conoce las interfaces, no las clases concretas
    static PC construirPC(FabricaPC fabrica) {
        return new PC(fabrica.crearProcesador(), fabrica.crearTarjetaMadre());
    }

    static void mostrarPC(PC pc) {
        System.out.println("Procesador: " + pc.procesador().nombre()
                + " (" + pc.procesador().socket() + ")");
        System.out.println("Tarjeta madre: " + pc.tarjetaMadre().nombre()
                + " (" + pc.tarjetaMadre().socket() + ")");
        System.out.println("Resultado: Componentes compatibles.");
        System.out.println("------------------------------");
    }

    public static void main(String[] args) {
        System.out.println("===== PC BUILDER =====");

        FabricaPC[] fabricas = { new FabricaAMD(), new FabricaIntel() };
        for (FabricaPC fabrica : fabricas) {
            System.out.println("\nConfiguracion " + fabrica.familia() + ":");
            mostrarPC(construirPC(fabrica));
        }
    }
}
