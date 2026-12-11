package mx.proyecto.proxy;

/**
 * Proxy de protección y carga diferida.
 * Verifica permisos antes de crear o utilizar el documento real.
 */
public class ProxyDocumento implements RecursoDocumento {
    private final String nombre;
    private final String usuario;
    private final boolean tienePermiso;
    private DocumentoReal documentoReal;

    public ProxyDocumento(String nombre, String usuario, boolean tienePermiso) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.tienePermiso = tienePermiso;
    }

    @Override
    public void mostrarContenido() {
        System.out.println("Usuario '" + usuario + "' solicita abrir: " + nombre);

        if (!tienePermiso) {
            System.out.println("ACCESO DENEGADO: el usuario no tiene permiso para consultar este documento.");
            System.out.println();
            return;
        }

        System.out.println("Acceso autorizado.");
        if (documentoReal == null) {
            documentoReal = new DocumentoReal(nombre);
        } else {
            System.out.println("Reutilizando el documento que ya estaba cargado: " + nombre);
        }

        documentoReal.mostrarContenido();
    }
}
