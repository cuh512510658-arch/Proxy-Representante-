package mx.proyecto.proxy;

/** Cliente: depende de la interfaz, no de la clase DocumentoReal. */
public class ClienteDocumentos {
    public static void main(String[] args) {
        RecursoDocumento documentoParaAna =
            new ProxyDocumento("Manual-Confidencial.pdf", "Ana", true);

        RecursoDocumento documentoParaLuis =
            new ProxyDocumento("Manual-Confidencial.pdf", "Luis", false);

        System.out.println("=== Solicitud permitida: primera lectura ===");
        documentoParaAna.mostrarContenido();

        System.out.println("=== Solicitud permitida: segunda lectura ===");
        documentoParaAna.mostrarContenido();

        System.out.println("=== Solicitud denegada ===");
        documentoParaLuis.mostrarContenido();
    }
}
