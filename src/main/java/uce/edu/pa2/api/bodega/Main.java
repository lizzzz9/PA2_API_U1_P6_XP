package uce.edu.pa2.api.bodega;

import uce.edu.pa2.api.ApplicationScoped.*;
import uce.edu.pa2.api.dependent.*;
import uce.edu.pa2.api.singleton.*;


import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String... args) {

        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        // --- INYECCIÓN DE APPLICATION SCOPED (7) ---
        @Inject
        CatalogoPreciosService catalogo;
        @Inject
        ConsumoEnergeticoService energia;
        @Inject
        GestorPlazosService plazos;
        @Inject
        InventarioService inventario;
        @Inject
        PublicidadService publicidad;
        @Inject
        ReclutarPersonalService personal;
        @Inject
        TraduccionService traduccion;

        // --- INYECCIÓN DE SINGLETON (7) ---
        @Inject
        AdministradorLicenciasService licencias;
        @Inject
        CoordinadorEnviosService envios;
        @Inject
        FacturacionElectronicaService facturacion;
        @Inject
        FirmaElecronicaService firma;
        @Inject
        GestionAuditoriaService auditoria;
        @Inject
        GestionSesionesService sesiones;
        @Inject
        TareasProgramadasService tareas;

        // --- INYECCIÓN DE DEPENDENT (7) ---
        @Inject
        ArancelExportacionService arancel;
        @Inject
        ConversorMonedaService conversor;
        @Inject
        LoggerPersonalizadoService logger;
        @Inject
        ProcesadorCurriculumService reclutamiento;
        @Inject
        SimuladorPuntosService puntos;
        @Inject
        ValidadorFormularioService validador;
        @Inject
        VerificadorTallaService tallas;

        @Override
        public int run(String... args) {
            System.out.println("--- INICIANDO SIMULADOR CORPORATIVO ---");

            // 1. Probando ApplicationScoped (Datos Globales)
            System.out.println("\n Precio Camiseta: $" + catalogo.consultarPrecioActual());
            System.out.println("Entrega en Quito: " + plazos.obtenerMensajeEntrega("Pichincha"));
            inventario.validarVenta(10);
            publicidad.cambiarCampaña("PROMO_MUNDIAL");

            // 2. Probando Singleton (Procesos Únicos/Legales)
            System.out.println("\nGenerando Factura: " + facturacion.generarNumeroFactura());
            System.out.println( firma.firmarDocumento("Contrato_Laboral_Ximena.pdf"));
            auditoria.registrarAccion("Admin_Sistemas", "Acceso a base de datos de sueldos");
            sesiones.iniciarSesion();

            // 3. Probando Dependent (Lógica de un solo uso por cliente)
            System.out.println("\n Impuesto para USA: $" + arancel.calcularImpuesto(100.0, "USA"));
            System.out.println(" Puntos ganados por compra de $250: " + puntos.calcularPuntosGanados(250.0));
            System.out.println(" Recomendación de talla (26cm): " + tallas.recomendarTalla(26.0));

            if (validador.validarEmail("ximena.pulupa@uce.edu.ec")) {
                System.out.println(" Email de cliente validado correctamente.");
            }

            if (reclutamiento.esCandidatoApto(3, "Ingeniero de Software")) {
                System.out.println(" Candidato apto para el equipo de desarrollo .");
                personal.registrarNuevoCandidato();
            }

            System.out.println("\n--- SIMULACIÓN COMPLETADA EXITOSAMENTE ---");
            return 0;
        }
    }

}
