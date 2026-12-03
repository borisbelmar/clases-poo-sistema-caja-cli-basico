package sistemacaja;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class Caja {
    private static final SimpleDateFormat FORMATO_FECHA = new SimpleDateFormat("dd/MM/yyyy");
    private ArrayList<Venta> ventas;

    public Caja() {
        this.ventas = new ArrayList<>();
    }

    public void registrarVenta(CommandLine cl) {
        try {
            String nombreProducto = cl.ingresarTextoObligatorio("Ingrese el nombre del producto: ");
            int cantidad = cl.ingresarEnteroPositivo("Ingrese la cantidad vendida: ");
            int precioUnitario = cl.ingresarEnteroPositivo("Ingrese el precio unitario del producto: ");
            Date fechaVenta = cl.ingresarFecha("Ingrese la fecha de venta (dd/MM/yyyy): ");
            Venta venta = new Venta(nombreProducto, cantidad, precioUnitario, fechaVenta);
            this.ventas.add(venta);
            System.out.println("Venta registrada: " + nombreProducto
                    + ", Cantidad: " + cantidad
                    + ", Precio Unitario: $" + precioUnitario
                    + ", Subtotal: $" + venta.getTotal()
                    + ", Fecha: " + FORMATO_FECHA.format(fechaVenta));
        } catch (Exception e) {
            System.out.println("Error al registrar la venta: " + e.getMessage());
        }
    }

    public void generarReporteVentas() {
        if (this.ventas.isEmpty()) {
            System.out.println("No hay ventas registradas.");
            return;
        }

        System.out.println("Reporte de Ventas:");
        long totalRecaudado = 0;
        for (int i = 0; i < this.ventas.size(); i++) {
            Venta v = this.ventas.get(i);
            long subtotal = v.getTotal();
            totalRecaudado += subtotal;
            System.out.println((i + 1) + ". " + v.getNombreProducto()
                    + " | Cantidad: " + v.getCantidad()
                    + " | Precio Unit.: $" + v.getPrecioUnitario()
                    + " | Subtotal: $" + subtotal
                    + " | Fecha: " + FORMATO_FECHA.format(v.getFechaVenta()));
        }
        System.out.println("Total recaudado: $" + totalRecaudado);
    }

    public void consultarTotales() {
        int totalUnidades = 0;
        long montoTotal = 0;

        for (Venta v : this.ventas) {
            totalUnidades += v.getCantidad();
            montoTotal += v.getTotal();
        }

        System.out.println("Resumen de Ventas:");
        System.out.println("Ventas registradas: " + this.ventas.size());
        System.out.println("Total de unidades vendidas: " + totalUnidades);
        System.out.println("Monto total de ventas: $" + montoTotal);
    }
}
