package mx.proyecto.proxy;

/** Objeto real y costoso: simula la carga de un documento desde almacenamiento. */
public class DocumentoReal implements RecursoDocumento {
    private final String nombre;

    public DocumentoReal(String nombre) {
        this.nombre = nombre;
        cargarDesdeAlmacenamiento();
    }

    private void cargarDesdeAlmacenamiento() {
        System.out.println("Cargando documento pesado desde almacenamiento: " + nombre);
    }

    @Override
    public void mostrarContenido() {
        System.out.println("Contenido del documento '" + nombre + "':");
        System.out.println("Este archivo contiene información confidencial del proyecto.");
        System.out.println();
    }
}
