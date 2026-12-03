import sistemacaja.Caja;
import sistemacaja.CommandLine;

public class Main {
    public static void main(String[] args) {
        Caja caja = new Caja();
        CommandLine cl = new CommandLine();
        int opcion;

        cl.imprimirDecorador();
        System.out.println("Bienvenido al Sistema de Gestión de Caja");
        cl.imprimirDecorador();

        do {
            System.out.println("Seleccione una opción:");
            System.out.println("1. Registrar una venta");
            System.out.println("2. Generar reporte de ventas");
            System.out.println("3. Consultar total de ventas y unidades vendidas");
            System.out.println("4. Salir");
            opcion = cl.ingresarEntero("Ingrese el número de opción: ");
            cl.imprimirDecorador();

            switch (opcion) {
                case 1:
                    caja.registrarVenta(cl);
                    break;
                case 2:
                    caja.generarReporteVentas();
                    break;
                case 3:
                    caja.consultarTotales();
                    break;
                case 4:
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida. Por favor, seleccione una opción válida.");
            }
            cl.imprimirDecorador();

        } while (opcion != 4);

        cl.cerrar();
    }
}
