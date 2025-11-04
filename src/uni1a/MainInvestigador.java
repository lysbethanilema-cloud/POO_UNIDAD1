package uni1a;

public class MainInvestigador {
    public static void main(String[] args) {

        // CREAR INVESTIGADORES
        Investigador inv1 = new Investigador("Jane Goodall", "Primatóloga");
        Investigador inv2 = new Investigador("David Attenborough", "Naturalista");
        Investigador inv3 = new Investigador("Neil deGrasse Tyson", "Astrofísico");

        // CREAR DOCUMENTALES
        Documental doc1 = new Documental("Planeta Tierra", 90, "Naturaleza", "Ecosistemas del planeta");
        Documental doc2 = new Documental("Cosmos", 60, "Ciencia", "Exploración del universo");

        // RELACIÓN DOCUMENTAL CON INVESTIGADOR
        inv1.agregarDocumental(doc1);
        inv2.agregarDocumental(doc1);
        inv3.agregarDocumental(doc2);

        // MOSTRAR DETALLES DE LOS DOCUMENTALES
        doc1.mostrarDetalles();
        doc2.mostrarDetalles();

        // MOSTRAR DETALLES DE LOS INVESTIGADORES
        System.out.println(inv1);
        System.out.println(inv2);
        System.out.println(inv3);
    }
}