# Flujo agéntico del desarrollo

## Objetivo
Implementar un ejemplo Java del patrón Proxy para controlar el acceso a un documento costoso, con autorización previa, carga diferida y reutilización del recurso real.

## Entradas
- Enunciado y criterios de aceptación.
- Caso de uso: documento confidencial con usuarios autorizados y no autorizados.
- Entregables: código Java, README, documentación del flujo, UML SVG e infografía.

## Pasos del flujo de trabajo asistido
1. **Analizar requisitos:** identificar interfaz común, proxy, objeto real y cliente.
2. **Diseñar responsabilidades:** `RecursoDocumento` define el contrato; `ProxyDocumento` verifica permisos y administra la carga; `DocumentoReal` simula el recurso pesado.
3. **Implementar protección:** ejecutar la validación de permiso antes de crear o delegar al objeto real.
4. **Implementar carga diferida:** crear el documento únicamente en la primera solicitud autorizada y conservar la instancia para futuras lecturas.
5. **Demostrar escenarios:** ejecutar dos lecturas autorizadas y una denegada.
6. **Documentar:** explicar roles, control centralizado, costo de la capa adicional y pasos de ejecución.
7. **Crear UML e infografía:** representar estructura, interacción y conceptos principales del patrón.
8. **Validar:** compilar y ejecutar, revisar los mensajes de carga, reutilización y denegación.

## Agentes o herramientas utilizadas
- Asistente de IA: apoyo para interpretar criterios, diseñar clases y generar borradores de código y documentación.
- JDK: compilación y ejecución del proyecto.
- Editor de texto o IDE: revisión de código y documentos.
- Visor SVG/PDF: inspección de diagramas e infografía.
- Git y plataforma de repositorios: control de versiones y publicación.

## Archivos generados
- `src/main/java/mx/proyecto/proxy/RecursoDocumento.java`
- `src/main/java/mx/proyecto/proxy/DocumentoReal.java`
- `src/main/java/mx/proyecto/proxy/ProxyDocumento.java`
- `src/main/java/mx/proyecto/proxy/ClienteDocumentos.java`
- `README.md`
- `docs/uml/diagrama_clases.svg`
- `docs/uml/diagrama_secuencia.svg`
- `docs/infografia_patron.pdf`
- `docs/infografia_patron.png`

## Validación humana
La persona que entrega el proyecto debe:
- Compilar y ejecutar el código en su propio equipo.
- Confirmar que el cliente utiliza `RecursoDocumento`.
- Verificar que el mensaje de carga aparece solo después de la primera solicitud autorizada.
- Confirmar que la segunda lectura reutiliza el documento y que la solicitud denegada no lo carga.
- Abrir ambos diagramas SVG y la infografía para comprobar su legibilidad.
- Revisar y adaptar el contenido según las instrucciones del docente.
- Publicar el proyecto en un repositorio Git y comprobar que la URL sea accesible antes de entregarla en Classroom.

La asistencia automatizada no sustituye la revisión humana ni la responsabilidad del equipo sobre el resultado final.
