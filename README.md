# Acceso controlado a documentos con patrón Proxy

## Problema y caso de uso
En un sistema de gestión documental, abrir ciertos archivos puede ser costoso porque requieren cargarse desde almacenamiento y, además, pueden contener información confidencial. No todos los usuarios deben tener acceso.

El proyecto simula el acceso a un documento confidencial. Ana tiene permiso y puede abrirlo; Luis no tiene permiso. El documento real solo se carga cuando un usuario autorizado lo solicita por primera vez y se reutiliza en lecturas posteriores.

## Patrón aplicado: Proxy
Proxy es un patrón estructural que proporciona un sustituto o intermediario para controlar el acceso a un objeto real. El proxy y el objeto real implementan la misma interfaz, por lo que el cliente puede trabajar con cualquiera de ellos sin conocer los detalles internos.

### Roles del patrón
- **Sujeto (`RecursoDocumento`):** interfaz común que declara `mostrarContenido()`.
- **Proxy (`ProxyDocumento`):** verifica los permisos del usuario, controla la creación diferida y conserva una referencia al documento real.
- **Sujeto real (`DocumentoReal`):** representa el recurso costoso y realiza la operación solicitada.
- **Cliente (`ClienteDocumentos`):** depende de la interfaz `RecursoDocumento`, no de la clase concreta.

### Control centralizado por el proxy
El proxy centraliza la regla de autorización antes de permitir la operación. Si el usuario no tiene permiso, rechaza la solicitud y no crea el documento real. Si está autorizado, crea `DocumentoReal` solo cuando se necesita por primera vez. En solicitudes posteriores reutiliza la misma instancia ya cargada.

En un sistema real, los permisos deberían consultarse desde una fuente confiable y verificarse en cada operación relevante; no deben depender de un booleano fijo como en esta demostración.

### Costo de la capa adicional y políticas
La capa proxy agrega una clase y una delegación extra, lo que aumenta ligeramente la complejidad y puede añadir latencia. Una política de permisos mal definida puede bloquear usuarios legítimos o permitir accesos indebidos. Por ello, las reglas deben ser claras, mantenerse actualizadas y probarse cuidadosamente.

## Estructura de carpetas
```text
Proyecto_Proxy_Documentos/
├── src/main/java/mx/proyecto/proxy/
│   ├── RecursoDocumento.java
│   ├── DocumentoReal.java
│   ├── ProxyDocumento.java
│   └── ClienteDocumentos.java
├── docs/
│   ├── flujo_agentico.md
│   ├── infografia_patron.pdf
│   ├── infografia_patron.png
│   └── uml/
│       ├── diagrama_clases.svg
│       └── diagrama_secuencia.svg
└── README.md
```

## Requisitos
- JDK 11 o superior.
- Terminal o consola.
- No requiere bibliotecas externas.

## Instrucciones para ejecutar
Desde la carpeta raíz del proyecto:

```bash
javac -encoding UTF-8 -d out src/main/java/mx/proyecto/proxy/*.java
java -cp out mx.proyecto.proxy.ClienteDocumentos
```

La salida muestra una solicitud autorizada, una segunda lectura que reutiliza el documento cargado y una solicitud denegada que no carga el recurso real.

## Entrega en Classroom
1. Crea un repositorio Git remoto en GitHub, GitLab o la plataforma indicada por el docente.
2. Sube el contenido de esta carpeta conservando su estructura.
3. Copia la URL del repositorio y entrégala en Classroom.
