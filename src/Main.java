import sistemacaja.CommandLine;
import sistemacaja.Venta;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class Main {
    public static void main() {
        ArrayList<Venta> ventas = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        CommandLine cl = new CommandLine();
        int opcion = 0;
        cl.imprimirDecorador();
        System.out.println("Bienvenido al Sistema de Gestión de Caja");
        cl.imprimirDecorador();

        do {
            System.out.println("Seleccione una opción:");
            System.out.println("1. Registrar una venta");
            System.out.println("2. Generar reporte de ventas");
            System.out.println("3. Consultar total de ventas y unidades vendidas");
            System.out.println("4. Salir");
            System.out.print("Ingrese el número de opción: ");
            opcion = sc.nextInt();
            cl.imprimirDecorador();

            switch (opcion) {
                case 1:
                    try {
                        String nombreProducto = cl.ingresarTextoObligatorio("Ingrese el nombre del producto: ");
                        int cantidad = cl.ingresarEnteroPositivo("Ingrese la cantidad vendida: ");
                        int precioUnitario = cl.ingresarEnteroPositivo("Ingrese el precio unitario del producto: ");
                        Date fechaVenta = cl.ingresarFecha("Ingrese la fecha de venta (dd/MM/yyyy): ");
                        Venta venta = new Venta(nombreProducto, cantidad, precioUnitario, fechaVenta);
                        ventas.add(venta);
                        System.out.println("Venta registrada: " + nombreProducto + ", Cantidad: " + cantidad + ", Precio Unitario: $" + precioUnitario + ", Fecha: " + new SimpleDateFormat("dd/MM/yyyy").format(fechaVenta));
                    } catch (Exception e) {
                        System.out.println("Error al registrar la venta: " + e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("Aún no está implementado");
                    break;
                case 3:
                    System.out.println("Aún no está implementado");
                    break;
                case 4:
                    System.out.println("Saliendo del sistema. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida. Por favor, seleccione una opción válida.");
            }
            cl.imprimirDecorador();

        } while (opcion != 4);
    }
}
