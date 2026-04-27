# pa2_api_u1_p6_xp

# Taller 8: Implementación de Scopes CDI 

Estudiante:Ximena Pulupa  
Universidad: Universidad Central del Ecuador  
Carrera: Ingeniería en Computación  

---

## Documentación de ApplicationScoped.

 1. @ApplicationScoped (7 Clases)
Se usa para servicios que deben estar disponibles durante toda la vida de la aplicación. Mantienen su estado globalmente.
Clases: `CatalogoPreciosService`, `InventarioService`, `TraduccionService`, etc.
 Son servicios de consulta de datos que no cambian frecuentemente y deben ser compartidos por todos los componentes.

2. @Singleton (7 Clases)
Garantiza que solo exista una única instancia en toda la aplicación, ideal para procesos únicos y centralizados.
Clases:
`FacturacionElectronicaService`, `FirmaElecronicaService`, `GestionAuditoriaService`, etc.
Se usa en procesos críticos  para evitar conflictos de duplicidad o errores en secuenciales legales.

3. @Dependent (7 Clases)
Es el scope por defecto. Se crea una nueva instancia cada vez que se inyecta en un componente padre y se destruye con él.
Clases:`VerificadorTallaService`, `ConversorMonedaService`, `ValidadorFormularioService`, etc.
 Son utilitarios ligeros que realizan cálculos específicos y no necesitan guardar información después de su ejecución.