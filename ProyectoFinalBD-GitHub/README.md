# ProyectoFinalBD

Sistema de gestión académica desarrollado en Java Swing y SQL Server.

## Requisitos

- JDK 21 y Eclipse IDE.
- SQL Server 2025 (nivel de compatibilidad 170).
- Microsoft JDBC Driver 13.6.0: colocar `mssql-jdbc-13.6.0.jre11.jar` en `lib/` (no incluido).
- Windows x64 y autenticación integrada; configurar la ruta de biblioteca nativa hacia `lib/`.

## Instalación

1. Revisar las rutas MDF y LDF en `sql/SCRIPT.sql` y adaptarlas a la instancia antes de ejecutar el script en SSMS sobre una instalación sin esa base de datos. Los nombres y direcciones de estudiantes se anonimizaron para el repositorio.
2. Importar como proyecto existente en Eclipse.
3. Añadir el controlador JDBC a `lib/`.
4. Revisar la conexión en `src/conexion/Conexion.java`: localhost:1433, base AcadDB_SACX0001_CKHA0001 y autenticación integrada. La confianza automática del certificado debe limitarse a desarrollo local.
5. Ejecutar `src/principal/Main.java`.

No se ha verificado la ejecución de esta copia.
